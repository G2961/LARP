package androidx.biometric;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.os.Build;
import android.security.identity.IdentityCredential;
import androidx.biometric.BiometricViewModel;
import androidx.emoji2.text.MetadataRepo;
import androidx.lifecycle.MutableLiveData;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class AuthenticationCallbackProvider$Api28Impl {
    public static BiometricPrompt$AuthenticationCallback createCallback(final AuthenticationCallbackProvider$Listener authenticationCallbackProvider$Listener) {
        return new BiometricPrompt$AuthenticationCallback() { // from class: androidx.biometric.AuthenticationCallbackProvider$Api28Impl.1
            public void onAuthenticationError(int i, CharSequence charSequence) {
                AuthenticationCallbackProvider$Listener.this.onError(i, charSequence);
            }

            public void onAuthenticationFailed() {
                WeakReference weakReference = ((BiometricViewModel.CallbackListener) AuthenticationCallbackProvider$Listener.this).mViewModelRef;
                if (weakReference.get() != null && ((BiometricViewModel) weakReference.get()).mIsAwaitingResult) {
                    BiometricViewModel biometricViewModel = (BiometricViewModel) weakReference.get();
                    if (biometricViewModel.mIsAuthenticationFailurePending == null) {
                        biometricViewModel.mIsAuthenticationFailurePending = new MutableLiveData();
                    }
                    BiometricViewModel.updateValue(biometricViewModel.mIsAuthenticationFailurePending, Boolean.TRUE);
                }
            }

            public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
                BiometricPrompt.CryptoObject cryptoObject;
                IdentityCredential identityCredential;
                MetadataRepo metadataRepo = null;
                if (authenticationResult != null && (cryptoObject = authenticationResult.getCryptoObject()) != null) {
                    Cipher cipher = CryptoObjectUtils$Api28Impl.getCipher(cryptoObject);
                    if (cipher != null) {
                        metadataRepo = new MetadataRepo(cipher);
                    } else {
                        Signature signature = CryptoObjectUtils$Api28Impl.getSignature(cryptoObject);
                        if (signature != null) {
                            metadataRepo = new MetadataRepo(signature);
                        } else {
                            Mac mac = CryptoObjectUtils$Api28Impl.getMac(cryptoObject);
                            if (mac != null) {
                                metadataRepo = new MetadataRepo(mac);
                            } else if (Build.VERSION.SDK_INT >= 30 && (identityCredential = CryptoObjectUtils$Api30Impl.getIdentityCredential(cryptoObject)) != null) {
                                metadataRepo = new MetadataRepo(identityCredential);
                            }
                        }
                    }
                }
                int i = Build.VERSION.SDK_INT;
                int i2 = -1;
                if (i >= 30) {
                    if (authenticationResult != null) {
                        i2 = AuthenticationCallbackProvider$Api30Impl.getAuthenticationType(authenticationResult);
                    }
                } else if (i != 29) {
                    i2 = 2;
                }
                AuthenticationCallbackProvider$Listener.this.onSuccess(new BiometricPrompt$AuthenticationResult(metadataRepo, i2));
            }

            public void onAuthenticationHelp(int i, CharSequence charSequence) {
            }
        };
    }
}
