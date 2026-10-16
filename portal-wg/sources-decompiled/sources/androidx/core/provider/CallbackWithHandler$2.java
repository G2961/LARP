package androidx.core.provider;

import android.util.Log;
import androidx.core.content.res.CamUtils;
import androidx.core.os.BundleKt;
import androidx.emoji2.text.EmojiCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.MaterialCalendar;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class CallbackWithHandler$2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final Object val$callback;
    public final int val$reason;

    public /* synthetic */ CallbackWithHandler$2(int i, int i2, Object obj) {
        this.$r8$classId = i2;
        this.val$callback = obj;
        this.val$reason = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                CamUtils camUtils = (CamUtils) ((Fragment.AnonymousClass7) this.val$callback).this$0;
                if (camUtils != null) {
                    camUtils.onFontRetrievalFailed(this.val$reason);
                    return;
                }
                return;
            case 1:
                ArrayList arrayList = (ArrayList) this.val$callback;
                int size = arrayList.size();
                int i = 0;
                if (this.val$reason != 1) {
                    while (i < size) {
                        ((EmojiCompat.InitCallback) arrayList.get(i)).onFailed();
                        i++;
                    }
                    return;
                } else {
                    while (i < size) {
                        ((EmojiCompat.InitCallback) arrayList.get(i)).onInitialized();
                        i++;
                    }
                    return;
                }
            default:
                RecyclerView recyclerView = ((MaterialCalendar) this.val$callback).recyclerView;
                if (!recyclerView.mLayoutSuppressed) {
                    RecyclerView.LayoutManager layoutManager = recyclerView.mLayout;
                    if (layoutManager == null) {
                        Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                        return;
                    } else {
                        layoutManager.smoothScrollToPosition(recyclerView, this.val$reason);
                        return;
                    }
                }
                return;
        }
    }

    public CallbackWithHandler$2(List list, int i, Throwable th) {
        this.$r8$classId = 1;
        BundleKt.checkNotNull(list, "initCallbacks cannot be null");
        this.val$callback = new ArrayList(list);
        this.val$reason = i;
    }
}
