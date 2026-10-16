package androidx.biometric;

import androidx.emoji2.text.MetadataRepo;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class BiometricPrompt$AuthenticationResult {
    public final int mAuthenticationType;
    public final MetadataRepo mCryptoObject;

    public BiometricPrompt$AuthenticationResult(MetadataRepo metadataRepo, int i) {
        this.mCryptoObject = metadataRepo;
        this.mAuthenticationType = i;
    }
}
