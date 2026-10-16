package androidx.biometric;

import android.os.Looper;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.arch.core.executor.DefaultTaskExecutor;
import androidx.biometric.FingerprintDialogFragment;
import androidx.core.os.BundleKt;
import androidx.core.view.MenuHostHelper;
import androidx.emoji2.text.MetadataRepo;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData$1;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.portal.wg.lite.crypto.KeyPair;
import com.portal.wg.lite.util.BiometricAuthenticator$$ExternalSyntheticLambda0;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class BiometricViewModel extends ViewModel {
    public MenuHostHelper mAuthenticationCallbackProvider;
    public MutableLiveData mAuthenticationError;
    public MutableLiveData mAuthenticationHelpMessage;
    public MutableLiveData mAuthenticationResult;
    public KeyPair mCancellationSignalProvider;
    public BundleKt mClientCallback;
    public BiometricAuthenticator$$ExternalSyntheticLambda0 mClientExecutor;
    public MetadataRepo mCryptoObject;
    public MutableLiveData mFingerprintDialogHelpMessage;
    public MutableLiveData mFingerprintDialogState;
    public MutableLiveData mIsAuthenticationFailurePending;
    public boolean mIsAwaitingResult;
    public boolean mIsConfirmingDeviceCredential;
    public boolean mIsDelayingPrompt;
    public MutableLiveData mIsFingerprintDialogCancelPending;
    public boolean mIsIgnoringCancel;
    public MutableLiveData mIsNegativeButtonPressPending;
    public boolean mIsPromptShowing;
    public FingerprintDialogFragment.AnonymousClass2 mNegativeButtonListener;
    public String mNegativeButtonTextOverride;
    public Fragment.AnonymousClass7 mPromptInfo;
    public int mCanceledFrom = 0;
    public boolean mIsFingerprintDialogDismissedInstantly = true;
    public int mFingerprintDialogPreviousState = 0;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: androidx.biometric.BiometricViewModel$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 extends BundleKt {
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class CallbackListener extends AuthenticationCallbackProvider$Listener {
        public final WeakReference mViewModelRef;

        public CallbackListener(BiometricViewModel biometricViewModel) {
            this.mViewModelRef = new WeakReference(biometricViewModel);
        }

        @Override // androidx.biometric.AuthenticationCallbackProvider$Listener
        public final void onError(int i, CharSequence charSequence) {
            WeakReference weakReference = this.mViewModelRef;
            if (weakReference.get() != null && !((BiometricViewModel) weakReference.get()).mIsConfirmingDeviceCredential && ((BiometricViewModel) weakReference.get()).mIsAwaitingResult) {
                ((BiometricViewModel) weakReference.get()).setAuthenticationError(new BiometricErrorData(i, charSequence));
            }
        }

        @Override // androidx.biometric.AuthenticationCallbackProvider$Listener
        public final void onSuccess(BiometricPrompt$AuthenticationResult biometricPrompt$AuthenticationResult) {
            WeakReference weakReference = this.mViewModelRef;
            if (weakReference.get() != null && ((BiometricViewModel) weakReference.get()).mIsAwaitingResult) {
                int i = -1;
                if (biometricPrompt$AuthenticationResult.mAuthenticationType == -1) {
                    MetadataRepo metadataRepo = biometricPrompt$AuthenticationResult.mCryptoObject;
                    int allowedAuthenticators = ((BiometricViewModel) weakReference.get()).getAllowedAuthenticators();
                    if ((allowedAuthenticators & 32767) != 0 && !BundleKt.isDeviceCredentialAllowed(allowedAuthenticators)) {
                        i = 2;
                    }
                    biometricPrompt$AuthenticationResult = new BiometricPrompt$AuthenticationResult(metadataRepo, i);
                }
                BiometricViewModel biometricViewModel = (BiometricViewModel) weakReference.get();
                if (biometricViewModel.mAuthenticationResult == null) {
                    biometricViewModel.mAuthenticationResult = new MutableLiveData();
                }
                BiometricViewModel.updateValue(biometricViewModel.mAuthenticationResult, biometricPrompt$AuthenticationResult);
            }
        }
    }

    public static void updateValue(MutableLiveData mutableLiveData, Object obj) {
        boolean z;
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            mutableLiveData.setValue(obj);
            return;
        }
        synchronized (mutableLiveData.mDataLock) {
            if (mutableLiveData.mPendingData == MutableLiveData.NOT_SET) {
                z = true;
            } else {
                z = false;
            }
            mutableLiveData.mPendingData = obj;
        }
        if (!z) {
            return;
        }
        ArchTaskExecutor archTaskExecutor = ArchTaskExecutor.getInstance();
        LiveData$1 liveData$1 = mutableLiveData.mPostValueRunnable;
        DefaultTaskExecutor defaultTaskExecutor = archTaskExecutor.mDelegate;
        if (defaultTaskExecutor.mMainHandler == null) {
            synchronized (defaultTaskExecutor.mLock) {
                try {
                    if (defaultTaskExecutor.mMainHandler == null) {
                        defaultTaskExecutor.mMainHandler = DefaultTaskExecutor.createAsync(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        defaultTaskExecutor.mMainHandler.post(liveData$1);
    }

    public final int getAllowedAuthenticators() {
        if (this.mPromptInfo != null) {
            return 33023;
        }
        return 0;
    }

    public final void setAuthenticationError(BiometricErrorData biometricErrorData) {
        if (this.mAuthenticationError == null) {
            this.mAuthenticationError = new MutableLiveData();
        }
        updateValue(this.mAuthenticationError, biometricErrorData);
    }

    public final void setFingerprintDialogHelpMessage(CharSequence charSequence) {
        if (this.mFingerprintDialogHelpMessage == null) {
            this.mFingerprintDialogHelpMessage = new MutableLiveData();
        }
        updateValue(this.mFingerprintDialogHelpMessage, charSequence);
    }

    public final void setFingerprintDialogState(int i) {
        if (this.mFingerprintDialogState == null) {
            this.mFingerprintDialogState = new MutableLiveData();
        }
        updateValue(this.mFingerprintDialogState, Integer.valueOf(i));
    }

    public final void setNegativeButtonPressPending(boolean z) {
        if (this.mIsNegativeButtonPressPending == null) {
            this.mIsNegativeButtonPressPending = new MutableLiveData();
        }
        updateValue(this.mIsNegativeButtonPressPending, Boolean.valueOf(z));
    }
}
