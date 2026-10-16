package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.collection.LruCache;
import androidx.collection.SimpleArrayMap;
import androidx.core.app.ActivityRecreator;
import androidx.core.content.res.CamUtils;
import androidx.core.content.res.FontResourcesParserCompat$FamilyResourceEntry;
import androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry;
import androidx.core.content.res.FontResourcesParserCompat$ProviderResourceEntry;
import androidx.core.os.BundleKt;
import androidx.core.provider.CallbackWithHandler$2;
import androidx.core.provider.FontRequest;
import androidx.core.provider.FontRequestWorker;
import androidx.core.provider.RequestExecutor$ReplyRunnable;
import androidx.fragment.app.Fragment;
import com.portal.wg.lite.QuickTileService$$ExternalSyntheticLambda0;
import com.portal.wg.lite.crypto.KeyPair;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class TypefaceCompat {
    public static final LruCache sTypefaceCache;
    public static final BundleKt sTypefaceCompatImpl;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            sTypefaceCompatImpl = new BundleKt();
        } else if (i >= 28) {
            sTypefaceCompatImpl = new TypefaceCompatApi26Impl();
        } else if (i >= 26) {
            sTypefaceCompatImpl = new TypefaceCompatApi26Impl();
        } else {
            Method method = TypefaceCompatApi24Impl.sAddFontWeightStyle;
            if (method == null) {
                Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
            }
            if (method != null) {
                sTypefaceCompatImpl = new BundleKt();
            } else {
                sTypefaceCompatImpl = new BundleKt();
            }
        }
        sTypefaceCache = new LruCache(16);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0029, code lost:
    
        if (r1.equals(r3) == false) goto L15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface createFromResourcesFamilyXml(Context context, FontResourcesParserCompat$FamilyResourceEntry fontResourcesParserCompat$FamilyResourceEntry, Resources resources, int i, String str, int i2, int i3, CamUtils camUtils, boolean z) {
        Typeface createFromFontFamilyFilesResourceEntry;
        Typeface typeface;
        Handler handler;
        int i4 = 2;
        int i5 = -3;
        if (fontResourcesParserCompat$FamilyResourceEntry instanceof FontResourcesParserCompat$ProviderResourceEntry) {
            FontResourcesParserCompat$ProviderResourceEntry fontResourcesParserCompat$ProviderResourceEntry = (FontResourcesParserCompat$ProviderResourceEntry) fontResourcesParserCompat$FamilyResourceEntry;
            String str2 = fontResourcesParserCompat$ProviderResourceEntry.mSystemFontFamilyName;
            createFromFontFamilyFilesResourceEntry = null;
            boolean z2 = false;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            Object[] objArr4 = 0;
            Object[] objArr5 = 0;
            if (str2 != null && !str2.isEmpty()) {
                typeface = Typeface.create(str2, 0);
                Typeface create = Typeface.create(Typeface.DEFAULT, 0);
                if (typeface != null) {
                }
            }
            typeface = null;
            if (typeface != null) {
                if (camUtils != null) {
                    new Handler(Looper.getMainLooper()).post(new QuickTileService$$ExternalSyntheticLambda0(camUtils, i4, typeface));
                }
                return typeface;
            }
            int i6 = 1;
            Object[] objArr6 = !z ? camUtils != null : fontResourcesParserCompat$ProviderResourceEntry.mStrategy != 0;
            int i7 = z ? fontResourcesParserCompat$ProviderResourceEntry.mTimeoutMs : -1;
            Handler handler2 = new Handler(Looper.getMainLooper());
            Fragment.AnonymousClass7 anonymousClass7 = new Fragment.AnonymousClass7(12, z2);
            anonymousClass7.this$0 = camUtils;
            FontRequest fontRequest = fontResourcesParserCompat$ProviderResourceEntry.mRequest;
            KeyPair keyPair = new KeyPair(anonymousClass7, handler2, 7, objArr5 == true ? 1 : 0);
            int i8 = 4;
            if (objArr6 != false) {
                LruCache lruCache = FontRequestWorker.sTypefaceCache;
                String str3 = ((String) fontRequest.mIdentifier) + "-" + i3;
                Typeface typeface2 = (Typeface) FontRequestWorker.sTypefaceCache.get(str3);
                if (typeface2 != null) {
                    handler2.post(new ActivityRecreator.AnonymousClass1(anonymousClass7, typeface2, i8, objArr4 == true ? 1 : 0));
                    createFromFontFamilyFilesResourceEntry = typeface2;
                } else if (i7 == -1) {
                    FontRequestWorker.TypefaceResult fontSync = FontRequestWorker.getFontSync(str3, context, fontRequest, i3);
                    keyPair.onTypefaceResult(fontSync);
                    createFromFontFamilyFilesResourceEntry = fontSync.mTypeface;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    FontRequestWorker.TypefaceResult typefaceResult = (FontRequestWorker.TypefaceResult) FontRequestWorker.DEFAULT_EXECUTOR_SERVICE.submit(new FontRequestWorker.AnonymousClass1(str3, context, fontRequest, i3, 0)).get(i7, TimeUnit.MILLISECONDS);
                                    keyPair.onTypefaceResult(typefaceResult);
                                    createFromFontFamilyFilesResourceEntry = typefaceResult.mTypeface;
                                } catch (TimeoutException unused) {
                                    throw new InterruptedException("timeout");
                                }
                            } catch (InterruptedException e) {
                                throw e;
                            }
                        } catch (ExecutionException e2) {
                            throw new RuntimeException(e2);
                        }
                    } catch (InterruptedException unused2) {
                        ((Handler) keyPair.publicKey).post(new CallbackWithHandler$2(i5, (int) (objArr3 == true ? 1 : 0), keyPair.privateKey));
                    }
                }
            } else {
                LruCache lruCache2 = FontRequestWorker.sTypefaceCache;
                String str4 = ((String) fontRequest.mIdentifier) + "-" + i3;
                Typeface typeface3 = (Typeface) FontRequestWorker.sTypefaceCache.get(str4);
                if (typeface3 != null) {
                    handler2.post(new ActivityRecreator.AnonymousClass1(anonymousClass7, typeface3, i8, objArr2 == true ? 1 : 0));
                    createFromFontFamilyFilesResourceEntry = typeface3;
                } else {
                    FontRequestWorker.AnonymousClass2 anonymousClass2 = new FontRequestWorker.AnonymousClass2(objArr == true ? 1 : 0, keyPair);
                    synchronized (FontRequestWorker.LOCK) {
                        try {
                            SimpleArrayMap simpleArrayMap = FontRequestWorker.PENDING_REPLIES;
                            ArrayList arrayList = (ArrayList) simpleArrayMap.get(str4);
                            if (arrayList != null) {
                                arrayList.add(anonymousClass2);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(anonymousClass2);
                                simpleArrayMap.put(str4, arrayList2);
                                FontRequestWorker.AnonymousClass1 anonymousClass1 = new FontRequestWorker.AnonymousClass1(str4, context, fontRequest, i3, 1);
                                ThreadPoolExecutor threadPoolExecutor = FontRequestWorker.DEFAULT_EXECUTOR_SERVICE;
                                FontRequestWorker.AnonymousClass2 anonymousClass22 = new FontRequestWorker.AnonymousClass2(i6, str4);
                                if (Looper.myLooper() == null) {
                                    handler = new Handler(Looper.getMainLooper());
                                } else {
                                    handler = new Handler();
                                }
                                RequestExecutor$ReplyRunnable requestExecutor$ReplyRunnable = new RequestExecutor$ReplyRunnable();
                                requestExecutor$ReplyRunnable.mCallable = anonymousClass1;
                                requestExecutor$ReplyRunnable.mConsumer = anonymousClass22;
                                requestExecutor$ReplyRunnable.mHandler = handler;
                                threadPoolExecutor.execute(requestExecutor$ReplyRunnable);
                            }
                        } finally {
                        }
                    }
                }
            }
        } else {
            createFromFontFamilyFilesResourceEntry = sTypefaceCompatImpl.createFromFontFamilyFilesResourceEntry(context, (FontResourcesParserCompat$FontFamilyFilesResourceEntry) fontResourcesParserCompat$FamilyResourceEntry, resources, i3);
            if (camUtils != null) {
                if (createFromFontFamilyFilesResourceEntry != null) {
                    new Handler(Looper.getMainLooper()).post(new QuickTileService$$ExternalSyntheticLambda0(camUtils, i4, createFromFontFamilyFilesResourceEntry));
                } else {
                    camUtils.callbackFailAsync(-3);
                }
            }
        }
        if (createFromFontFamilyFilesResourceEntry != null) {
            sTypefaceCache.put(createResourceUid(resources, i, str, i2, i3), createFromFontFamilyFilesResourceEntry);
        }
        return createFromFontFamilyFilesResourceEntry;
    }

    public static String createResourceUid(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }
}
