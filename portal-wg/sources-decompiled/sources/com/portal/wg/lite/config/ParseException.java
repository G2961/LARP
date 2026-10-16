package com.portal.wg.lite.config;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ParseException extends Exception {
    public final Class parsingClass;
    public final CharSequence text;

    public ParseException(Class cls, String str, String str2, Exception exc) {
        super(str2, exc);
        this.parsingClass = cls;
        this.text = str;
    }
}
