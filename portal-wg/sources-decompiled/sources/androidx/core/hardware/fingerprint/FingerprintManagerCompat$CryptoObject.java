package androidx.core.hardware.fingerprint;

import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class FingerprintManagerCompat$CryptoObject {
    public final Cipher mCipher;
    public final Mac mMac;
    public final Signature mSignature;

    public FingerprintManagerCompat$CryptoObject(Signature signature) {
        this.mSignature = signature;
        this.mCipher = null;
        this.mMac = null;
    }

    public FingerprintManagerCompat$CryptoObject(Cipher cipher) {
        this.mCipher = cipher;
        this.mSignature = null;
        this.mMac = null;
    }

    public FingerprintManagerCompat$CryptoObject(Mac mac) {
        this.mMac = mac;
        this.mCipher = null;
        this.mSignature = null;
    }
}
