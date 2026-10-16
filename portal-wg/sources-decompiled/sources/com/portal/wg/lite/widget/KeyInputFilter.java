package com.portal.wg.lite.widget;

import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class KeyInputFilter implements InputFilter {
    public final /* synthetic */ int $r8$classId;

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence source, int i, int i2, Spanned dest, int i3, int i4) {
        switch (this.$r8$classId) {
            case 0:
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(dest, "dest");
                int length = dest.length();
                SpannableStringBuilder spannableStringBuilder = null;
                int i5 = 0;
                for (int i6 = i; i6 < i2; i6++) {
                    char charAt = source.charAt(i6);
                    int i7 = i6 - i;
                    int i8 = i3 + i7 + 1;
                    if (((i8 < 44 && (Character.isLetterOrDigit(charAt) || charAt == '+' || charAt == '/')) || (i8 == 44 && charAt == '=')) && i7 + length < 44) {
                        i5++;
                    } else {
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder(source, i, i2);
                        }
                        spannableStringBuilder.delete(i5, i5 + 1);
                    }
                }
                return spannableStringBuilder;
            default:
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(dest, "dest");
                int length2 = dest.length();
                SpannableStringBuilder spannableStringBuilder2 = null;
                int i9 = 0;
                for (int i10 = i; i10 < i2; i10++) {
                    char charAt2 = source.charAt(i10);
                    int i11 = i10 - i;
                    if (i3 + i11 < 15 && ((Character.isLetterOrDigit(charAt2) || "_=+.-".indexOf(charAt2, 0) >= 0) && i11 + length2 < 15)) {
                        i9++;
                    } else {
                        if (spannableStringBuilder2 == null) {
                            spannableStringBuilder2 = new SpannableStringBuilder(source, i, i2);
                        }
                        spannableStringBuilder2.delete(i9, i9 + 1);
                    }
                }
                return spannableStringBuilder2;
        }
    }
}
