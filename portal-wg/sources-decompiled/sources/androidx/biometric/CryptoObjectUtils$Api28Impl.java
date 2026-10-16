package androidx.biometric;

import android.hardware.biometrics.BiometricPrompt;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class CryptoObjectUtils$Api28Impl {
    public static BiometricPrompt.CryptoObject create(Cipher cipher) {
        return new BiometricPrompt.CryptoObject(cipher);
    }

    public static Cipher getCipher(BiometricPrompt.CryptoObject cryptoObject) {
        return cryptoObject.getCipher();
    }

    public static Mac getMac(BiometricPrompt.CryptoObject cryptoObject) {
        return cryptoObject.getMac();
    }

    public static Signature getSignature(BiometricPrompt.CryptoObject cryptoObject) {
        return cryptoObject.getSignature();
    }

    public static BiometricPrompt.CryptoObject create(Signature signature) {
        return new BiometricPrompt.CryptoObject(signature);
    }

    public static BiometricPrompt.CryptoObject create(Mac mac) {
        return new BiometricPrompt.CryptoObject(mac);
    }
}
