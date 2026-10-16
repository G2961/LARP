package com.portal.wg.lite.util;

import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class DownloadsFileSaver$DownloadsFile {
    public final AppCompatActivity context;
    public final String fileName;
    public final OutputStream outputStream;
    public final Uri uri;

    public DownloadsFileSaver$DownloadsFile(AppCompatActivity appCompatActivity, OutputStream outputStream, String fileName, Uri uri) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        this.context = appCompatActivity;
        this.outputStream = outputStream;
        this.fileName = fileName;
        this.uri = uri;
    }
}
