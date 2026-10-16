package com.portal.wg.lite.configStore;

import android.content.Context;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.emoji2.text.ConcurrencyHelpers$$ExternalSyntheticLambda0;
import androidx.emoji2.text.EmojiCompat;
import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import androidx.fragment.app.FragmentKt;
import com.portal.wg.lite.util.NetworkState$networkCallback$2$1$$ExternalSyntheticLambda1;
import java.io.File;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class FileConfigStore implements EmojiCompat.MetadataRepoLoader {
    public final Context context;

    public /* synthetic */ FileConfigStore(Context context, byte b) {
        this.context = context;
    }

    public File fileFor(String str) {
        return new File(this.context.getFilesDir(), Fragment$$ExternalSyntheticOutline0.m(str, ".conf"));
    }

    @Override // androidx.emoji2.text.EmojiCompat.MetadataRepoLoader
    public void load(FragmentKt fragmentKt) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ConcurrencyHelpers$$ExternalSyntheticLambda0("EmojiCompatInitializer"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new NetworkState$networkCallback$2$1$$ExternalSyntheticLambda1(1, this, fragmentKt, threadPoolExecutor));
    }

    public FileConfigStore(Context context, int i) {
        switch (i) {
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                this.context = context.getApplicationContext();
                return;
            default:
                this.context = context.getApplicationContext();
                return;
        }
    }
}
