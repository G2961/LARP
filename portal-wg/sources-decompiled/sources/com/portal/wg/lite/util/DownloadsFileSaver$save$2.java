package com.portal.wg.lite.util;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.MenuHostHelper;
import com.portal.wg.lite.R;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class DownloadsFileSaver$save$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $mimeType;
    public final /* synthetic */ String $name;
    public final /* synthetic */ MenuHostHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadsFileSaver$save$2(MenuHostHelper menuHostHelper, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.this$0 = menuHostHelper;
        this.$name = str;
        this.$mimeType = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DownloadsFileSaver$save$2(this.this$0, this.$name, this.$mimeType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DownloadsFileSaver$save$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.this$0.mOnInvalidateMenuCallback;
        ContentResolver contentResolver = appCompatActivity.getContentResolver();
        Uri uri = MediaStore.Downloads.EXTERNAL_CONTENT_URI;
        String format = String.format("%s = ?", Arrays.copyOf(new Object[]{"_display_name"}, 1));
        String str = this.$name;
        contentResolver.delete(uri, format, new String[]{str});
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", this.$mimeType);
        Uri insert = contentResolver.insert(uri, contentValues);
        if (insert != null) {
            OutputStream openOutputStream = contentResolver.openOutputStream(insert);
            if (openOutputStream != null) {
                String str2 = null;
                Cursor query = contentResolver.query(insert, new String[]{"_data"}, null, null, null);
                if (query != null) {
                    try {
                        if (query.moveToFirst()) {
                            str2 = query.getString(0);
                        }
                        query.close();
                    } finally {
                    }
                }
                if (str2 == null) {
                    query = contentResolver.query(insert, new String[]{"_display_name"}, null, null, null);
                    str2 = "Download/";
                    if (query != null) {
                        try {
                            if (query.moveToFirst()) {
                                str2 = "Download/" + query.getString(0);
                            }
                            query.close();
                        } finally {
                        }
                    }
                }
                return new DownloadsFileSaver$DownloadsFile(appCompatActivity, openOutputStream, str2, insert);
            }
            throw new IOException(appCompatActivity.getString(R.string.create_downloads_file_error));
        }
        throw new IOException(appCompatActivity.getString(R.string.create_downloads_file_error));
    }
}
