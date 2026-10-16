package com.portal.wg.lite.config;

import java.util.Iterator;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class Attribute {
    public static final Pattern LINE_PATTERN = Pattern.compile("(\\w+)\\s*=\\s*(.*?)\\s*$");
    public static final Pattern LIST_SEPARATOR = Pattern.compile("\\s*,\\s*");
    public final String key;
    public final String value;

    public Attribute(String str, String str2) {
        this.key = str;
        this.value = str2;
    }

    public static String join(Iterable iterable) {
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(it.next());
        while (it.hasNext()) {
            sb.append(", ");
            sb.append(it.next());
        }
        return sb.toString();
    }

    public static Optional parse(CharSequence charSequence) {
        Matcher matcher = LINE_PATTERN.matcher(charSequence);
        if (!matcher.matches()) {
            return Optional.empty();
        }
        return Optional.of(new Attribute(matcher.group(1), matcher.group(2)));
    }
}
