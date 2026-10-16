package androidx.core.provider;

import android.animation.ValueAnimator;
import android.os.Handler;
import android.view.View;
import androidx.core.app.ActivityRecreator;
import androidx.core.provider.FontRequestWorker;
import androidx.core.view.WindowInsetsAnimationCompat;
import com.portal.wg.lite.crypto.KeyPair;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class RequestExecutor$ReplyRunnable implements Runnable {
    public final /* synthetic */ int $r8$classId = 0;
    public Object mCallable;
    public Object mConsumer;
    public Object mHandler;

    public /* synthetic */ RequestExecutor$ReplyRunnable() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        switch (this.$r8$classId) {
            case 0:
                try {
                    obj = ((FontRequestWorker.AnonymousClass1) this.mCallable).call();
                } catch (Exception unused) {
                    obj = null;
                }
                ((Handler) this.mHandler).post(new ActivityRecreator.AnonymousClass1((FontRequestWorker.AnonymousClass2) this.mConsumer, obj, 5, false));
                return;
            default:
                WindowInsetsAnimationCompat.Impl21.dispatchOnStart((View) this.mCallable, (KeyPair) this.mConsumer);
                ((ValueAnimator) this.mHandler).start();
                return;
        }
    }

    public RequestExecutor$ReplyRunnable(View view, WindowInsetsAnimationCompat windowInsetsAnimationCompat, KeyPair keyPair, ValueAnimator valueAnimator) {
        this.mCallable = view;
        this.mConsumer = keyPair;
        this.mHandler = valueAnimator;
    }
}
