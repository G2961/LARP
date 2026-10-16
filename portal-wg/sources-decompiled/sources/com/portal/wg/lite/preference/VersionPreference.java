package com.portal.wg.lite.preference;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.Toast;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.preference.Preference;
import androidx.transition.Transition;
import com.portal.wg.lite.Application;
import com.portal.wg.lite.R;
import com.portal.wg.lite.activity.SettingsActivity;
import com.portal.wg.lite.backend.Backend;
import com.portal.wg.lite.util.DownloadsFileSaver$DownloadsFile;
import com.portal.wg.lite.util.ErrorMessages;
import com.portal.wg.lite.util.WarpGenerator;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class VersionPreference extends Preference {
    public String versionSummary;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: com.portal.wg.lite.preference.VersionPreference$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ Context $context;
        public int I$0;
        public int I$1;
        public Backend L$0;
        public Object[] L$1;
        public VersionPreference L$2;
        public VersionPreference L$3;
        public Context L$4;
        public Object[] L$5;
        public int label;

        /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
        /* renamed from: com.portal.wg.lite.preference.VersionPreference$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        public final class C00011 extends SuspendLambda implements Function2 {
            public final /* synthetic */ Object $backend;
            public final /* synthetic */ int $r8$classId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public /* synthetic */ C00011(Object obj, Continuation continuation, int i) {
                super(2, continuation);
                this.$r8$classId = i;
                this.$backend = obj;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                switch (this.$r8$classId) {
                    case 0:
                        return new C00011((Backend) this.$backend, continuation, 0);
                    case 1:
                        return new C00011((KernelModuleEnablerPreference) this.$backend, continuation, 1);
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        return new C00011((ZipExporterPreference) this.$backend, continuation, 2);
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        return new C00011((DownloadsFileSaver$DownloadsFile) this.$backend, continuation, 3);
                    default:
                        return new C00011((Context) this.$backend, continuation, 4);
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                CoroutineScope coroutineScope = (CoroutineScope) obj;
                Continuation continuation = (Continuation) obj2;
                switch (this.$r8$classId) {
                    case 0:
                        return ((C00011) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    case 1:
                        ((C00011) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        throw null;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        C00011 c00011 = (C00011) create(coroutineScope, continuation);
                        Unit unit = Unit.INSTANCE;
                        c00011.invokeSuspend(unit);
                        return unit;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        return ((C00011) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    default:
                        return ((C00011) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String str;
                int i = this.$r8$classId;
                Object obj2 = this.$backend;
                switch (i) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        return ((Backend) obj2).getVersion();
                    case 1:
                        ResultKt.throwOnFailure(obj);
                        Intent intent = new Intent(((KernelModuleEnablerPreference) obj2).mContext, (Class<?>) SettingsActivity.class);
                        intent.addFlags(67108864);
                        intent.addFlags(268435456);
                        String str2 = Application.USER_AGENT;
                        ResultKt.get().startActivity(intent);
                        System.exit(0);
                        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        ResultKt.throwOnFailure(obj);
                        ((ZipExporterPreference) obj2).setEnabled(true);
                        return Unit.INSTANCE;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        DownloadsFileSaver$DownloadsFile downloadsFileSaver$DownloadsFile = (DownloadsFileSaver$DownloadsFile) obj2;
                        ResultKt.throwOnFailure(obj);
                        if (Build.VERSION.SDK_INT >= 29) {
                            ContentResolver contentResolver = downloadsFileSaver$DownloadsFile.context.getContentResolver();
                            Uri uri = downloadsFileSaver$DownloadsFile.uri;
                            Intrinsics.checkNotNull(uri);
                            return new Integer(contentResolver.delete(uri, null, null));
                        }
                        return Boolean.valueOf(new File(downloadsFileSaver$DownloadsFile.fileName).delete());
                    default:
                        Context context = (Context) obj2;
                        ResultKt.throwOnFailure(obj);
                        List list = WarpGenerator.MIRRORS;
                        Log.d("PortalWG/WarpGen", "Starting WARP generation, trying " + list.size() + " mirrors");
                        ArrayList<String> mutableList = CollectionsKt.toMutableList(list);
                        Collections.shuffle(mutableList);
                        int i2 = 0;
                        for (String str3 : mutableList) {
                            int i3 = i2 + 1;
                            Log.d("PortalWG/WarpGen", "Trying mirror " + i3 + "/" + mutableList.size() + ": " + str3);
                            try {
                                WarpGenerator.GenerationResult access$tryGenerateFromMirror = WarpGenerator.access$tryGenerateFromMirror(str3);
                                if (access$tryGenerateFromMirror.success && access$tryGenerateFromMirror.config != null) {
                                    Log.d("PortalWG/WarpGen", "✓ Success from " + str3);
                                    context.getSharedPreferences("warp_generator_prefs", 0).edit().putLong("last_success_time", System.currentTimeMillis()).putLong("last_failure_time", 0L).apply();
                                    Log.d("PortalWG/WarpGen", "Success timer started: 60 minutes");
                                    str = ": ";
                                    try {
                                        return new WarpGenerator.GenerationResult(true, access$tryGenerateFromMirror.config, null, str3, 4);
                                    } catch (Exception e) {
                                        e = e;
                                        Log.w("PortalWG/WarpGen", "✗ Failed from " + str3 + str + e.getMessage());
                                        i2 = i3;
                                    }
                                }
                            } catch (Exception e2) {
                                e = e2;
                                str = ": ";
                            }
                            i2 = i3;
                        }
                        Log.e("PortalWG/WarpGen", "All mirrors failed");
                        List list2 = WarpGenerator.MIRRORS;
                        context.getSharedPreferences("warp_generator_prefs", 0).edit().putLong("last_failure_time", System.currentTimeMillis()).apply();
                        Log.d("PortalWG/WarpGen", "Failure timer started: 3 minutes");
                        return new WarpGenerator.GenerationResult(false, null, "Не удалось сгенерировать конфиг. Все серверы недоступны. Попробуйте через 3 минуты.", null, 10);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, Continuation continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(8:1|(1:(1:(6:5|6|7|8|9|10)(2:15|16))(1:17))(1:26)|18|19|20|(4:23|8|9|10)|22|(1:(0))) */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x009e, code lost:
        
            r9 = r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0040, code lost:
        
            if (r13 == r7) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Backend backend;
            VersionPreference versionPreference;
            Object[] objArr;
            Object[] objArr2;
            Context context;
            int i;
            VersionPreference versionPreference2;
            String string;
            VersionPreference versionPreference3 = VersionPreference.this;
            Context context2 = versionPreference3.mContext;
            int i2 = this.label;
            Context context3 = this.$context;
            int i3 = 1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        i3 = this.I$1;
                        i = this.I$0;
                        objArr = this.L$5;
                        context = this.L$4;
                        versionPreference2 = this.L$3;
                        versionPreference = this.L$2;
                        objArr2 = this.L$1;
                        backend = this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            objArr[i3] = obj;
                            string = context.getString(i, objArr2);
                        } catch (Throwable unused) {
                            String lowerCase = Transition.AnonymousClass1.access$getBackendPrettyName(context3, backend).toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            string = context2.getString(R.string.version_summary_unknown, lowerCase);
                            versionPreference2 = versionPreference;
                            versionPreference2.versionSummary = string;
                            versionPreference3.notifyChanged();
                            return Unit.INSTANCE;
                        }
                        versionPreference2.versionSummary = string;
                        versionPreference3.notifyChanged();
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                String str = Application.USER_AGENT;
                this.label = 1;
                obj = ResultKt.getBackend(this);
            }
            backend = (Backend) obj;
            String lowerCase2 = Transition.AnonymousClass1.access$getBackendPrettyName(context3, backend).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            versionPreference3.versionSummary = context2.getString(R.string.version_summary_checking, lowerCase2);
            versionPreference3.notifyChanged();
            Object[] objArr3 = new Object[2];
            objArr3[0] = Transition.AnonymousClass1.access$getBackendPrettyName(context3, backend);
            DefaultIoScheduler defaultIoScheduler = Dispatchers.IO;
            C00011 c00011 = new C00011(backend, null, 0);
            this.L$0 = backend;
            this.L$1 = objArr3;
            this.L$2 = versionPreference3;
            this.L$3 = versionPreference3;
            this.L$4 = context2;
            this.L$5 = objArr3;
            this.I$0 = R.string.version_summary;
            this.I$1 = 1;
            this.label = 2;
            Object withContext = AwaitKt.withContext(defaultIoScheduler, c00011, this);
            if (withContext != coroutineSingletons) {
                objArr = objArr3;
                objArr2 = objArr;
                versionPreference = versionPreference3;
                context = context2;
                obj = withContext;
                i = R.string.version_summary;
                versionPreference2 = versionPreference;
                objArr[i3] = obj;
                string = context.getString(i, objArr2);
                versionPreference2.versionSummary = string;
                versionPreference3.notifyChanged();
                return Unit.INSTANCE;
            }
            return coroutineSingletons;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VersionPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        int i = (int) (48 * context.getResources().getDisplayMetrics().density);
        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(1);
        float f = i;
        paint.setTextSize(0.82f * f);
        paint.setTextAlign(Paint.Align.CENTER);
        canvas.drawText("🌀", f / 2.0f, f * 0.85f, paint);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), createBitmap);
        if (this.mIcon != bitmapDrawable) {
            this.mIcon = bitmapDrawable;
            this.mIconResId = 0;
            notifyChanged();
        }
        AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(ResultKt.getActivity(this)), null, new AnonymousClass1(context, null), 3);
    }

    @Override // androidx.preference.Preference
    public final CharSequence getSummary() {
        return this.versionSummary;
    }

    @Override // androidx.preference.Preference
    public final CharSequence getTitle() {
        String string = this.mContext.getString(R.string.version_title, "2.1.10");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // androidx.preference.Preference
    public final void onClick() {
        Context context = this.mContext;
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse("https://t.me/STR_BYPASS"));
        try {
            context.startActivity(intent);
        } catch (Throwable th) {
            Object obj = ErrorMessages.BCE_REASON_MAP;
            Toast.makeText(context, ErrorMessages.get(th), 0).show();
        }
    }
}
