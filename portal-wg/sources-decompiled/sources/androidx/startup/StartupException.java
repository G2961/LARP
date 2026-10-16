package androidx.startup;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class StartupException extends RuntimeException {
    public StartupException() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
