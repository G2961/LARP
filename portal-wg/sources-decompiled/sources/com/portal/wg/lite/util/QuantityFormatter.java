package com.portal.wg.lite.util;

import android.content.Context;
import android.icu.text.ListFormatter;
import android.icu.text.MeasureFormat;
import android.icu.text.RelativeDateTimeFormatter;
import android.icu.util.Measure;
import android.icu.util.MeasureUnit;
import android.os.Build;
import com.portal.wg.lite.Application;
import com.portal.wg.lite.R;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class QuantityFormatter {
    public static String formatBytes(long j) {
        String str = Application.USER_AGENT;
        Context applicationContext = ResultKt.get().getApplicationContext();
        if (j < 1024) {
            String string = applicationContext.getString(R.string.transfer_bytes, Long.valueOf(j));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (j < 1048576) {
            String string2 = applicationContext.getString(R.string.transfer_kibibytes, Double.valueOf(j / 1024.0d));
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (j < 1073741824) {
            String string3 = applicationContext.getString(R.string.transfer_mibibytes, Double.valueOf(j / 1048576.0d));
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        if (j < 1099511627776L) {
            String string4 = applicationContext.getString(R.string.transfer_gibibytes, Double.valueOf(j / 1.073741824E9d));
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            return string4;
        }
        String string5 = applicationContext.getString(R.string.transfer_tibibytes, Double.valueOf((j / 1.073741824E9d) / 1024.0d));
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        return string5;
    }

    public static String formatEpochAgo(long j) {
        String format;
        long currentTimeMillis = (System.currentTimeMillis() - j) / 1000;
        if (currentTimeMillis <= 0) {
            String format2 = RelativeDateTimeFormatter.getInstance().format(RelativeDateTimeFormatter.Direction.PLAIN, RelativeDateTimeFormatter.AbsoluteUnit.NOW);
            Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
            return format2;
        }
        MeasureFormat measureFormat = MeasureFormat.getInstance(Locale.getDefault(), MeasureFormat.FormatWidth.WIDE);
        ArrayList arrayList = new ArrayList(4);
        if (currentTimeMillis >= 86400) {
            long j2 = currentTimeMillis / 86400;
            arrayList.add(measureFormat.format(new Measure(Long.valueOf(j2), MeasureUnit.DAY)));
            currentTimeMillis -= j2 * 86400;
        }
        if (currentTimeMillis >= 3600) {
            long j3 = currentTimeMillis / 3600;
            arrayList.add(measureFormat.format(new Measure(Long.valueOf(j3), MeasureUnit.HOUR)));
            currentTimeMillis -= j3 * 3600;
        }
        if (currentTimeMillis >= 60) {
            long j4 = currentTimeMillis / 60;
            arrayList.add(measureFormat.format(new Measure(Long.valueOf(j4), MeasureUnit.MINUTE)));
            currentTimeMillis -= j4 * 60;
        }
        if (currentTimeMillis > 0) {
            arrayList.add(measureFormat.format(new Measure(Long.valueOf(currentTimeMillis), MeasureUnit.SECOND)));
        }
        if (Build.VERSION.SDK_INT < 33) {
            format = CollectionsKt.joinToString$default(arrayList, null, null, null, null, 63);
        } else {
            format = ListFormatter.getInstance(Locale.getDefault(), ListFormatter.Type.UNITS, ListFormatter.Width.SHORT).format(arrayList);
        }
        String str = Application.USER_AGENT;
        String string = ResultKt.get().getApplicationContext().getString(R.string.latest_handshake_ago, format);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
