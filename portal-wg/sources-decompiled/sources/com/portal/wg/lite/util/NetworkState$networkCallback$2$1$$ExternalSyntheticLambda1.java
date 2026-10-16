package com.portal.wg.lite.util;

import android.view.View;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.FontRequestEmojiCompatConfig;
import androidx.fragment.app.DefaultSpecialEffectsController;
import androidx.fragment.app.FragmentKt;
import com.portal.wg.lite.configStore.FileConfigStore;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final /* synthetic */ class NetworkState$networkCallback$2$1$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;

    public /* synthetic */ NetworkState$networkCallback$2$1$$ExternalSyntheticLambda1(int i, Object obj, Object obj2, Object obj3) {
        this.$r8$classId = i;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                NetworkState networkState = (NetworkState) this.f$0;
                networkState.onNetworkChange.invoke((NetworkType) this.f$1, (NetworkType) this.f$2);
                return;
            case 1:
                FileConfigStore fileConfigStore = (FileConfigStore) this.f$0;
                final FragmentKt fragmentKt = (FragmentKt) this.f$1;
                final ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f$2;
                try {
                    FontRequestEmojiCompatConfig create = FragmentKt.create(fileConfigStore.context);
                    if (create != null) {
                        FontRequestEmojiCompatConfig.FontRequestMetadataLoader fontRequestMetadataLoader = (FontRequestEmojiCompatConfig.FontRequestMetadataLoader) ((EmojiCompat.MetadataRepoLoader) create.mMetadataLoader);
                        synchronized (fontRequestMetadataLoader.mLock) {
                            fontRequestMetadataLoader.mExecutor = threadPoolExecutor;
                        }
                        ((EmojiCompat.MetadataRepoLoader) create.mMetadataLoader).load(new FragmentKt() { // from class: androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader$1
                            @Override // androidx.fragment.app.FragmentKt
                            public final void onFailed(Throwable th) {
                                ThreadPoolExecutor threadPoolExecutor2 = threadPoolExecutor;
                                try {
                                    FragmentKt.this.onFailed(th);
                                } finally {
                                    threadPoolExecutor2.shutdown();
                                }
                            }

                            @Override // androidx.fragment.app.FragmentKt
                            public final void onLoaded(MetadataRepo metadataRepo) {
                                ThreadPoolExecutor threadPoolExecutor2 = threadPoolExecutor;
                                try {
                                    FragmentKt.this.onLoaded(metadataRepo);
                                } finally {
                                    threadPoolExecutor2.shutdown();
                                }
                            }
                        });
                        return;
                    }
                    throw new RuntimeException("EmojiCompat font provider not available on this device.");
                } catch (Throwable th) {
                    fragmentKt.onFailed(th);
                    threadPoolExecutor.shutdown();
                    return;
                }
            default:
                DefaultSpecialEffectsController this$0 = (DefaultSpecialEffectsController) this.f$0;
                View view = (View) this.f$1;
                DefaultSpecialEffectsController.AnimationInfo animationInfo = (DefaultSpecialEffectsController.AnimationInfo) this.f$2;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(animationInfo, "$animationInfo");
                this$0.container.endViewTransition(view);
                animationInfo.completeSpecialEffect();
                return;
        }
    }
}
