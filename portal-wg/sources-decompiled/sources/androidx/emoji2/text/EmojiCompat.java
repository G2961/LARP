package androidx.emoji2.text;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.view.View;
import androidx.collection.ArraySet;
import androidx.collection.internal.Lock;
import androidx.core.os.BundleKt;
import androidx.core.provider.CallbackWithHandler$2;
import androidx.emoji2.text.MetadataRepo;
import androidx.fragment.app.FragmentKt;
import androidx.recyclerview.widget.OrientationHelper$1;
import androidx.recyclerview.widget.RecyclerView;
import com.portal.wg.lite.crypto.KeyPair;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class EmojiCompat {
    public static final Object INSTANCE_LOCK = new Object();
    public static volatile EmojiCompat sInstance;
    public final DefaultGlyphChecker mGlyphChecker;
    public final CompatInternal19 mHelper;
    public final ArraySet mInitCallbacks;
    public final ReentrantReadWriteLock mInitLock;
    public volatile int mLoadState;
    public final Handler mMainHandler;
    public final int mMetadataLoadStrategy;
    public final MetadataRepoLoader mMetadataLoader;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class CompatInternal19 {
        public final EmojiCompat mEmojiCompat;
        public volatile MetadataRepo mMetadataRepo;
        public volatile KeyPair mProcessor;

        /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
        /* renamed from: androidx.emoji2.text.EmojiCompat$CompatInternal19$1, reason: invalid class name */
        /* loaded from: classes.dex */
        public final class AnonymousClass1 extends FragmentKt {
            public AnonymousClass1() {
            }

            @Override // androidx.fragment.app.FragmentKt
            public final void onFailed(Throwable th) {
                CompatInternal19.this.mEmojiCompat.onMetadataLoadFailed(th);
            }

            @Override // androidx.fragment.app.FragmentKt
            public final void onLoaded(MetadataRepo metadataRepo) {
                CompatInternal19 compatInternal19 = CompatInternal19.this;
                compatInternal19.mMetadataRepo = metadataRepo;
                compatInternal19.mProcessor = new KeyPair(compatInternal19.mMetadataRepo, new Lock(15), compatInternal19.mEmojiCompat.mGlyphChecker);
                EmojiCompat emojiCompat = compatInternal19.mEmojiCompat;
                emojiCompat.getClass();
                ArrayList arrayList = new ArrayList();
                emojiCompat.mInitLock.writeLock().lock();
                try {
                    emojiCompat.mLoadState = 1;
                    arrayList.addAll(emojiCompat.mInitCallbacks);
                    emojiCompat.mInitCallbacks.clear();
                    emojiCompat.mInitLock.writeLock().unlock();
                    emojiCompat.mMainHandler.post(new CallbackWithHandler$2(arrayList, emojiCompat.mLoadState, (Throwable) null));
                } catch (Throwable th) {
                    emojiCompat.mInitLock.writeLock().unlock();
                    throw th;
                }
            }
        }

        public CompatInternal19(EmojiCompat emojiCompat) {
            this.mEmojiCompat = emojiCompat;
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public interface GlyphChecker {
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public interface MetadataRepoLoader {
        void load(FragmentKt fragmentKt);
    }

    public EmojiCompat(FontRequestEmojiCompatConfig fontRequestEmojiCompatConfig) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.mInitLock = reentrantReadWriteLock;
        this.mLoadState = 3;
        MetadataRepoLoader metadataRepoLoader = (MetadataRepoLoader) fontRequestEmojiCompatConfig.mMetadataLoader;
        this.mMetadataLoader = metadataRepoLoader;
        int i = fontRequestEmojiCompatConfig.mMetadataLoadStrategy;
        this.mMetadataLoadStrategy = i;
        this.mGlyphChecker = (DefaultGlyphChecker) fontRequestEmojiCompatConfig.mGlyphChecker;
        this.mMainHandler = new Handler(Looper.getMainLooper());
        this.mInitCallbacks = new ArraySet(0);
        CompatInternal19 compatInternal19 = new CompatInternal19(this);
        this.mHelper = compatInternal19;
        reentrantReadWriteLock.writeLock().lock();
        if (i == 0) {
            try {
                this.mLoadState = 0;
            } catch (Throwable th) {
                this.mInitLock.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (getLoadState() == 0) {
            try {
                metadataRepoLoader.load(new CompatInternal19.AnonymousClass1());
            } catch (Throwable th2) {
                onMetadataLoadFailed(th2);
            }
        }
    }

    public static EmojiCompat get() {
        EmojiCompat emojiCompat;
        boolean z;
        synchronized (INSTANCE_LOCK) {
            try {
                emojiCompat = sInstance;
                if (emojiCompat != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } finally {
            }
        }
        return emojiCompat;
    }

    public final int getLoadState() {
        this.mInitLock.readLock().lock();
        try {
            return this.mLoadState;
        } finally {
            this.mInitLock.readLock().unlock();
        }
    }

    public final void load() {
        boolean z;
        if (this.mMetadataLoadStrategy == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (getLoadState() == 1) {
                return;
            }
            this.mInitLock.writeLock().lock();
            try {
                if (this.mLoadState == 0) {
                    return;
                }
                this.mLoadState = 0;
                this.mInitLock.writeLock().unlock();
                CompatInternal19 compatInternal19 = this.mHelper;
                EmojiCompat emojiCompat = compatInternal19.mEmojiCompat;
                try {
                    emojiCompat.mMetadataLoader.load(new CompatInternal19.AnonymousClass1());
                    return;
                } catch (Throwable th) {
                    emojiCompat.onMetadataLoadFailed(th);
                    return;
                }
            } finally {
                this.mInitLock.writeLock().unlock();
            }
        }
        throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
    }

    public final void onMetadataLoadFailed(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.mInitLock.writeLock().lock();
        try {
            this.mLoadState = 2;
            arrayList.addAll(this.mInitCallbacks);
            this.mInitCallbacks.clear();
            this.mInitLock.writeLock().unlock();
            this.mMainHandler.post(new CallbackWithHandler$2(arrayList, this.mLoadState, th));
        } catch (Throwable th2) {
            this.mInitLock.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x0169, code lost:
    
        if (r4 != false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x016b, code lost:
    
        ((androidx.emoji2.text.SpannableBuilder) r12).endBatchEdit();
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0171, code lost:
    
        return r12;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x015f A[Catch: all -> 0x0076, TRY_LEAVE, TryCatch #0 {all -> 0x0076, blocks: (B:116:0x005a, B:119:0x005f, B:121:0x0063, B:123:0x0070, B:29:0x0083, B:31:0x008d, B:33:0x0090, B:35:0x0094, B:37:0x00a4, B:39:0x00a7, B:43:0x00b4, B:46:0x00bc, B:51:0x00db, B:75:0x00e7, B:79:0x00f3, B:80:0x00fd, B:63:0x010c, B:66:0x0113, B:54:0x0118, B:56:0x0123, B:85:0x012a, B:87:0x012e, B:89:0x0134, B:91:0x0138, B:94:0x0140, B:97:0x014c, B:98:0x0151, B:100:0x015f, B:27:0x0079), top: B:115:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0094 A[Catch: all -> 0x0076, TryCatch #0 {all -> 0x0076, blocks: (B:116:0x005a, B:119:0x005f, B:121:0x0063, B:123:0x0070, B:29:0x0083, B:31:0x008d, B:33:0x0090, B:35:0x0094, B:37:0x00a4, B:39:0x00a7, B:43:0x00b4, B:46:0x00bc, B:51:0x00db, B:75:0x00e7, B:79:0x00f3, B:80:0x00fd, B:63:0x010c, B:66:0x0113, B:54:0x0118, B:56:0x0123, B:85:0x012a, B:87:0x012e, B:89:0x0134, B:91:0x0138, B:94:0x0140, B:97:0x014c, B:98:0x0151, B:100:0x015f, B:27:0x0079), top: B:115:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0118 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x014c A[Catch: all -> 0x0076, TryCatch #0 {all -> 0x0076, blocks: (B:116:0x005a, B:119:0x005f, B:121:0x0063, B:123:0x0070, B:29:0x0083, B:31:0x008d, B:33:0x0090, B:35:0x0094, B:37:0x00a4, B:39:0x00a7, B:43:0x00b4, B:46:0x00bc, B:51:0x00db, B:75:0x00e7, B:79:0x00f3, B:80:0x00fd, B:63:0x010c, B:66:0x0113, B:54:0x0118, B:56:0x0123, B:85:0x012a, B:87:0x012e, B:89:0x0134, B:91:0x0138, B:94:0x0140, B:97:0x014c, B:98:0x0151, B:100:0x015f, B:27:0x0079), top: B:115:0x005a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence process(CharSequence charSequence, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        EmojiProcessor$ProcessorSm emojiProcessor$ProcessorSm;
        int codePointAt;
        UnprecomputeTextOnModificationSpannable unprecomputeTextOnModificationSpannable;
        int i3;
        int check;
        TypefaceEmojiSpan[] typefaceEmojiSpanArr;
        if (getLoadState() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (i >= 0) {
                if (i2 >= 0) {
                    if (i <= i2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    BundleKt.checkArgument("start should be <= than end", z2);
                    UnprecomputeTextOnModificationSpannable unprecomputeTextOnModificationSpannable2 = null;
                    if (charSequence == null) {
                        return null;
                    }
                    if (i <= charSequence.length()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    BundleKt.checkArgument("start should be < than charSequence length", z3);
                    if (i2 <= charSequence.length()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    BundleKt.checkArgument("end should be < than charSequence length", z4);
                    if (charSequence.length() != 0 && i != i2) {
                        KeyPair keyPair = this.mHelper.mProcessor;
                        keyPair.getClass();
                        boolean z5 = charSequence instanceof SpannableBuilder;
                        if (z5) {
                            ((SpannableBuilder) charSequence).blockWatchers();
                        }
                        if (!z5) {
                            try {
                                if (!(charSequence instanceof Spannable)) {
                                    if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i - 1, i2 + 1, TypefaceEmojiSpan.class) <= i2) {
                                        unprecomputeTextOnModificationSpannable2 = new UnprecomputeTextOnModificationSpannable(charSequence);
                                    }
                                    if (unprecomputeTextOnModificationSpannable2 != null && (typefaceEmojiSpanArr = (TypefaceEmojiSpan[]) unprecomputeTextOnModificationSpannable2.mDelegate.getSpans(i, i2, TypefaceEmojiSpan.class)) != null && typefaceEmojiSpanArr.length > 0) {
                                        for (TypefaceEmojiSpan typefaceEmojiSpan : typefaceEmojiSpanArr) {
                                            int spanStart = unprecomputeTextOnModificationSpannable2.mDelegate.getSpanStart(typefaceEmojiSpan);
                                            int spanEnd = unprecomputeTextOnModificationSpannable2.mDelegate.getSpanEnd(typefaceEmojiSpan);
                                            if (spanStart != i2) {
                                                unprecomputeTextOnModificationSpannable2.removeSpan(typefaceEmojiSpan);
                                            }
                                            i = Math.min(spanStart, i);
                                            i2 = Math.max(spanEnd, i2);
                                        }
                                    }
                                    if (i != i2 && i < charSequence.length()) {
                                        emojiProcessor$ProcessorSm = new EmojiProcessor$ProcessorSm((MetadataRepo.Node) ((MetadataRepo) keyPair.privateKey).mRootNode);
                                        codePointAt = Character.codePointAt(charSequence, i);
                                        int i4 = 0;
                                        unprecomputeTextOnModificationSpannable = unprecomputeTextOnModificationSpannable2;
                                        loop1: while (true) {
                                            i3 = i;
                                            while (i < i2 && i4 < Integer.MAX_VALUE) {
                                                check = emojiProcessor$ProcessorSm.check(codePointAt);
                                                if (check == 1) {
                                                    if (check != 2) {
                                                        if (check == 3) {
                                                            if (!keyPair.hasGlyph(charSequence, i3, i, emojiProcessor$ProcessorSm.mFlushNode.mData)) {
                                                                if (unprecomputeTextOnModificationSpannable == null) {
                                                                    unprecomputeTextOnModificationSpannable = new UnprecomputeTextOnModificationSpannable((Spannable) new SpannableString(charSequence));
                                                                }
                                                                unprecomputeTextOnModificationSpannable.setSpan(new TypefaceEmojiSpan(emojiProcessor$ProcessorSm.mFlushNode.mData), i3, i, 33);
                                                                i4++;
                                                            }
                                                        }
                                                    } else {
                                                        i += Character.charCount(codePointAt);
                                                        if (i < i2) {
                                                            codePointAt = Character.codePointAt(charSequence, i);
                                                        }
                                                    }
                                                } else {
                                                    i3 += Character.charCount(Character.codePointAt(charSequence, i3));
                                                    if (i3 < i2) {
                                                        codePointAt = Character.codePointAt(charSequence, i3);
                                                    }
                                                    i = i3;
                                                }
                                            }
                                        }
                                        if (emojiProcessor$ProcessorSm.mState == 2 && emojiProcessor$ProcessorSm.mCurrentNode.mData != null && ((emojiProcessor$ProcessorSm.mCurrentDepth > 1 || emojiProcessor$ProcessorSm.shouldUseEmojiPresentationStyleForSingleCodepoint()) && i4 < Integer.MAX_VALUE && !keyPair.hasGlyph(charSequence, i3, i, emojiProcessor$ProcessorSm.mCurrentNode.mData))) {
                                            if (unprecomputeTextOnModificationSpannable == null) {
                                                unprecomputeTextOnModificationSpannable = new UnprecomputeTextOnModificationSpannable(charSequence);
                                            }
                                            unprecomputeTextOnModificationSpannable.setSpan(new TypefaceEmojiSpan(emojiProcessor$ProcessorSm.mCurrentNode.mData), i3, i, 33);
                                        }
                                        if (unprecomputeTextOnModificationSpannable == null) {
                                            Spannable spannable = unprecomputeTextOnModificationSpannable.mDelegate;
                                            if (z5) {
                                                ((SpannableBuilder) charSequence).endBatchEdit();
                                            }
                                            return spannable;
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                if (z5) {
                                    ((SpannableBuilder) charSequence).endBatchEdit();
                                }
                                throw th;
                            }
                        }
                        unprecomputeTextOnModificationSpannable2 = new UnprecomputeTextOnModificationSpannable((Spannable) charSequence);
                        if (unprecomputeTextOnModificationSpannable2 != null) {
                            while (r7 < r6) {
                            }
                        }
                        if (i != i2) {
                            emojiProcessor$ProcessorSm = new EmojiProcessor$ProcessorSm((MetadataRepo.Node) ((MetadataRepo) keyPair.privateKey).mRootNode);
                            codePointAt = Character.codePointAt(charSequence, i);
                            int i42 = 0;
                            unprecomputeTextOnModificationSpannable = unprecomputeTextOnModificationSpannable2;
                            loop1: while (true) {
                                i3 = i;
                                while (i < i2) {
                                    check = emojiProcessor$ProcessorSm.check(codePointAt);
                                    if (check == 1) {
                                    }
                                }
                            }
                            if (emojiProcessor$ProcessorSm.mState == 2) {
                                if (unprecomputeTextOnModificationSpannable == null) {
                                }
                                unprecomputeTextOnModificationSpannable.setSpan(new TypefaceEmojiSpan(emojiProcessor$ProcessorSm.mCurrentNode.mData), i3, i, 33);
                            }
                            if (unprecomputeTextOnModificationSpannable == null) {
                            }
                        }
                    }
                    return charSequence;
                }
                throw new IllegalArgumentException("end cannot be negative");
            }
            throw new IllegalArgumentException("start cannot be negative");
        }
        throw new IllegalStateException("Not initialized yet");
    }

    public final void registerInitCallback(InitCallback initCallback) {
        BundleKt.checkNotNull(initCallback, "initCallback cannot be null");
        this.mInitLock.writeLock().lock();
        try {
            if (this.mLoadState != 1 && this.mLoadState != 2) {
                this.mInitCallbacks.add(initCallback);
                this.mInitLock.writeLock().unlock();
            }
            this.mMainHandler.post(new CallbackWithHandler$2(Arrays.asList(initCallback), this.mLoadState, (Throwable) null));
            this.mInitLock.writeLock().unlock();
        } catch (Throwable th) {
            this.mInitLock.writeLock().unlock();
            throw th;
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public abstract class Config {
        public final Object mGlyphChecker;
        public int mMetadataLoadStrategy;
        public final Object mMetadataLoader;

        public Config(RecyclerView.LayoutManager layoutManager) {
            this.mMetadataLoadStrategy = Integer.MIN_VALUE;
            this.mGlyphChecker = new Rect();
            this.mMetadataLoader = layoutManager;
        }

        public static Config createOrientationHelper(RecyclerView.LayoutManager layoutManager, int i) {
            if (i != 0) {
                if (i == 1) {
                    return new OrientationHelper$1(layoutManager, 1);
                }
                throw new IllegalArgumentException("invalid orientation");
            }
            return new OrientationHelper$1(layoutManager, 0);
        }

        public abstract int getDecoratedEnd(View view);

        public abstract int getDecoratedMeasurement(View view);

        public abstract int getDecoratedMeasurementInOther(View view);

        public abstract int getDecoratedStart(View view);

        public abstract int getEnd();

        public abstract int getEndAfterPadding();

        public abstract int getEndPadding();

        public abstract int getMode();

        public abstract int getModeInOther();

        public abstract int getStartAfterPadding();

        public abstract int getTotalSpace();

        public abstract int getTransformedEndWithDecoration(View view);

        public abstract int getTransformedStartWithDecoration(View view);

        public abstract void offsetChildren(int i);

        public Config(MetadataRepoLoader metadataRepoLoader) {
            this.mMetadataLoadStrategy = 0;
            this.mGlyphChecker = new DefaultGlyphChecker();
            this.mMetadataLoader = metadataRepoLoader;
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public abstract class InitCallback {
        public abstract void onInitialized();

        public void onFailed() {
        }
    }
}
