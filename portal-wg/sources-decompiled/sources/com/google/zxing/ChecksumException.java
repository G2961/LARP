package com.google.zxing;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ChecksumException extends ReaderException {
    public static final ChecksumException INSTANCE;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Throwable, com.google.zxing.ChecksumException, java.lang.Exception] */
    static {
        ?? exc = new Exception();
        INSTANCE = exc;
        exc.setStackTrace(ReaderException.NO_TRACE);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.google.zxing.ChecksumException, java.lang.Exception] */
    public static ChecksumException getChecksumInstance() {
        if (ReaderException.isStackTrace) {
            return new Exception();
        }
        return INSTANCE;
    }
}
