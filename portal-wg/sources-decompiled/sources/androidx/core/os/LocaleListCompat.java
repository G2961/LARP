package androidx.core.os;

import android.os.LocaleList;
import androidx.core.text.ICUCompat$Api24Impl;
import java.util.Locale;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class LocaleListCompat {
    public static final LocaleListCompat sEmptyLocaleList = new LocaleListCompat(new LocaleListPlatformWrapper(Api24Impl.createLocaleList(new Locale[0])));
    public final LocaleListPlatformWrapper mImpl;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public abstract class Api21Impl {
        public static final Locale[] PSEUDO_LOCALE = {new Locale("en", "XA"), new Locale("ar", "XB")};

        public static Locale forLanguageTag(String str) {
            return Locale.forLanguageTag(str);
        }

        public static boolean matchesLanguageAndScript(Locale locale, Locale locale2) {
            if (!locale.equals(locale2)) {
                if (locale.getLanguage().equals(locale2.getLanguage())) {
                    Locale[] localeArr = PSEUDO_LOCALE;
                    int length = localeArr.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            if (localeArr[i].equals(locale)) {
                                break;
                            }
                            i++;
                        } else {
                            int length2 = localeArr.length;
                            int i2 = 0;
                            while (true) {
                                if (i2 < length2) {
                                    if (localeArr[i2].equals(locale2)) {
                                        break;
                                    }
                                    i2++;
                                } else {
                                    String script = ICUCompat$Api24Impl.getScript(ICUCompat$Api24Impl.addLikelySubtags(ICUCompat$Api24Impl.forLocale(locale)));
                                    if (script.isEmpty()) {
                                        String country = locale.getCountry();
                                        if (country.isEmpty() || country.equals(locale2.getCountry())) {
                                            return true;
                                        }
                                    } else {
                                        return script.equals(ICUCompat$Api24Impl.getScript(ICUCompat$Api24Impl.addLikelySubtags(ICUCompat$Api24Impl.forLocale(locale2))));
                                    }
                                }
                            }
                        }
                    }
                }
                return false;
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public abstract class Api24Impl {
        public static LocaleList createLocaleList(Locale... localeArr) {
            return new LocaleList(localeArr);
        }

        public static LocaleList getAdjustedDefault() {
            return LocaleList.getAdjustedDefault();
        }

        public static LocaleList getDefault() {
            return LocaleList.getDefault();
        }
    }

    public LocaleListCompat(LocaleListPlatformWrapper localeListPlatformWrapper) {
        this.mImpl = localeListPlatformWrapper;
    }

    public static LocaleListCompat forLanguageTags(String str) {
        if (str != null && !str.isEmpty()) {
            String[] split = str.split(",", -1);
            int length = split.length;
            Locale[] localeArr = new Locale[length];
            for (int i = 0; i < length; i++) {
                localeArr[i] = Api21Impl.forLanguageTag(split[i]);
            }
            return new LocaleListCompat(new LocaleListPlatformWrapper(Api24Impl.createLocaleList(localeArr)));
        }
        return sEmptyLocaleList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof LocaleListCompat) {
            if (this.mImpl.equals(((LocaleListCompat) obj).mImpl)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.mImpl.mLocaleList.hashCode();
    }

    public final String toString() {
        return this.mImpl.mLocaleList.toString();
    }
}
