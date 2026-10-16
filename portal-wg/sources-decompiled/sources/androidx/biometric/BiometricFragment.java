package androidx.biometric;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.security.identity.IdentityCredential;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import androidx.biometric.BiometricPrompt$AuthenticationResult;
import androidx.biometric.BiometricViewModel;
import androidx.biometric.FingerprintDialogFragment;
import androidx.core.app.ActivityRecreator;
import androidx.core.hardware.fingerprint.FingerprintManagerCompat$Api23Impl;
import androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject;
import androidx.core.os.BundleKt;
import androidx.core.os.CancellationSignal;
import androidx.core.view.MenuHostHelper;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.emoji2.text.MetadataRepo;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager$LaunchedFragmentInfo;
import androidx.fragment.app.FragmentManagerImpl;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.portal.wg.lite.R;
import com.portal.wg.lite.crypto.KeyPair;
import java.lang.ref.WeakReference;
import java.security.Signature;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class BiometricFragment extends Fragment {
    public final Handler mHandler = new Handler(Looper.getMainLooper());
    public BiometricViewModel mViewModel;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: androidx.biometric.BiometricFragment$7, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass7 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ BiometricFragment this$0;

        public /* synthetic */ AnonymousClass7(BiometricFragment biometricFragment, int i) {
            this.$r8$classId = i;
            this.this$0 = biometricFragment;
        }

        /* JADX WARN: Type inference failed for: r1v2, types: [androidx.core.os.BundleKt, java.lang.Object] */
        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.mViewModel.mIsFingerprintDialogDismissedInstantly = false;
                    return;
                default:
                    BiometricViewModel biometricViewModel = this.this$0.mViewModel;
                    if (biometricViewModel.mClientCallback == null) {
                        biometricViewModel.mClientCallback = new Object();
                    }
                    biometricViewModel.mClientCallback.onAuthenticationFailed();
                    return;
            }
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: androidx.biometric.BiometricFragment$8, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass8 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ BiometricFragment this$0;
        public final /* synthetic */ CharSequence val$errorString;
        public final /* synthetic */ int val$knownErrorCode;

        public /* synthetic */ AnonymousClass8(BiometricFragment biometricFragment, int i, CharSequence charSequence, int i2) {
            this.$r8$classId = i2;
            this.this$0 = biometricFragment;
            this.val$knownErrorCode = i;
            this.val$errorString = charSequence;
        }

        /* JADX WARN: Type inference failed for: r1v3, types: [androidx.core.os.BundleKt, java.lang.Object] */
        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.sendErrorAndDismiss(this.val$knownErrorCode, this.val$errorString);
                    return;
                default:
                    BiometricViewModel biometricViewModel = this.this$0.mViewModel;
                    if (biometricViewModel.mClientCallback == null) {
                        biometricViewModel.mClientCallback = new Object();
                    }
                    biometricViewModel.mClientCallback.onAuthenticationError(this.val$knownErrorCode, this.val$errorString);
                    return;
            }
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public abstract class Api21Impl {
        public static Intent createConfirmDeviceCredentialIntent(KeyguardManager keyguardManager, CharSequence charSequence, CharSequence charSequence2) {
            return keyguardManager.createConfirmDeviceCredentialIntent(charSequence, charSequence2);
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public abstract class Api28Impl {
        public static void authenticate(BiometricPrompt biometricPrompt, CancellationSignal cancellationSignal, Executor executor, BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback) {
            biometricPrompt.authenticate(cancellationSignal, executor, biometricPrompt$AuthenticationCallback);
        }

        public static BiometricPrompt buildPrompt(BiometricPrompt.Builder builder) {
            return builder.build();
        }

        public static BiometricPrompt.Builder createPromptBuilder(Context context) {
            return new BiometricPrompt.Builder(context);
        }

        public static void setNegativeButton(BiometricPrompt.Builder builder, CharSequence charSequence, Executor executor, DialogInterface.OnClickListener onClickListener) {
            builder.setNegativeButton(charSequence, executor, onClickListener);
        }

        public static void setTitle(BiometricPrompt.Builder builder, CharSequence charSequence) {
            builder.setTitle(charSequence);
        }

        public static void authenticate(BiometricPrompt biometricPrompt, BiometricPrompt.CryptoObject cryptoObject, CancellationSignal cancellationSignal, Executor executor, BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback) {
            biometricPrompt.authenticate(cryptoObject, cancellationSignal, executor, biometricPrompt$AuthenticationCallback);
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public abstract class Api29Impl {
        public static void setConfirmationRequired(BiometricPrompt.Builder builder, boolean z) {
            builder.setConfirmationRequired(z);
        }

        public static void setDeviceCredentialAllowed(BiometricPrompt.Builder builder, boolean z) {
            builder.setDeviceCredentialAllowed(z);
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public abstract class Api30Impl {
        public static void setAllowedAuthenticators(BiometricPrompt.Builder builder, int i) {
            builder.setAllowedAuthenticators(i);
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class PromptExecutor implements Executor {
        public final /* synthetic */ int $r8$classId;
        public final Handler mPromptHandler;

        public PromptExecutor(int i) {
            this.$r8$classId = i;
            switch (i) {
                case 1:
                    this.mPromptHandler = new Handler(Looper.getMainLooper());
                    return;
                default:
                    this.mPromptHandler = new Handler(Looper.getMainLooper());
                    return;
            }
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            switch (this.$r8$classId) {
                case 0:
                    this.mPromptHandler.post(runnable);
                    return;
                default:
                    this.mPromptHandler.post(runnable);
                    return;
            }
        }
    }

    public final void cancelAuthentication(int i) {
        if (i == 3 || !this.mViewModel.mIsIgnoringCancel) {
            if (isUsingFingerprintDialog()) {
                this.mViewModel.mCanceledFrom = i;
                if (i == 1) {
                    sendErrorToClient(10, BundleKt.getFingerprintErrorString(getContext(), 10));
                }
            }
            BiometricViewModel biometricViewModel = this.mViewModel;
            if (biometricViewModel.mCancellationSignalProvider == null) {
                biometricViewModel.mCancellationSignalProvider = new KeyPair(2, false);
            }
            KeyPair keyPair = biometricViewModel.mCancellationSignalProvider;
            CancellationSignal cancellationSignal = (CancellationSignal) keyPair.privateKey;
            if (cancellationSignal != null) {
                try {
                    CancellationSignalProvider$Api16Impl.cancel(cancellationSignal);
                } catch (NullPointerException e) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e);
                }
                keyPair.privateKey = null;
            }
            androidx.core.os.CancellationSignal cancellationSignal2 = (androidx.core.os.CancellationSignal) keyPair.publicKey;
            if (cancellationSignal2 != null) {
                try {
                    cancellationSignal2.cancel();
                } catch (NullPointerException e2) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e2);
                }
                keyPair.publicKey = null;
            }
        }
    }

    public final void dismiss() {
        this.mViewModel.mIsPromptShowing = false;
        dismissFingerprintDialog();
        if (!this.mViewModel.mIsConfirmingDeviceCredential && isAdded()) {
            BackStackRecord backStackRecord = new BackStackRecord(getParentFragmentManager());
            backStackRecord.remove(this);
            backStackRecord.commitInternal(true);
        }
        Context context = getContext();
        if (context != null) {
            String str = Build.MODEL;
            if (Build.VERSION.SDK_INT == 29 && str != null) {
                for (String str2 : context.getResources().getStringArray(R.array.delay_showing_prompt_models)) {
                    if (str.equals(str2)) {
                        BiometricViewModel biometricViewModel = this.mViewModel;
                        biometricViewModel.mIsDelayingPrompt = true;
                        this.mHandler.postDelayed(new StopDelayingPromptRunnable(biometricViewModel, 0), 600L);
                        return;
                    }
                }
            }
        }
    }

    public final void dismissFingerprintDialog() {
        this.mViewModel.mIsPromptShowing = false;
        if (isAdded()) {
            FragmentManagerImpl parentFragmentManager = getParentFragmentManager();
            FingerprintDialogFragment fingerprintDialogFragment = (FingerprintDialogFragment) parentFragmentManager.findFragmentByTag("androidx.biometric.FingerprintDialogFragment");
            if (fingerprintDialogFragment != null) {
                if (fingerprintDialogFragment.isAdded()) {
                    fingerprintDialogFragment.dismissInternal(true, false);
                    return;
                }
                BackStackRecord backStackRecord = new BackStackRecord(parentFragmentManager);
                backStackRecord.remove(fingerprintDialogFragment);
                backStackRecord.commitInternal(true);
            }
        }
    }

    public final boolean isManagingDeviceCredentialButton() {
        if (Build.VERSION.SDK_INT <= 28 && BundleKt.isDeviceCredentialAllowed(this.mViewModel.getAllowedAuthenticators())) {
            return true;
        }
        return false;
    }

    public final boolean isUsingFingerprintDialog() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            AppCompatActivity activity = getActivity();
            if (activity != null && this.mViewModel.mCryptoObject != null) {
                String str = Build.MANUFACTURER;
                String str2 = Build.MODEL;
                if (i == 28) {
                    if (str != null) {
                        for (String str3 : activity.getResources().getStringArray(R.array.crypto_fingerprint_fallback_vendors)) {
                            if (str.equalsIgnoreCase(str3)) {
                                break;
                            }
                        }
                    }
                    String str4 = Build.MODEL;
                    if (str4 != null) {
                        for (String str5 : activity.getResources().getStringArray(R.array.crypto_fingerprint_fallback_prefixes)) {
                            if (!str4.startsWith(str5)) {
                            }
                        }
                    }
                }
            }
            if (Build.VERSION.SDK_INT != 28) {
                return false;
            }
            Context context = getContext();
            if (context == null || context.getPackageManager() == null || !PackageUtils$Api23Impl.hasSystemFeatureFingerprint(context.getPackageManager())) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void launchConfirmCredentialActivity() {
        CharSequence charSequence;
        AppCompatActivity activity = getActivity();
        if (activity == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager keyguardManager = KeyguardUtils$Api23Impl.getKeyguardManager(activity);
        if (keyguardManager == null) {
            sendErrorAndDismiss(12, getString(R.string.generic_error_no_keyguard));
            return;
        }
        BiometricViewModel biometricViewModel = this.mViewModel;
        Fragment.AnonymousClass7 anonymousClass7 = biometricViewModel.mPromptInfo;
        if (anonymousClass7 != null) {
            charSequence = (CharSequence) anonymousClass7.this$0;
        } else {
            charSequence = null;
        }
        biometricViewModel.getClass();
        this.mViewModel.getClass();
        Intent createConfirmDeviceCredentialIntent = Api21Impl.createConfirmDeviceCredentialIntent(keyguardManager, charSequence, null);
        if (createConfirmDeviceCredentialIntent == null) {
            sendErrorAndDismiss(14, getString(R.string.generic_error_no_device_credential));
            return;
        }
        this.mViewModel.mIsConfirmingDeviceCredential = true;
        if (isUsingFingerprintDialog()) {
            dismissFingerprintDialog();
        }
        createConfirmDeviceCredentialIntent.setFlags(134742016);
        if (this.mHost != null) {
            FragmentManagerImpl parentFragmentManager = getParentFragmentManager();
            if (parentFragmentManager.mStartActivityForResult != null) {
                parentFragmentManager.mLaunchedFragments.addLast(new FragmentManager$LaunchedFragmentInfo(this.mWho, 1));
                parentFragmentManager.mStartActivityForResult.launch(createConfirmDeviceCredentialIntent);
                return;
            }
            parentFragmentManager.mHost.getClass();
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            this.mViewModel.mIsConfirmingDeviceCredential = false;
            if (i2 == -1) {
                sendSuccessAndDismiss(new BiometricPrompt$AuthenticationResult(null, 1));
            } else {
                sendErrorAndDismiss(10, getString(R.string.generic_error_user_canceled));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getActivity() == null) {
            return;
        }
        BiometricViewModel biometricViewModel = (BiometricViewModel) new MenuHostHelper(getActivity(), 8).get(BiometricViewModel.class);
        this.mViewModel = biometricViewModel;
        if (biometricViewModel.mAuthenticationResult == null) {
            biometricViewModel.mAuthenticationResult = new MutableLiveData();
        }
        final int i = 0;
        biometricViewModel.mAuthenticationResult.observe(this, new Observer(this) { // from class: androidx.biometric.BiometricFragment.1
            public final /* synthetic */ BiometricFragment this$0;

            {
                this.this$0 = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:98:0x0179, code lost:
            
                if (r10 == false) goto L105;
             */
            @Override // androidx.lifecycle.Observer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onChanged(Object obj) {
                boolean z;
                boolean isDeviceSecure;
                switch (i) {
                    case 0:
                        BiometricPrompt$AuthenticationResult biometricPrompt$AuthenticationResult = (BiometricPrompt$AuthenticationResult) obj;
                        if (biometricPrompt$AuthenticationResult != null) {
                            BiometricFragment biometricFragment = this.this$0;
                            biometricFragment.sendSuccessAndDismiss(biometricPrompt$AuthenticationResult);
                            BiometricViewModel biometricViewModel2 = biometricFragment.mViewModel;
                            if (biometricViewModel2.mAuthenticationResult == null) {
                                biometricViewModel2.mAuthenticationResult = new MutableLiveData();
                            }
                            BiometricViewModel.updateValue(biometricViewModel2.mAuthenticationResult, null);
                            return;
                        }
                        return;
                    case 1:
                        BiometricErrorData biometricErrorData = (BiometricErrorData) obj;
                        if (biometricErrorData != null) {
                            int i2 = biometricErrorData.mErrorCode;
                            CharSequence charSequence = biometricErrorData.mErrorMessage;
                            switch (i2) {
                                case 1:
                                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                case 15:
                                    break;
                                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                                default:
                                    i2 = 8;
                                    break;
                            }
                            BiometricFragment biometricFragment2 = this.this$0;
                            Context context = biometricFragment2.getContext();
                            int i3 = Build.VERSION.SDK_INT;
                            int i4 = 0;
                            if (i3 < 29 && ((i2 == 7 || i2 == 9) && context != null)) {
                                KeyguardManager keyguardManager = KeyguardUtils$Api23Impl.getKeyguardManager(context);
                                if (keyguardManager == null) {
                                    isDeviceSecure = false;
                                } else {
                                    isDeviceSecure = KeyguardUtils$Api23Impl.isDeviceSecure(keyguardManager);
                                }
                                if (isDeviceSecure && BundleKt.isDeviceCredentialAllowed(biometricFragment2.mViewModel.getAllowedAuthenticators())) {
                                    biometricFragment2.launchConfirmCredentialActivity();
                                    biometricFragment2.mViewModel.setAuthenticationError(null);
                                    return;
                                }
                            }
                            if (biometricFragment2.isUsingFingerprintDialog()) {
                                if (charSequence == null) {
                                    charSequence = BundleKt.getFingerprintErrorString(biometricFragment2.getContext(), i2);
                                }
                                if (i2 == 5) {
                                    int i5 = biometricFragment2.mViewModel.mCanceledFrom;
                                    if (i5 == 0 || i5 == 3) {
                                        biometricFragment2.sendErrorToClient(i2, charSequence);
                                    }
                                    biometricFragment2.dismiss();
                                } else {
                                    if (biometricFragment2.mViewModel.mIsFingerprintDialogDismissedInstantly) {
                                        biometricFragment2.sendErrorAndDismiss(i2, charSequence);
                                    } else {
                                        biometricFragment2.showFingerprintErrorMessage(charSequence);
                                        Handler handler = biometricFragment2.mHandler;
                                        AnonymousClass8 anonymousClass8 = new AnonymousClass8(biometricFragment2, i2, charSequence, 0);
                                        Context context2 = biometricFragment2.getContext();
                                        if (context2 != null) {
                                            String str = Build.MODEL;
                                            if (i3 == 28 && str != null) {
                                                for (String str2 : context2.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes)) {
                                                    if (str.startsWith(str2)) {
                                                        z = true;
                                                        break;
                                                    }
                                                }
                                            }
                                            z = false;
                                            break;
                                        }
                                        i4 = 2000;
                                        handler.postDelayed(anonymousClass8, i4);
                                    }
                                    biometricFragment2.mViewModel.mIsFingerprintDialogDismissedInstantly = true;
                                }
                            } else {
                                if (charSequence == null) {
                                    charSequence = biometricFragment2.getString(R.string.default_error_msg) + " " + i2;
                                }
                                biometricFragment2.sendErrorAndDismiss(i2, charSequence);
                            }
                            biometricFragment2.mViewModel.setAuthenticationError(null);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        CharSequence charSequence2 = (CharSequence) obj;
                        if (charSequence2 != null) {
                            BiometricFragment biometricFragment3 = this.this$0;
                            if (biometricFragment3.isUsingFingerprintDialog()) {
                                biometricFragment3.showFingerprintErrorMessage(charSequence2);
                            }
                            biometricFragment3.mViewModel.setAuthenticationError(null);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        if (((Boolean) obj).booleanValue()) {
                            BiometricFragment biometricFragment4 = this.this$0;
                            if (biometricFragment4.isUsingFingerprintDialog()) {
                                biometricFragment4.showFingerprintErrorMessage(biometricFragment4.getString(R.string.fingerprint_not_recognized));
                            }
                            BiometricViewModel biometricViewModel3 = biometricFragment4.mViewModel;
                            if (!biometricViewModel3.mIsAwaitingResult) {
                                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
                            } else {
                                Executor executor = biometricViewModel3.mClientExecutor;
                                if (executor == null) {
                                    executor = new PromptExecutor(1);
                                }
                                executor.execute(new AnonymousClass7(biometricFragment4, 1));
                            }
                            BiometricViewModel biometricViewModel4 = biometricFragment4.mViewModel;
                            if (biometricViewModel4.mIsAuthenticationFailurePending == null) {
                                biometricViewModel4.mIsAuthenticationFailurePending = new MutableLiveData();
                            }
                            BiometricViewModel.updateValue(biometricViewModel4.mIsAuthenticationFailurePending, Boolean.FALSE);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        if (((Boolean) obj).booleanValue()) {
                            BiometricFragment biometricFragment5 = this.this$0;
                            if (biometricFragment5.isManagingDeviceCredentialButton()) {
                                biometricFragment5.launchConfirmCredentialActivity();
                            } else {
                                BiometricViewModel biometricViewModel5 = biometricFragment5.mViewModel;
                                String str3 = biometricViewModel5.mNegativeButtonTextOverride;
                                if (str3 == null) {
                                    if (biometricViewModel5.mPromptInfo != null) {
                                        str3 = "";
                                    } else {
                                        str3 = null;
                                    }
                                }
                                if (str3 == null) {
                                    str3 = biometricFragment5.getString(R.string.default_error_msg);
                                }
                                biometricFragment5.sendErrorAndDismiss(13, str3);
                                biometricFragment5.cancelAuthentication(2);
                            }
                            biometricFragment5.mViewModel.setNegativeButtonPressPending(false);
                            return;
                        }
                        return;
                    default:
                        if (((Boolean) obj).booleanValue()) {
                            BiometricFragment biometricFragment6 = this.this$0;
                            biometricFragment6.cancelAuthentication(1);
                            biometricFragment6.dismiss();
                            BiometricViewModel biometricViewModel6 = biometricFragment6.mViewModel;
                            if (biometricViewModel6.mIsFingerprintDialogCancelPending == null) {
                                biometricViewModel6.mIsFingerprintDialogCancelPending = new MutableLiveData();
                            }
                            BiometricViewModel.updateValue(biometricViewModel6.mIsFingerprintDialogCancelPending, Boolean.FALSE);
                            return;
                        }
                        return;
                }
            }
        });
        BiometricViewModel biometricViewModel2 = this.mViewModel;
        if (biometricViewModel2.mAuthenticationError == null) {
            biometricViewModel2.mAuthenticationError = new MutableLiveData();
        }
        final int i2 = 1;
        biometricViewModel2.mAuthenticationError.observe(this, new Observer(this) { // from class: androidx.biometric.BiometricFragment.1
            public final /* synthetic */ BiometricFragment this$0;

            {
                this.this$0 = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:98:0x0179, code lost:
            
                if (r10 == false) goto L105;
             */
            @Override // androidx.lifecycle.Observer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onChanged(Object obj) {
                boolean z;
                boolean isDeviceSecure;
                switch (i2) {
                    case 0:
                        BiometricPrompt$AuthenticationResult biometricPrompt$AuthenticationResult = (BiometricPrompt$AuthenticationResult) obj;
                        if (biometricPrompt$AuthenticationResult != null) {
                            BiometricFragment biometricFragment = this.this$0;
                            biometricFragment.sendSuccessAndDismiss(biometricPrompt$AuthenticationResult);
                            BiometricViewModel biometricViewModel22 = biometricFragment.mViewModel;
                            if (biometricViewModel22.mAuthenticationResult == null) {
                                biometricViewModel22.mAuthenticationResult = new MutableLiveData();
                            }
                            BiometricViewModel.updateValue(biometricViewModel22.mAuthenticationResult, null);
                            return;
                        }
                        return;
                    case 1:
                        BiometricErrorData biometricErrorData = (BiometricErrorData) obj;
                        if (biometricErrorData != null) {
                            int i22 = biometricErrorData.mErrorCode;
                            CharSequence charSequence = biometricErrorData.mErrorMessage;
                            switch (i22) {
                                case 1:
                                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                case 15:
                                    break;
                                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                                default:
                                    i22 = 8;
                                    break;
                            }
                            BiometricFragment biometricFragment2 = this.this$0;
                            Context context = biometricFragment2.getContext();
                            int i3 = Build.VERSION.SDK_INT;
                            int i4 = 0;
                            if (i3 < 29 && ((i22 == 7 || i22 == 9) && context != null)) {
                                KeyguardManager keyguardManager = KeyguardUtils$Api23Impl.getKeyguardManager(context);
                                if (keyguardManager == null) {
                                    isDeviceSecure = false;
                                } else {
                                    isDeviceSecure = KeyguardUtils$Api23Impl.isDeviceSecure(keyguardManager);
                                }
                                if (isDeviceSecure && BundleKt.isDeviceCredentialAllowed(biometricFragment2.mViewModel.getAllowedAuthenticators())) {
                                    biometricFragment2.launchConfirmCredentialActivity();
                                    biometricFragment2.mViewModel.setAuthenticationError(null);
                                    return;
                                }
                            }
                            if (biometricFragment2.isUsingFingerprintDialog()) {
                                if (charSequence == null) {
                                    charSequence = BundleKt.getFingerprintErrorString(biometricFragment2.getContext(), i22);
                                }
                                if (i22 == 5) {
                                    int i5 = biometricFragment2.mViewModel.mCanceledFrom;
                                    if (i5 == 0 || i5 == 3) {
                                        biometricFragment2.sendErrorToClient(i22, charSequence);
                                    }
                                    biometricFragment2.dismiss();
                                } else {
                                    if (biometricFragment2.mViewModel.mIsFingerprintDialogDismissedInstantly) {
                                        biometricFragment2.sendErrorAndDismiss(i22, charSequence);
                                    } else {
                                        biometricFragment2.showFingerprintErrorMessage(charSequence);
                                        Handler handler = biometricFragment2.mHandler;
                                        AnonymousClass8 anonymousClass8 = new AnonymousClass8(biometricFragment2, i22, charSequence, 0);
                                        Context context2 = biometricFragment2.getContext();
                                        if (context2 != null) {
                                            String str = Build.MODEL;
                                            if (i3 == 28 && str != null) {
                                                for (String str2 : context2.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes)) {
                                                    if (str.startsWith(str2)) {
                                                        z = true;
                                                        break;
                                                    }
                                                }
                                            }
                                            z = false;
                                            break;
                                        }
                                        i4 = 2000;
                                        handler.postDelayed(anonymousClass8, i4);
                                    }
                                    biometricFragment2.mViewModel.mIsFingerprintDialogDismissedInstantly = true;
                                }
                            } else {
                                if (charSequence == null) {
                                    charSequence = biometricFragment2.getString(R.string.default_error_msg) + " " + i22;
                                }
                                biometricFragment2.sendErrorAndDismiss(i22, charSequence);
                            }
                            biometricFragment2.mViewModel.setAuthenticationError(null);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        CharSequence charSequence2 = (CharSequence) obj;
                        if (charSequence2 != null) {
                            BiometricFragment biometricFragment3 = this.this$0;
                            if (biometricFragment3.isUsingFingerprintDialog()) {
                                biometricFragment3.showFingerprintErrorMessage(charSequence2);
                            }
                            biometricFragment3.mViewModel.setAuthenticationError(null);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        if (((Boolean) obj).booleanValue()) {
                            BiometricFragment biometricFragment4 = this.this$0;
                            if (biometricFragment4.isUsingFingerprintDialog()) {
                                biometricFragment4.showFingerprintErrorMessage(biometricFragment4.getString(R.string.fingerprint_not_recognized));
                            }
                            BiometricViewModel biometricViewModel3 = biometricFragment4.mViewModel;
                            if (!biometricViewModel3.mIsAwaitingResult) {
                                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
                            } else {
                                Executor executor = biometricViewModel3.mClientExecutor;
                                if (executor == null) {
                                    executor = new PromptExecutor(1);
                                }
                                executor.execute(new AnonymousClass7(biometricFragment4, 1));
                            }
                            BiometricViewModel biometricViewModel4 = biometricFragment4.mViewModel;
                            if (biometricViewModel4.mIsAuthenticationFailurePending == null) {
                                biometricViewModel4.mIsAuthenticationFailurePending = new MutableLiveData();
                            }
                            BiometricViewModel.updateValue(biometricViewModel4.mIsAuthenticationFailurePending, Boolean.FALSE);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        if (((Boolean) obj).booleanValue()) {
                            BiometricFragment biometricFragment5 = this.this$0;
                            if (biometricFragment5.isManagingDeviceCredentialButton()) {
                                biometricFragment5.launchConfirmCredentialActivity();
                            } else {
                                BiometricViewModel biometricViewModel5 = biometricFragment5.mViewModel;
                                String str3 = biometricViewModel5.mNegativeButtonTextOverride;
                                if (str3 == null) {
                                    if (biometricViewModel5.mPromptInfo != null) {
                                        str3 = "";
                                    } else {
                                        str3 = null;
                                    }
                                }
                                if (str3 == null) {
                                    str3 = biometricFragment5.getString(R.string.default_error_msg);
                                }
                                biometricFragment5.sendErrorAndDismiss(13, str3);
                                biometricFragment5.cancelAuthentication(2);
                            }
                            biometricFragment5.mViewModel.setNegativeButtonPressPending(false);
                            return;
                        }
                        return;
                    default:
                        if (((Boolean) obj).booleanValue()) {
                            BiometricFragment biometricFragment6 = this.this$0;
                            biometricFragment6.cancelAuthentication(1);
                            biometricFragment6.dismiss();
                            BiometricViewModel biometricViewModel6 = biometricFragment6.mViewModel;
                            if (biometricViewModel6.mIsFingerprintDialogCancelPending == null) {
                                biometricViewModel6.mIsFingerprintDialogCancelPending = new MutableLiveData();
                            }
                            BiometricViewModel.updateValue(biometricViewModel6.mIsFingerprintDialogCancelPending, Boolean.FALSE);
                            return;
                        }
                        return;
                }
            }
        });
        BiometricViewModel biometricViewModel3 = this.mViewModel;
        if (biometricViewModel3.mAuthenticationHelpMessage == null) {
            biometricViewModel3.mAuthenticationHelpMessage = new MutableLiveData();
        }
        final int i3 = 2;
        biometricViewModel3.mAuthenticationHelpMessage.observe(this, new Observer(this) { // from class: androidx.biometric.BiometricFragment.1
            public final /* synthetic */ BiometricFragment this$0;

            {
                this.this$0 = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:98:0x0179, code lost:
            
                if (r10 == false) goto L105;
             */
            @Override // androidx.lifecycle.Observer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onChanged(Object obj) {
                boolean z;
                boolean isDeviceSecure;
                switch (i3) {
                    case 0:
                        BiometricPrompt$AuthenticationResult biometricPrompt$AuthenticationResult = (BiometricPrompt$AuthenticationResult) obj;
                        if (biometricPrompt$AuthenticationResult != null) {
                            BiometricFragment biometricFragment = this.this$0;
                            biometricFragment.sendSuccessAndDismiss(biometricPrompt$AuthenticationResult);
                            BiometricViewModel biometricViewModel22 = biometricFragment.mViewModel;
                            if (biometricViewModel22.mAuthenticationResult == null) {
                                biometricViewModel22.mAuthenticationResult = new MutableLiveData();
                            }
                            BiometricViewModel.updateValue(biometricViewModel22.mAuthenticationResult, null);
                            return;
                        }
                        return;
                    case 1:
                        BiometricErrorData biometricErrorData = (BiometricErrorData) obj;
                        if (biometricErrorData != null) {
                            int i22 = biometricErrorData.mErrorCode;
                            CharSequence charSequence = biometricErrorData.mErrorMessage;
                            switch (i22) {
                                case 1:
                                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                case 15:
                                    break;
                                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                                default:
                                    i22 = 8;
                                    break;
                            }
                            BiometricFragment biometricFragment2 = this.this$0;
                            Context context = biometricFragment2.getContext();
                            int i32 = Build.VERSION.SDK_INT;
                            int i4 = 0;
                            if (i32 < 29 && ((i22 == 7 || i22 == 9) && context != null)) {
                                KeyguardManager keyguardManager = KeyguardUtils$Api23Impl.getKeyguardManager(context);
                                if (keyguardManager == null) {
                                    isDeviceSecure = false;
                                } else {
                                    isDeviceSecure = KeyguardUtils$Api23Impl.isDeviceSecure(keyguardManager);
                                }
                                if (isDeviceSecure && BundleKt.isDeviceCredentialAllowed(biometricFragment2.mViewModel.getAllowedAuthenticators())) {
                                    biometricFragment2.launchConfirmCredentialActivity();
                                    biometricFragment2.mViewModel.setAuthenticationError(null);
                                    return;
                                }
                            }
                            if (biometricFragment2.isUsingFingerprintDialog()) {
                                if (charSequence == null) {
                                    charSequence = BundleKt.getFingerprintErrorString(biometricFragment2.getContext(), i22);
                                }
                                if (i22 == 5) {
                                    int i5 = biometricFragment2.mViewModel.mCanceledFrom;
                                    if (i5 == 0 || i5 == 3) {
                                        biometricFragment2.sendErrorToClient(i22, charSequence);
                                    }
                                    biometricFragment2.dismiss();
                                } else {
                                    if (biometricFragment2.mViewModel.mIsFingerprintDialogDismissedInstantly) {
                                        biometricFragment2.sendErrorAndDismiss(i22, charSequence);
                                    } else {
                                        biometricFragment2.showFingerprintErrorMessage(charSequence);
                                        Handler handler = biometricFragment2.mHandler;
                                        AnonymousClass8 anonymousClass8 = new AnonymousClass8(biometricFragment2, i22, charSequence, 0);
                                        Context context2 = biometricFragment2.getContext();
                                        if (context2 != null) {
                                            String str = Build.MODEL;
                                            if (i32 == 28 && str != null) {
                                                for (String str2 : context2.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes)) {
                                                    if (str.startsWith(str2)) {
                                                        z = true;
                                                        break;
                                                    }
                                                }
                                            }
                                            z = false;
                                            break;
                                        }
                                        i4 = 2000;
                                        handler.postDelayed(anonymousClass8, i4);
                                    }
                                    biometricFragment2.mViewModel.mIsFingerprintDialogDismissedInstantly = true;
                                }
                            } else {
                                if (charSequence == null) {
                                    charSequence = biometricFragment2.getString(R.string.default_error_msg) + " " + i22;
                                }
                                biometricFragment2.sendErrorAndDismiss(i22, charSequence);
                            }
                            biometricFragment2.mViewModel.setAuthenticationError(null);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        CharSequence charSequence2 = (CharSequence) obj;
                        if (charSequence2 != null) {
                            BiometricFragment biometricFragment3 = this.this$0;
                            if (biometricFragment3.isUsingFingerprintDialog()) {
                                biometricFragment3.showFingerprintErrorMessage(charSequence2);
                            }
                            biometricFragment3.mViewModel.setAuthenticationError(null);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        if (((Boolean) obj).booleanValue()) {
                            BiometricFragment biometricFragment4 = this.this$0;
                            if (biometricFragment4.isUsingFingerprintDialog()) {
                                biometricFragment4.showFingerprintErrorMessage(biometricFragment4.getString(R.string.fingerprint_not_recognized));
                            }
                            BiometricViewModel biometricViewModel32 = biometricFragment4.mViewModel;
                            if (!biometricViewModel32.mIsAwaitingResult) {
                                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
                            } else {
                                Executor executor = biometricViewModel32.mClientExecutor;
                                if (executor == null) {
                                    executor = new PromptExecutor(1);
                                }
                                executor.execute(new AnonymousClass7(biometricFragment4, 1));
                            }
                            BiometricViewModel biometricViewModel4 = biometricFragment4.mViewModel;
                            if (biometricViewModel4.mIsAuthenticationFailurePending == null) {
                                biometricViewModel4.mIsAuthenticationFailurePending = new MutableLiveData();
                            }
                            BiometricViewModel.updateValue(biometricViewModel4.mIsAuthenticationFailurePending, Boolean.FALSE);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        if (((Boolean) obj).booleanValue()) {
                            BiometricFragment biometricFragment5 = this.this$0;
                            if (biometricFragment5.isManagingDeviceCredentialButton()) {
                                biometricFragment5.launchConfirmCredentialActivity();
                            } else {
                                BiometricViewModel biometricViewModel5 = biometricFragment5.mViewModel;
                                String str3 = biometricViewModel5.mNegativeButtonTextOverride;
                                if (str3 == null) {
                                    if (biometricViewModel5.mPromptInfo != null) {
                                        str3 = "";
                                    } else {
                                        str3 = null;
                                    }
                                }
                                if (str3 == null) {
                                    str3 = biometricFragment5.getString(R.string.default_error_msg);
                                }
                                biometricFragment5.sendErrorAndDismiss(13, str3);
                                biometricFragment5.cancelAuthentication(2);
                            }
                            biometricFragment5.mViewModel.setNegativeButtonPressPending(false);
                            return;
                        }
                        return;
                    default:
                        if (((Boolean) obj).booleanValue()) {
                            BiometricFragment biometricFragment6 = this.this$0;
                            biometricFragment6.cancelAuthentication(1);
                            biometricFragment6.dismiss();
                            BiometricViewModel biometricViewModel6 = biometricFragment6.mViewModel;
                            if (biometricViewModel6.mIsFingerprintDialogCancelPending == null) {
                                biometricViewModel6.mIsFingerprintDialogCancelPending = new MutableLiveData();
                            }
                            BiometricViewModel.updateValue(biometricViewModel6.mIsFingerprintDialogCancelPending, Boolean.FALSE);
                            return;
                        }
                        return;
                }
            }
        });
        BiometricViewModel biometricViewModel4 = this.mViewModel;
        if (biometricViewModel4.mIsAuthenticationFailurePending == null) {
            biometricViewModel4.mIsAuthenticationFailurePending = new MutableLiveData();
        }
        final int i4 = 3;
        biometricViewModel4.mIsAuthenticationFailurePending.observe(this, new Observer(this) { // from class: androidx.biometric.BiometricFragment.1
            public final /* synthetic */ BiometricFragment this$0;

            {
                this.this$0 = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:98:0x0179, code lost:
            
                if (r10 == false) goto L105;
             */
            @Override // androidx.lifecycle.Observer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onChanged(Object obj) {
                boolean z;
                boolean isDeviceSecure;
                switch (i4) {
                    case 0:
                        BiometricPrompt$AuthenticationResult biometricPrompt$AuthenticationResult = (BiometricPrompt$AuthenticationResult) obj;
                        if (biometricPrompt$AuthenticationResult != null) {
                            BiometricFragment biometricFragment = this.this$0;
                            biometricFragment.sendSuccessAndDismiss(biometricPrompt$AuthenticationResult);
                            BiometricViewModel biometricViewModel22 = biometricFragment.mViewModel;
                            if (biometricViewModel22.mAuthenticationResult == null) {
                                biometricViewModel22.mAuthenticationResult = new MutableLiveData();
                            }
                            BiometricViewModel.updateValue(biometricViewModel22.mAuthenticationResult, null);
                            return;
                        }
                        return;
                    case 1:
                        BiometricErrorData biometricErrorData = (BiometricErrorData) obj;
                        if (biometricErrorData != null) {
                            int i22 = biometricErrorData.mErrorCode;
                            CharSequence charSequence = biometricErrorData.mErrorMessage;
                            switch (i22) {
                                case 1:
                                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                case 15:
                                    break;
                                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                                default:
                                    i22 = 8;
                                    break;
                            }
                            BiometricFragment biometricFragment2 = this.this$0;
                            Context context = biometricFragment2.getContext();
                            int i32 = Build.VERSION.SDK_INT;
                            int i42 = 0;
                            if (i32 < 29 && ((i22 == 7 || i22 == 9) && context != null)) {
                                KeyguardManager keyguardManager = KeyguardUtils$Api23Impl.getKeyguardManager(context);
                                if (keyguardManager == null) {
                                    isDeviceSecure = false;
                                } else {
                                    isDeviceSecure = KeyguardUtils$Api23Impl.isDeviceSecure(keyguardManager);
                                }
                                if (isDeviceSecure && BundleKt.isDeviceCredentialAllowed(biometricFragment2.mViewModel.getAllowedAuthenticators())) {
                                    biometricFragment2.launchConfirmCredentialActivity();
                                    biometricFragment2.mViewModel.setAuthenticationError(null);
                                    return;
                                }
                            }
                            if (biometricFragment2.isUsingFingerprintDialog()) {
                                if (charSequence == null) {
                                    charSequence = BundleKt.getFingerprintErrorString(biometricFragment2.getContext(), i22);
                                }
                                if (i22 == 5) {
                                    int i5 = biometricFragment2.mViewModel.mCanceledFrom;
                                    if (i5 == 0 || i5 == 3) {
                                        biometricFragment2.sendErrorToClient(i22, charSequence);
                                    }
                                    biometricFragment2.dismiss();
                                } else {
                                    if (biometricFragment2.mViewModel.mIsFingerprintDialogDismissedInstantly) {
                                        biometricFragment2.sendErrorAndDismiss(i22, charSequence);
                                    } else {
                                        biometricFragment2.showFingerprintErrorMessage(charSequence);
                                        Handler handler = biometricFragment2.mHandler;
                                        AnonymousClass8 anonymousClass8 = new AnonymousClass8(biometricFragment2, i22, charSequence, 0);
                                        Context context2 = biometricFragment2.getContext();
                                        if (context2 != null) {
                                            String str = Build.MODEL;
                                            if (i32 == 28 && str != null) {
                                                for (String str2 : context2.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes)) {
                                                    if (str.startsWith(str2)) {
                                                        z = true;
                                                        break;
                                                    }
                                                }
                                            }
                                            z = false;
                                            break;
                                        }
                                        i42 = 2000;
                                        handler.postDelayed(anonymousClass8, i42);
                                    }
                                    biometricFragment2.mViewModel.mIsFingerprintDialogDismissedInstantly = true;
                                }
                            } else {
                                if (charSequence == null) {
                                    charSequence = biometricFragment2.getString(R.string.default_error_msg) + " " + i22;
                                }
                                biometricFragment2.sendErrorAndDismiss(i22, charSequence);
                            }
                            biometricFragment2.mViewModel.setAuthenticationError(null);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        CharSequence charSequence2 = (CharSequence) obj;
                        if (charSequence2 != null) {
                            BiometricFragment biometricFragment3 = this.this$0;
                            if (biometricFragment3.isUsingFingerprintDialog()) {
                                biometricFragment3.showFingerprintErrorMessage(charSequence2);
                            }
                            biometricFragment3.mViewModel.setAuthenticationError(null);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        if (((Boolean) obj).booleanValue()) {
                            BiometricFragment biometricFragment4 = this.this$0;
                            if (biometricFragment4.isUsingFingerprintDialog()) {
                                biometricFragment4.showFingerprintErrorMessage(biometricFragment4.getString(R.string.fingerprint_not_recognized));
                            }
                            BiometricViewModel biometricViewModel32 = biometricFragment4.mViewModel;
                            if (!biometricViewModel32.mIsAwaitingResult) {
                                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
                            } else {
                                Executor executor = biometricViewModel32.mClientExecutor;
                                if (executor == null) {
                                    executor = new PromptExecutor(1);
                                }
                                executor.execute(new AnonymousClass7(biometricFragment4, 1));
                            }
                            BiometricViewModel biometricViewModel42 = biometricFragment4.mViewModel;
                            if (biometricViewModel42.mIsAuthenticationFailurePending == null) {
                                biometricViewModel42.mIsAuthenticationFailurePending = new MutableLiveData();
                            }
                            BiometricViewModel.updateValue(biometricViewModel42.mIsAuthenticationFailurePending, Boolean.FALSE);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        if (((Boolean) obj).booleanValue()) {
                            BiometricFragment biometricFragment5 = this.this$0;
                            if (biometricFragment5.isManagingDeviceCredentialButton()) {
                                biometricFragment5.launchConfirmCredentialActivity();
                            } else {
                                BiometricViewModel biometricViewModel5 = biometricFragment5.mViewModel;
                                String str3 = biometricViewModel5.mNegativeButtonTextOverride;
                                if (str3 == null) {
                                    if (biometricViewModel5.mPromptInfo != null) {
                                        str3 = "";
                                    } else {
                                        str3 = null;
                                    }
                                }
                                if (str3 == null) {
                                    str3 = biometricFragment5.getString(R.string.default_error_msg);
                                }
                                biometricFragment5.sendErrorAndDismiss(13, str3);
                                biometricFragment5.cancelAuthentication(2);
                            }
                            biometricFragment5.mViewModel.setNegativeButtonPressPending(false);
                            return;
                        }
                        return;
                    default:
                        if (((Boolean) obj).booleanValue()) {
                            BiometricFragment biometricFragment6 = this.this$0;
                            biometricFragment6.cancelAuthentication(1);
                            biometricFragment6.dismiss();
                            BiometricViewModel biometricViewModel6 = biometricFragment6.mViewModel;
                            if (biometricViewModel6.mIsFingerprintDialogCancelPending == null) {
                                biometricViewModel6.mIsFingerprintDialogCancelPending = new MutableLiveData();
                            }
                            BiometricViewModel.updateValue(biometricViewModel6.mIsFingerprintDialogCancelPending, Boolean.FALSE);
                            return;
                        }
                        return;
                }
            }
        });
        BiometricViewModel biometricViewModel5 = this.mViewModel;
        if (biometricViewModel5.mIsNegativeButtonPressPending == null) {
            biometricViewModel5.mIsNegativeButtonPressPending = new MutableLiveData();
        }
        final int i5 = 4;
        biometricViewModel5.mIsNegativeButtonPressPending.observe(this, new Observer(this) { // from class: androidx.biometric.BiometricFragment.1
            public final /* synthetic */ BiometricFragment this$0;

            {
                this.this$0 = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:98:0x0179, code lost:
            
                if (r10 == false) goto L105;
             */
            @Override // androidx.lifecycle.Observer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onChanged(Object obj) {
                boolean z;
                boolean isDeviceSecure;
                switch (i5) {
                    case 0:
                        BiometricPrompt$AuthenticationResult biometricPrompt$AuthenticationResult = (BiometricPrompt$AuthenticationResult) obj;
                        if (biometricPrompt$AuthenticationResult != null) {
                            BiometricFragment biometricFragment = this.this$0;
                            biometricFragment.sendSuccessAndDismiss(biometricPrompt$AuthenticationResult);
                            BiometricViewModel biometricViewModel22 = biometricFragment.mViewModel;
                            if (biometricViewModel22.mAuthenticationResult == null) {
                                biometricViewModel22.mAuthenticationResult = new MutableLiveData();
                            }
                            BiometricViewModel.updateValue(biometricViewModel22.mAuthenticationResult, null);
                            return;
                        }
                        return;
                    case 1:
                        BiometricErrorData biometricErrorData = (BiometricErrorData) obj;
                        if (biometricErrorData != null) {
                            int i22 = biometricErrorData.mErrorCode;
                            CharSequence charSequence = biometricErrorData.mErrorMessage;
                            switch (i22) {
                                case 1:
                                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                case 15:
                                    break;
                                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                                default:
                                    i22 = 8;
                                    break;
                            }
                            BiometricFragment biometricFragment2 = this.this$0;
                            Context context = biometricFragment2.getContext();
                            int i32 = Build.VERSION.SDK_INT;
                            int i42 = 0;
                            if (i32 < 29 && ((i22 == 7 || i22 == 9) && context != null)) {
                                KeyguardManager keyguardManager = KeyguardUtils$Api23Impl.getKeyguardManager(context);
                                if (keyguardManager == null) {
                                    isDeviceSecure = false;
                                } else {
                                    isDeviceSecure = KeyguardUtils$Api23Impl.isDeviceSecure(keyguardManager);
                                }
                                if (isDeviceSecure && BundleKt.isDeviceCredentialAllowed(biometricFragment2.mViewModel.getAllowedAuthenticators())) {
                                    biometricFragment2.launchConfirmCredentialActivity();
                                    biometricFragment2.mViewModel.setAuthenticationError(null);
                                    return;
                                }
                            }
                            if (biometricFragment2.isUsingFingerprintDialog()) {
                                if (charSequence == null) {
                                    charSequence = BundleKt.getFingerprintErrorString(biometricFragment2.getContext(), i22);
                                }
                                if (i22 == 5) {
                                    int i52 = biometricFragment2.mViewModel.mCanceledFrom;
                                    if (i52 == 0 || i52 == 3) {
                                        biometricFragment2.sendErrorToClient(i22, charSequence);
                                    }
                                    biometricFragment2.dismiss();
                                } else {
                                    if (biometricFragment2.mViewModel.mIsFingerprintDialogDismissedInstantly) {
                                        biometricFragment2.sendErrorAndDismiss(i22, charSequence);
                                    } else {
                                        biometricFragment2.showFingerprintErrorMessage(charSequence);
                                        Handler handler = biometricFragment2.mHandler;
                                        AnonymousClass8 anonymousClass8 = new AnonymousClass8(biometricFragment2, i22, charSequence, 0);
                                        Context context2 = biometricFragment2.getContext();
                                        if (context2 != null) {
                                            String str = Build.MODEL;
                                            if (i32 == 28 && str != null) {
                                                for (String str2 : context2.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes)) {
                                                    if (str.startsWith(str2)) {
                                                        z = true;
                                                        break;
                                                    }
                                                }
                                            }
                                            z = false;
                                            break;
                                        }
                                        i42 = 2000;
                                        handler.postDelayed(anonymousClass8, i42);
                                    }
                                    biometricFragment2.mViewModel.mIsFingerprintDialogDismissedInstantly = true;
                                }
                            } else {
                                if (charSequence == null) {
                                    charSequence = biometricFragment2.getString(R.string.default_error_msg) + " " + i22;
                                }
                                biometricFragment2.sendErrorAndDismiss(i22, charSequence);
                            }
                            biometricFragment2.mViewModel.setAuthenticationError(null);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        CharSequence charSequence2 = (CharSequence) obj;
                        if (charSequence2 != null) {
                            BiometricFragment biometricFragment3 = this.this$0;
                            if (biometricFragment3.isUsingFingerprintDialog()) {
                                biometricFragment3.showFingerprintErrorMessage(charSequence2);
                            }
                            biometricFragment3.mViewModel.setAuthenticationError(null);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        if (((Boolean) obj).booleanValue()) {
                            BiometricFragment biometricFragment4 = this.this$0;
                            if (biometricFragment4.isUsingFingerprintDialog()) {
                                biometricFragment4.showFingerprintErrorMessage(biometricFragment4.getString(R.string.fingerprint_not_recognized));
                            }
                            BiometricViewModel biometricViewModel32 = biometricFragment4.mViewModel;
                            if (!biometricViewModel32.mIsAwaitingResult) {
                                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
                            } else {
                                Executor executor = biometricViewModel32.mClientExecutor;
                                if (executor == null) {
                                    executor = new PromptExecutor(1);
                                }
                                executor.execute(new AnonymousClass7(biometricFragment4, 1));
                            }
                            BiometricViewModel biometricViewModel42 = biometricFragment4.mViewModel;
                            if (biometricViewModel42.mIsAuthenticationFailurePending == null) {
                                biometricViewModel42.mIsAuthenticationFailurePending = new MutableLiveData();
                            }
                            BiometricViewModel.updateValue(biometricViewModel42.mIsAuthenticationFailurePending, Boolean.FALSE);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        if (((Boolean) obj).booleanValue()) {
                            BiometricFragment biometricFragment5 = this.this$0;
                            if (biometricFragment5.isManagingDeviceCredentialButton()) {
                                biometricFragment5.launchConfirmCredentialActivity();
                            } else {
                                BiometricViewModel biometricViewModel52 = biometricFragment5.mViewModel;
                                String str3 = biometricViewModel52.mNegativeButtonTextOverride;
                                if (str3 == null) {
                                    if (biometricViewModel52.mPromptInfo != null) {
                                        str3 = "";
                                    } else {
                                        str3 = null;
                                    }
                                }
                                if (str3 == null) {
                                    str3 = biometricFragment5.getString(R.string.default_error_msg);
                                }
                                biometricFragment5.sendErrorAndDismiss(13, str3);
                                biometricFragment5.cancelAuthentication(2);
                            }
                            biometricFragment5.mViewModel.setNegativeButtonPressPending(false);
                            return;
                        }
                        return;
                    default:
                        if (((Boolean) obj).booleanValue()) {
                            BiometricFragment biometricFragment6 = this.this$0;
                            biometricFragment6.cancelAuthentication(1);
                            biometricFragment6.dismiss();
                            BiometricViewModel biometricViewModel6 = biometricFragment6.mViewModel;
                            if (biometricViewModel6.mIsFingerprintDialogCancelPending == null) {
                                biometricViewModel6.mIsFingerprintDialogCancelPending = new MutableLiveData();
                            }
                            BiometricViewModel.updateValue(biometricViewModel6.mIsFingerprintDialogCancelPending, Boolean.FALSE);
                            return;
                        }
                        return;
                }
            }
        });
        BiometricViewModel biometricViewModel6 = this.mViewModel;
        if (biometricViewModel6.mIsFingerprintDialogCancelPending == null) {
            biometricViewModel6.mIsFingerprintDialogCancelPending = new MutableLiveData();
        }
        final int i6 = 5;
        biometricViewModel6.mIsFingerprintDialogCancelPending.observe(this, new Observer(this) { // from class: androidx.biometric.BiometricFragment.1
            public final /* synthetic */ BiometricFragment this$0;

            {
                this.this$0 = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:98:0x0179, code lost:
            
                if (r10 == false) goto L105;
             */
            @Override // androidx.lifecycle.Observer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onChanged(Object obj) {
                boolean z;
                boolean isDeviceSecure;
                switch (i6) {
                    case 0:
                        BiometricPrompt$AuthenticationResult biometricPrompt$AuthenticationResult = (BiometricPrompt$AuthenticationResult) obj;
                        if (biometricPrompt$AuthenticationResult != null) {
                            BiometricFragment biometricFragment = this.this$0;
                            biometricFragment.sendSuccessAndDismiss(biometricPrompt$AuthenticationResult);
                            BiometricViewModel biometricViewModel22 = biometricFragment.mViewModel;
                            if (biometricViewModel22.mAuthenticationResult == null) {
                                biometricViewModel22.mAuthenticationResult = new MutableLiveData();
                            }
                            BiometricViewModel.updateValue(biometricViewModel22.mAuthenticationResult, null);
                            return;
                        }
                        return;
                    case 1:
                        BiometricErrorData biometricErrorData = (BiometricErrorData) obj;
                        if (biometricErrorData != null) {
                            int i22 = biometricErrorData.mErrorCode;
                            CharSequence charSequence = biometricErrorData.mErrorMessage;
                            switch (i22) {
                                case 1:
                                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                case 15:
                                    break;
                                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                                default:
                                    i22 = 8;
                                    break;
                            }
                            BiometricFragment biometricFragment2 = this.this$0;
                            Context context = biometricFragment2.getContext();
                            int i32 = Build.VERSION.SDK_INT;
                            int i42 = 0;
                            if (i32 < 29 && ((i22 == 7 || i22 == 9) && context != null)) {
                                KeyguardManager keyguardManager = KeyguardUtils$Api23Impl.getKeyguardManager(context);
                                if (keyguardManager == null) {
                                    isDeviceSecure = false;
                                } else {
                                    isDeviceSecure = KeyguardUtils$Api23Impl.isDeviceSecure(keyguardManager);
                                }
                                if (isDeviceSecure && BundleKt.isDeviceCredentialAllowed(biometricFragment2.mViewModel.getAllowedAuthenticators())) {
                                    biometricFragment2.launchConfirmCredentialActivity();
                                    biometricFragment2.mViewModel.setAuthenticationError(null);
                                    return;
                                }
                            }
                            if (biometricFragment2.isUsingFingerprintDialog()) {
                                if (charSequence == null) {
                                    charSequence = BundleKt.getFingerprintErrorString(biometricFragment2.getContext(), i22);
                                }
                                if (i22 == 5) {
                                    int i52 = biometricFragment2.mViewModel.mCanceledFrom;
                                    if (i52 == 0 || i52 == 3) {
                                        biometricFragment2.sendErrorToClient(i22, charSequence);
                                    }
                                    biometricFragment2.dismiss();
                                } else {
                                    if (biometricFragment2.mViewModel.mIsFingerprintDialogDismissedInstantly) {
                                        biometricFragment2.sendErrorAndDismiss(i22, charSequence);
                                    } else {
                                        biometricFragment2.showFingerprintErrorMessage(charSequence);
                                        Handler handler = biometricFragment2.mHandler;
                                        AnonymousClass8 anonymousClass8 = new AnonymousClass8(biometricFragment2, i22, charSequence, 0);
                                        Context context2 = biometricFragment2.getContext();
                                        if (context2 != null) {
                                            String str = Build.MODEL;
                                            if (i32 == 28 && str != null) {
                                                for (String str2 : context2.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes)) {
                                                    if (str.startsWith(str2)) {
                                                        z = true;
                                                        break;
                                                    }
                                                }
                                            }
                                            z = false;
                                            break;
                                        }
                                        i42 = 2000;
                                        handler.postDelayed(anonymousClass8, i42);
                                    }
                                    biometricFragment2.mViewModel.mIsFingerprintDialogDismissedInstantly = true;
                                }
                            } else {
                                if (charSequence == null) {
                                    charSequence = biometricFragment2.getString(R.string.default_error_msg) + " " + i22;
                                }
                                biometricFragment2.sendErrorAndDismiss(i22, charSequence);
                            }
                            biometricFragment2.mViewModel.setAuthenticationError(null);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        CharSequence charSequence2 = (CharSequence) obj;
                        if (charSequence2 != null) {
                            BiometricFragment biometricFragment3 = this.this$0;
                            if (biometricFragment3.isUsingFingerprintDialog()) {
                                biometricFragment3.showFingerprintErrorMessage(charSequence2);
                            }
                            biometricFragment3.mViewModel.setAuthenticationError(null);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        if (((Boolean) obj).booleanValue()) {
                            BiometricFragment biometricFragment4 = this.this$0;
                            if (biometricFragment4.isUsingFingerprintDialog()) {
                                biometricFragment4.showFingerprintErrorMessage(biometricFragment4.getString(R.string.fingerprint_not_recognized));
                            }
                            BiometricViewModel biometricViewModel32 = biometricFragment4.mViewModel;
                            if (!biometricViewModel32.mIsAwaitingResult) {
                                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
                            } else {
                                Executor executor = biometricViewModel32.mClientExecutor;
                                if (executor == null) {
                                    executor = new PromptExecutor(1);
                                }
                                executor.execute(new AnonymousClass7(biometricFragment4, 1));
                            }
                            BiometricViewModel biometricViewModel42 = biometricFragment4.mViewModel;
                            if (biometricViewModel42.mIsAuthenticationFailurePending == null) {
                                biometricViewModel42.mIsAuthenticationFailurePending = new MutableLiveData();
                            }
                            BiometricViewModel.updateValue(biometricViewModel42.mIsAuthenticationFailurePending, Boolean.FALSE);
                            return;
                        }
                        return;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        if (((Boolean) obj).booleanValue()) {
                            BiometricFragment biometricFragment5 = this.this$0;
                            if (biometricFragment5.isManagingDeviceCredentialButton()) {
                                biometricFragment5.launchConfirmCredentialActivity();
                            } else {
                                BiometricViewModel biometricViewModel52 = biometricFragment5.mViewModel;
                                String str3 = biometricViewModel52.mNegativeButtonTextOverride;
                                if (str3 == null) {
                                    if (biometricViewModel52.mPromptInfo != null) {
                                        str3 = "";
                                    } else {
                                        str3 = null;
                                    }
                                }
                                if (str3 == null) {
                                    str3 = biometricFragment5.getString(R.string.default_error_msg);
                                }
                                biometricFragment5.sendErrorAndDismiss(13, str3);
                                biometricFragment5.cancelAuthentication(2);
                            }
                            biometricFragment5.mViewModel.setNegativeButtonPressPending(false);
                            return;
                        }
                        return;
                    default:
                        if (((Boolean) obj).booleanValue()) {
                            BiometricFragment biometricFragment6 = this.this$0;
                            biometricFragment6.cancelAuthentication(1);
                            biometricFragment6.dismiss();
                            BiometricViewModel biometricViewModel62 = biometricFragment6.mViewModel;
                            if (biometricViewModel62.mIsFingerprintDialogCancelPending == null) {
                                biometricViewModel62.mIsFingerprintDialogCancelPending = new MutableLiveData();
                            }
                            BiometricViewModel.updateValue(biometricViewModel62.mIsFingerprintDialogCancelPending, Boolean.FALSE);
                            return;
                        }
                        return;
                }
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        this.mCalled = true;
        if (Build.VERSION.SDK_INT == 29 && BundleKt.isDeviceCredentialAllowed(this.mViewModel.getAllowedAuthenticators())) {
            BiometricViewModel biometricViewModel = this.mViewModel;
            biometricViewModel.mIsIgnoringCancel = true;
            this.mHandler.postDelayed(new StopDelayingPromptRunnable(biometricViewModel, 2), 250L);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        this.mCalled = true;
        if (Build.VERSION.SDK_INT < 29 && !this.mViewModel.mIsConfirmingDeviceCredential) {
            AppCompatActivity activity = getActivity();
            if (activity == null || !activity.isChangingConfigurations()) {
                cancelAuthentication(0);
            }
        }
    }

    public final void sendErrorAndDismiss(int i, CharSequence charSequence) {
        sendErrorToClient(i, charSequence);
        dismiss();
    }

    public final void sendErrorToClient(int i, CharSequence charSequence) {
        BiometricViewModel biometricViewModel = this.mViewModel;
        if (biometricViewModel.mIsConfirmingDeviceCredential) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
            return;
        }
        if (!biometricViewModel.mIsAwaitingResult) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
            return;
        }
        biometricViewModel.mIsAwaitingResult = false;
        Executor executor = biometricViewModel.mClientExecutor;
        if (executor == null) {
            executor = new PromptExecutor(1);
        }
        executor.execute(new AnonymousClass8(this, i, charSequence, 1));
    }

    public final void sendSuccessAndDismiss(BiometricPrompt$AuthenticationResult biometricPrompt$AuthenticationResult) {
        BiometricViewModel biometricViewModel = this.mViewModel;
        if (!biometricViewModel.mIsAwaitingResult) {
            Log.w("BiometricFragment", "Success not sent to client. Client is not awaiting a result.");
        } else {
            biometricViewModel.mIsAwaitingResult = false;
            Executor executor = biometricViewModel.mClientExecutor;
            if (executor == null) {
                executor = new PromptExecutor(1);
            }
            executor.execute(new ActivityRecreator.AnonymousClass1(this, 1, biometricPrompt$AuthenticationResult));
        }
        dismiss();
    }

    public final void showFingerprintErrorMessage(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = getString(R.string.default_error_msg);
        }
        this.mViewModel.setFingerprintDialogState(2);
        this.mViewModel.setFingerprintDialogHelpMessage(charSequence);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void showPromptForAuthentication() {
        CharSequence charSequence;
        String str;
        IdentityCredential identityCredential;
        int i;
        FingerprintManagerCompat$CryptoObject fingerprintManagerCompat$CryptoObject;
        BiometricViewModel biometricViewModel;
        KeyPair keyPair;
        BiometricViewModel biometricViewModel2;
        MenuHostHelper menuHostHelper;
        FingerprintManager fingerprintManagerOrNull;
        if (!this.mViewModel.mIsPromptShowing) {
            if (getContext() == null) {
                Log.w("BiometricFragment", "Not showing biometric prompt. Context is null.");
                return;
            }
            BiometricViewModel biometricViewModel3 = this.mViewModel;
            biometricViewModel3.mIsPromptShowing = true;
            biometricViewModel3.mIsAwaitingResult = true;
            String str2 = null;
            CancellationSignal cancellationSignal = null;
            if (isUsingFingerprintDialog()) {
                Context applicationContext = requireContext().getApplicationContext();
                FingerprintManager fingerprintManagerOrNull2 = FingerprintManagerCompat$Api23Impl.getFingerprintManagerOrNull(applicationContext);
                if (fingerprintManagerOrNull2 != null && FingerprintManagerCompat$Api23Impl.isHardwareDetected(fingerprintManagerOrNull2)) {
                    FingerprintManager fingerprintManagerOrNull3 = FingerprintManagerCompat$Api23Impl.getFingerprintManagerOrNull(applicationContext);
                    if (fingerprintManagerOrNull3 != null && FingerprintManagerCompat$Api23Impl.hasEnrolledFingerprints(fingerprintManagerOrNull3)) {
                        i = 0;
                    } else {
                        i = 11;
                    }
                } else {
                    i = 12;
                }
                if (i != 0) {
                    sendErrorAndDismiss(i, BundleKt.getFingerprintErrorString(applicationContext, i));
                    return;
                }
                if (isAdded()) {
                    this.mViewModel.mIsFingerprintDialogDismissedInstantly = true;
                    String str3 = Build.MODEL;
                    if (Build.VERSION.SDK_INT == 28 && str3 != null) {
                        for (String str4 : applicationContext.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes)) {
                            if (str3.startsWith(str4)) {
                                break;
                            }
                        }
                    }
                    this.mHandler.postDelayed(new AnonymousClass7(this, 0), 500L);
                    new FingerprintDialogFragment().show(getParentFragmentManager(), "androidx.biometric.FingerprintDialogFragment");
                    BiometricViewModel biometricViewModel4 = this.mViewModel;
                    biometricViewModel4.mCanceledFrom = 0;
                    MetadataRepo metadataRepo = biometricViewModel4.mCryptoObject;
                    try {
                        if (metadataRepo != null) {
                            Cipher cipher = (Cipher) metadataRepo.mEmojiCharArray;
                            if (cipher != null) {
                                fingerprintManagerCompat$CryptoObject = new FingerprintManagerCompat$CryptoObject(cipher);
                            } else {
                                Signature signature = (Signature) metadataRepo.mMetadataList;
                                if (signature != null) {
                                    fingerprintManagerCompat$CryptoObject = new FingerprintManagerCompat$CryptoObject(signature);
                                } else {
                                    Mac mac = (Mac) metadataRepo.mRootNode;
                                    if (mac != null) {
                                        fingerprintManagerCompat$CryptoObject = new FingerprintManagerCompat$CryptoObject(mac);
                                    } else if (Build.VERSION.SDK_INT >= 30 && ((IdentityCredential) metadataRepo.mTypeface) != null) {
                                        Log.e("CryptoObjectUtils", "Identity credential is not supported by FingerprintManager.");
                                    }
                                }
                            }
                            biometricViewModel = this.mViewModel;
                            if (biometricViewModel.mCancellationSignalProvider == null) {
                                biometricViewModel.mCancellationSignalProvider = new KeyPair(2, false);
                            }
                            keyPair = biometricViewModel.mCancellationSignalProvider;
                            if (((androidx.core.os.CancellationSignal) keyPair.publicKey) == null) {
                                keyPair.publicKey = new Object();
                            }
                            androidx.core.os.CancellationSignal cancellationSignal2 = (androidx.core.os.CancellationSignal) keyPair.publicKey;
                            biometricViewModel2 = this.mViewModel;
                            if (biometricViewModel2.mAuthenticationCallbackProvider == null) {
                                biometricViewModel2.mAuthenticationCallbackProvider = new MenuHostHelper(new BiometricViewModel.CallbackListener(biometricViewModel2));
                            }
                            menuHostHelper = biometricViewModel2.mAuthenticationCallbackProvider;
                            if (((Fragment.AnonymousClass7) menuHostHelper.mMenuProviders) == null) {
                                menuHostHelper.mMenuProviders = new Fragment.AnonymousClass7(8, menuHostHelper);
                            }
                            final Fragment.AnonymousClass7 anonymousClass7 = (Fragment.AnonymousClass7) menuHostHelper.mMenuProviders;
                            fingerprintManagerOrNull = FingerprintManagerCompat$Api23Impl.getFingerprintManagerOrNull(applicationContext);
                            if (fingerprintManagerOrNull == null) {
                                if (cancellationSignal2 != null) {
                                    synchronized (cancellationSignal2) {
                                        try {
                                            if (cancellationSignal2.mCancellationSignalObj == null) {
                                                CancellationSignal createCancellationSignal = CancellationSignal.Api16Impl.createCancellationSignal();
                                                cancellationSignal2.mCancellationSignalObj = createCancellationSignal;
                                                if (cancellationSignal2.mIsCanceled) {
                                                    CancellationSignal.Api16Impl.cancel(createCancellationSignal);
                                                }
                                            }
                                            cancellationSignal = cancellationSignal2.mCancellationSignalObj;
                                        } finally {
                                        }
                                    }
                                }
                                FingerprintManagerCompat$Api23Impl.authenticate(fingerprintManagerOrNull, FingerprintManagerCompat$Api23Impl.wrapCryptoObject(fingerprintManagerCompat$CryptoObject), cancellationSignal, 0, new FingerprintManager.AuthenticationCallback() { // from class: androidx.core.hardware.fingerprint.FingerprintManagerCompat$1
                                    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
                                    public final void onAuthenticationError(int i2, CharSequence charSequence2) {
                                        ((BiometricViewModel.CallbackListener) ((MenuHostHelper) Fragment.AnonymousClass7.this.this$0).mProviderToLifecycleContainers).onError(i2, charSequence2);
                                    }

                                    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
                                    public final void onAuthenticationFailed() {
                                        WeakReference weakReference = ((BiometricViewModel.CallbackListener) ((MenuHostHelper) Fragment.AnonymousClass7.this.this$0).mProviderToLifecycleContainers).mViewModelRef;
                                        if (weakReference.get() != null && ((BiometricViewModel) weakReference.get()).mIsAwaitingResult) {
                                            BiometricViewModel biometricViewModel5 = (BiometricViewModel) weakReference.get();
                                            if (biometricViewModel5.mIsAuthenticationFailurePending == null) {
                                                biometricViewModel5.mIsAuthenticationFailurePending = new MutableLiveData();
                                            }
                                            BiometricViewModel.updateValue(biometricViewModel5.mIsAuthenticationFailurePending, Boolean.TRUE);
                                        }
                                    }

                                    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
                                    public final void onAuthenticationHelp(int i2, CharSequence charSequence2) {
                                        WeakReference weakReference = ((BiometricViewModel.CallbackListener) ((MenuHostHelper) Fragment.AnonymousClass7.this.this$0).mProviderToLifecycleContainers).mViewModelRef;
                                        if (weakReference.get() != null) {
                                            BiometricViewModel biometricViewModel5 = (BiometricViewModel) weakReference.get();
                                            if (biometricViewModel5.mAuthenticationHelpMessage == null) {
                                                biometricViewModel5.mAuthenticationHelpMessage = new MutableLiveData();
                                            }
                                            BiometricViewModel.updateValue(biometricViewModel5.mAuthenticationHelpMessage, charSequence2);
                                        }
                                    }

                                    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
                                    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
                                        FingerprintManagerCompat$CryptoObject unwrapCryptoObject = FingerprintManagerCompat$Api23Impl.unwrapCryptoObject(FingerprintManagerCompat$Api23Impl.getCryptoObject(authenticationResult));
                                        Fragment.AnonymousClass7 anonymousClass72 = Fragment.AnonymousClass7.this;
                                        anonymousClass72.getClass();
                                        MetadataRepo metadataRepo2 = null;
                                        if (unwrapCryptoObject != null) {
                                            Cipher cipher2 = unwrapCryptoObject.mCipher;
                                            if (cipher2 != null) {
                                                metadataRepo2 = new MetadataRepo(cipher2);
                                            } else {
                                                Signature signature2 = unwrapCryptoObject.mSignature;
                                                if (signature2 != null) {
                                                    metadataRepo2 = new MetadataRepo(signature2);
                                                } else {
                                                    Mac mac2 = unwrapCryptoObject.mMac;
                                                    if (mac2 != null) {
                                                        metadataRepo2 = new MetadataRepo(mac2);
                                                    }
                                                }
                                            }
                                        }
                                        ((BiometricViewModel.CallbackListener) ((MenuHostHelper) anonymousClass72.this$0).mProviderToLifecycleContainers).onSuccess(new BiometricPrompt$AuthenticationResult(metadataRepo2, 2));
                                    }
                                }, null);
                                return;
                            }
                            return;
                        }
                        fingerprintManagerOrNull = FingerprintManagerCompat$Api23Impl.getFingerprintManagerOrNull(applicationContext);
                        if (fingerprintManagerOrNull == null) {
                        }
                    } catch (NullPointerException e) {
                        Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e);
                        sendErrorAndDismiss(1, BundleKt.getFingerprintErrorString(applicationContext, 1));
                        return;
                    }
                    fingerprintManagerCompat$CryptoObject = null;
                    biometricViewModel = this.mViewModel;
                    if (biometricViewModel.mCancellationSignalProvider == null) {
                    }
                    keyPair = biometricViewModel.mCancellationSignalProvider;
                    if (((androidx.core.os.CancellationSignal) keyPair.publicKey) == null) {
                    }
                    androidx.core.os.CancellationSignal cancellationSignal22 = (androidx.core.os.CancellationSignal) keyPair.publicKey;
                    biometricViewModel2 = this.mViewModel;
                    if (biometricViewModel2.mAuthenticationCallbackProvider == null) {
                    }
                    menuHostHelper = biometricViewModel2.mAuthenticationCallbackProvider;
                    if (((Fragment.AnonymousClass7) menuHostHelper.mMenuProviders) == null) {
                    }
                    final Fragment.AnonymousClass7 anonymousClass72 = (Fragment.AnonymousClass7) menuHostHelper.mMenuProviders;
                }
            } else {
                BiometricPrompt.Builder createPromptBuilder = Api28Impl.createPromptBuilder(requireContext().getApplicationContext());
                BiometricViewModel biometricViewModel5 = this.mViewModel;
                Fragment.AnonymousClass7 anonymousClass73 = biometricViewModel5.mPromptInfo;
                if (anonymousClass73 != null) {
                    charSequence = (CharSequence) anonymousClass73.this$0;
                } else {
                    charSequence = null;
                }
                biometricViewModel5.getClass();
                this.mViewModel.getClass();
                if (charSequence != null) {
                    Api28Impl.setTitle(createPromptBuilder, charSequence);
                }
                BiometricViewModel biometricViewModel6 = this.mViewModel;
                String str5 = biometricViewModel6.mNegativeButtonTextOverride;
                if (str5 != null) {
                    str2 = str5;
                } else if (biometricViewModel6.mPromptInfo != null) {
                    str2 = "";
                }
                if (!TextUtils.isEmpty(str2)) {
                    Executor executor = this.mViewModel.mClientExecutor;
                    if (executor == null) {
                        executor = new PromptExecutor(1);
                    }
                    BiometricViewModel biometricViewModel7 = this.mViewModel;
                    if (biometricViewModel7.mNegativeButtonListener == null) {
                        biometricViewModel7.mNegativeButtonListener = new FingerprintDialogFragment.AnonymousClass2(biometricViewModel7);
                    }
                    Api28Impl.setNegativeButton(createPromptBuilder, str2, executor, biometricViewModel7.mNegativeButtonListener);
                }
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 29) {
                    Fragment.AnonymousClass7 anonymousClass74 = this.mViewModel.mPromptInfo;
                    Api29Impl.setConfirmationRequired(createPromptBuilder, true);
                }
                int allowedAuthenticators = this.mViewModel.getAllowedAuthenticators();
                if (i2 >= 30) {
                    Api30Impl.setAllowedAuthenticators(createPromptBuilder, allowedAuthenticators);
                } else if (i2 >= 29) {
                    Api29Impl.setDeviceCredentialAllowed(createPromptBuilder, BundleKt.isDeviceCredentialAllowed(allowedAuthenticators));
                }
                BiometricPrompt buildPrompt = Api28Impl.buildPrompt(createPromptBuilder);
                Context context = getContext();
                MetadataRepo metadataRepo2 = this.mViewModel.mCryptoObject;
                BiometricPrompt.CryptoObject cryptoObject = null;
                if (metadataRepo2 != null) {
                    Cipher cipher2 = (Cipher) metadataRepo2.mEmojiCharArray;
                    if (cipher2 != null) {
                        cryptoObject = CryptoObjectUtils$Api28Impl.create(cipher2);
                    } else {
                        Signature signature2 = (Signature) metadataRepo2.mMetadataList;
                        if (signature2 != null) {
                            cryptoObject = CryptoObjectUtils$Api28Impl.create(signature2);
                        } else {
                            Mac mac2 = (Mac) metadataRepo2.mRootNode;
                            if (mac2 != null) {
                                cryptoObject = CryptoObjectUtils$Api28Impl.create(mac2);
                            } else if (Build.VERSION.SDK_INT >= 30 && (identityCredential = (IdentityCredential) metadataRepo2.mTypeface) != null) {
                                cryptoObject = CryptoObjectUtils$Api30Impl.create(identityCredential);
                            }
                        }
                    }
                }
                BiometricViewModel biometricViewModel8 = this.mViewModel;
                if (biometricViewModel8.mCancellationSignalProvider == null) {
                    biometricViewModel8.mCancellationSignalProvider = new KeyPair(2, false);
                }
                KeyPair keyPair2 = biometricViewModel8.mCancellationSignalProvider;
                if (((android.os.CancellationSignal) keyPair2.privateKey) == null) {
                    keyPair2.privateKey = CancellationSignalProvider$Api16Impl.create();
                }
                android.os.CancellationSignal cancellationSignal3 = (android.os.CancellationSignal) keyPair2.privateKey;
                PromptExecutor promptExecutor = new PromptExecutor(0);
                BiometricViewModel biometricViewModel9 = this.mViewModel;
                if (biometricViewModel9.mAuthenticationCallbackProvider == null) {
                    biometricViewModel9.mAuthenticationCallbackProvider = new MenuHostHelper(new BiometricViewModel.CallbackListener(biometricViewModel9));
                }
                MenuHostHelper menuHostHelper2 = biometricViewModel9.mAuthenticationCallbackProvider;
                if (((BiometricPrompt$AuthenticationCallback) menuHostHelper2.mOnInvalidateMenuCallback) == null) {
                    menuHostHelper2.mOnInvalidateMenuCallback = AuthenticationCallbackProvider$Api28Impl.createCallback((BiometricViewModel.CallbackListener) menuHostHelper2.mProviderToLifecycleContainers);
                }
                BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback = (BiometricPrompt$AuthenticationCallback) menuHostHelper2.mOnInvalidateMenuCallback;
                try {
                    if (cryptoObject == null) {
                        Api28Impl.authenticate(buildPrompt, cancellationSignal3, promptExecutor, biometricPrompt$AuthenticationCallback);
                    } else {
                        Api28Impl.authenticate(buildPrompt, cryptoObject, cancellationSignal3, promptExecutor, biometricPrompt$AuthenticationCallback);
                    }
                } catch (NullPointerException e2) {
                    Log.e("BiometricFragment", "Got NPE while authenticating with biometric prompt.", e2);
                    if (context != null) {
                        str = context.getString(R.string.default_error_msg);
                    } else {
                        str = "";
                    }
                    sendErrorAndDismiss(1, str);
                }
            }
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class StopDelayingPromptRunnable implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public final WeakReference mViewModelRef;

        public StopDelayingPromptRunnable(BiometricFragment biometricFragment) {
            this.$r8$classId = 1;
            this.mViewModelRef = new WeakReference(biometricFragment);
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    WeakReference weakReference = this.mViewModelRef;
                    if (weakReference.get() != null) {
                        ((BiometricViewModel) weakReference.get()).mIsDelayingPrompt = false;
                        return;
                    }
                    return;
                case 1:
                    WeakReference weakReference2 = this.mViewModelRef;
                    if (weakReference2.get() != null) {
                        ((BiometricFragment) weakReference2.get()).showPromptForAuthentication();
                        return;
                    }
                    return;
                default:
                    WeakReference weakReference3 = this.mViewModelRef;
                    if (weakReference3.get() != null) {
                        ((BiometricViewModel) weakReference3.get()).mIsIgnoringCancel = false;
                        return;
                    }
                    return;
            }
        }

        public StopDelayingPromptRunnable(BiometricViewModel biometricViewModel, int i) {
            this.$r8$classId = i;
            switch (i) {
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    this.mViewModelRef = new WeakReference(biometricViewModel);
                    return;
                default:
                    this.mViewModelRef = new WeakReference(biometricViewModel);
                    return;
            }
        }
    }
}
