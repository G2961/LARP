package androidx.biometric;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class AuthenticationCallbackProvider$Listener {
    public abstract void onError(int i, CharSequence charSequence);

    public abstract void onSuccess(BiometricPrompt$AuthenticationResult biometricPrompt$AuthenticationResult);
}
