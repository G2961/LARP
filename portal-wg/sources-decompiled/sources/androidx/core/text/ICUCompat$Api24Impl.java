package androidx.core.text;

import android.icu.util.ULocale;
import java.util.Locale;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class ICUCompat$Api24Impl {
    public static ULocale addLikelySubtags(Object obj) {
        return ULocale.addLikelySubtags((ULocale) obj);
    }

    public static ULocale forLocale(Locale locale) {
        return ULocale.forLocale(locale);
    }

    public static String getScript(Object obj) {
        return ((ULocale) obj).getScript();
    }
}
