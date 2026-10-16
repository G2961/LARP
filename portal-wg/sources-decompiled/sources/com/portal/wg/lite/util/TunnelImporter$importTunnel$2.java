package com.portal.wg.lite.util;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.portal.wg.lite.Application;
import com.portal.wg.lite.Application$onCreate$2;
import com.portal.wg.lite.Application$onCreate$4;
import com.portal.wg.lite.R;
import com.portal.wg.lite.config.Config;
import com.portal.wg.lite.fragment.TunnelListFragment$$ExternalSyntheticLambda4;
import com.portal.wg.lite.model.ObservableTunnel;
import com.portal.wg.lite.model.TunnelManager$create$2;
import com.portal.wg.lite.model.TunnelManager$onCreate$1;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class TunnelImporter$importTunnel$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ ContentResolver $contentResolver;
    public final /* synthetic */ TunnelListFragment$$ExternalSyntheticLambda4 $messageCallback;
    public final /* synthetic */ Uri $uri;
    public int I$0;
    public int I$1;
    public int I$2;
    public /* synthetic */ Object L$0;
    public Iterator L$11;
    public ArrayList L$3;
    public Collection L$9;
    public boolean Z$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TunnelImporter$importTunnel$2(ContentResolver contentResolver, Uri uri, TunnelListFragment$$ExternalSyntheticLambda4 tunnelListFragment$$ExternalSyntheticLambda4, Continuation continuation) {
        super(2, continuation);
        this.$contentResolver = contentResolver;
        this.$uri = uri;
        this.$messageCallback = tunnelListFragment$$ExternalSyntheticLambda4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TunnelImporter$importTunnel$2 tunnelImporter$importTunnel$2 = new TunnelImporter$importTunnel$2(this.$contentResolver, this.$uri, this.$messageCallback, continuation);
        tunnelImporter$importTunnel$2.L$0 = obj;
        return tunnelImporter$importTunnel$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TunnelImporter$importTunnel$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:24|(1:25)|26|27|28|29|(2:31|32)(7:33|18|19|20|(0)|22|(6:41|42|43|(2:45|46)|8|9)(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:14|(3:15|16|17)|18|19|20|(1:47)|22|(7:24|25|26|27|28|29|(2:31|32)(7:33|18|19|20|(0)|22|(6:41|42|43|(2:45|46)|8|9)(0)))(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x02d0, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x02d1, code lost:
    
        r9 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x02ce, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x02a7 A[Catch: all -> 0x0288, TRY_LEAVE, TryCatch #3 {all -> 0x0288, blocks: (B:22:0x02a1, B:24:0x02a7, B:37:0x02d6, B:41:0x02e1, B:47:0x02dd, B:88:0x025f, B:90:0x0265, B:92:0x026d, B:95:0x0274, B:96:0x0287, B:97:0x028a, B:98:0x0290, B:99:0x0291, B:87:0x0258), top: B:2:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x02e1 A[Catch: all -> 0x0288, TRY_LEAVE, TryCatch #3 {all -> 0x0288, blocks: (B:22:0x02a1, B:24:0x02a7, B:37:0x02d6, B:41:0x02e1, B:47:0x02dd, B:88:0x025f, B:90:0x0265, B:92:0x026d, B:95:0x0274, B:96:0x0287, B:97:0x028a, B:98:0x0290, B:99:0x0291, B:87:0x0258), top: B:2:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02dd A[Catch: all -> 0x0288, TryCatch #3 {all -> 0x0288, blocks: (B:22:0x02a1, B:24:0x02a7, B:37:0x02d6, B:41:0x02e1, B:47:0x02dd, B:88:0x025f, B:90:0x0265, B:92:0x026d, B:95:0x0274, B:96:0x0287, B:97:0x028a, B:98:0x0290, B:99:0x0291, B:87:0x0258), top: B:2:0x0016 }] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [kotlin.coroutines.Continuation, java.util.Iterator, java.util.Collection, java.lang.Object, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11, types: [kotlin.coroutines.Continuation, java.util.Iterator, java.util.Collection, java.lang.Object, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x02c9 -> B:18:0x02ca). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x02d6 -> B:20:0x02cc). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        char c;
        ?? r15;
        ?? r2;
        HandlerContext handlerContext;
        Application$onCreate$2 application$onCreate$2;
        String str;
        Object obj3;
        ArrayList arrayList;
        Throwable th;
        String str2;
        int i;
        Object obj4;
        Config config;
        Collection arrayList2;
        Iterator it;
        int i2;
        int i3;
        int i4;
        boolean z;
        ?? r152;
        boolean th2;
        ObservableTunnel observableTunnel;
        Object await;
        boolean z2;
        ContentResolver contentResolver = this.$contentResolver;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        int i5 = this.label;
        Object obj5 = this.$messageCallback;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            try {
                try {
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                r2 = contentResolver;
                DefaultScheduler defaultScheduler = Dispatchers.Default;
                handlerContext = MainDispatcherLoader.dispatcher.immediate;
                application$onCreate$2 = new Application$onCreate$2(th, obj5, r15, 10);
                this.L$0 = r15;
                this.L$3 = r15;
                this.L$9 = r15;
                this.L$11 = r15;
                this.label = r2;
                if (AwaitKt.withContext(handlerContext, application$onCreate$2, this) == obj2) {
                    return obj2;
                }
                return Unit.INSTANCE;
            }
        } catch (Throwable th5) {
            th = th5;
            obj2 = coroutineSingletons;
            c = 3;
        }
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 == 3) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            i2 = this.I$2;
            i3 = this.I$1;
            i4 = this.I$0;
            z = this.Z$0;
            it = this.L$11;
            arrayList2 = this.L$9;
            ArrayList arrayList3 = this.L$3;
            try {
                ResultKt.throwOnFailure(obj);
                await = obj;
                obj3 = obj5;
                r152 = 0;
                obj5 = coroutineSingletons;
            } catch (Throwable th6) {
                th2 = th6;
                obj3 = obj5;
                r152 = 0;
                obj5 = coroutineSingletons;
                arrayList3.add(th2);
                observableTunnel = r152;
                z2 = r152;
                arrayList = arrayList3;
                r152 = z2;
                if (observableTunnel != null) {
                }
                if (!it.hasNext()) {
                }
            }
            observableTunnel = (ObservableTunnel) await;
            z2 = r152;
            arrayList = arrayList3;
            r152 = z2;
            if (observableTunnel != null) {
                arrayList2.add(observableTunnel);
                r152 = z2;
            }
            if (!it.hasNext()) {
                Deferred deferred = (Deferred) it.next();
                try {
                } catch (Throwable th7) {
                    th2 = th7;
                }
                this.L$0 = r152;
                this.L$3 = arrayList;
                this.L$9 = arrayList2;
                this.L$11 = it;
                this.Z$0 = z;
                this.I$0 = i4;
                this.I$1 = i3;
                this.I$2 = i2;
                this.label = 1;
                await = deferred.await(this);
                if (await == obj5) {
                    return obj5;
                }
                arrayList3 = arrayList;
                r152 = r152;
                observableTunnel = (ObservableTunnel) await;
                z2 = r152;
                arrayList = arrayList3;
                r152 = z2;
                if (observableTunnel != null) {
                }
                if (!it.hasNext()) {
                    List list = (List) arrayList2;
                    DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                    HandlerContext handlerContext2 = MainDispatcherLoader.dispatcher.immediate;
                    Object obj6 = obj5;
                    TunnelManager$create$2.AnonymousClass1 anonymousClass1 = new TunnelManager$create$2.AnonymousClass1(list, arrayList, obj3, r152, 7);
                    this.L$0 = r152;
                    this.L$3 = r152;
                    this.L$9 = r152;
                    this.L$11 = r152;
                    this.Z$0 = z;
                    this.label = 2;
                    if (AwaitKt.withContext(handlerContext2, anonymousClass1, this) == obj6) {
                        return obj6;
                    }
                    return Unit.INSTANCE;
                }
            }
        } else {
            ResultKt.throwOnFailure(obj);
            String str3 = Application.USER_AGENT;
            Context applicationContext = ResultKt.get().getApplicationContext();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            String[] strArr = {"_display_name"};
            ?? obj7 = new Object();
            try {
                obj7.element = "";
                try {
                    obj3 = obj5;
                    obj5 = coroutineSingletons;
                    arrayList = arrayList5;
                } catch (Throwable th8) {
                    th = th8;
                    obj2 = coroutineSingletons;
                }
            } catch (Throwable th9) {
                th = th9;
                obj2 = coroutineSingletons;
            }
            try {
                Cursor query = contentResolver.query(this.$uri, strArr, null, null, null);
                String str4 = "getString(...)";
                if (query != null) {
                    try {
                        if (query.moveToFirst() && !query.isNull(0)) {
                            String string = query.getString(0);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            obj7.element = string;
                        }
                        query.close();
                    } finally {
                    }
                }
                int length = ((CharSequence) obj7.element).length();
                Uri uri = this.$uri;
                if (length == 0) {
                    String decode = Uri.decode(uri.getLastPathSegment());
                    Intrinsics.checkNotNullExpressionValue(decode, "decode(...)");
                    obj7.element = decode;
                }
                int lastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) obj7.element, '/');
                String str5 = "substring(...)";
                if (lastIndexOf$default >= 0) {
                    if (lastIndexOf$default < ((String) obj7.element).length() - 1) {
                        String substring = ((String) obj7.element).substring(lastIndexOf$default + 1);
                        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                        obj7.element = substring;
                    } else {
                        String string2 = applicationContext.getString(R.string.illegal_filename_error, obj7.element);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        throw new IllegalArgumentException(string2.toString());
                    }
                }
                String str6 = (String) obj7.element;
                Locale locale = Locale.ROOT;
                String lowerCase = str6.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                boolean endsWith = lowerCase.endsWith(".zip");
                String lowerCase2 = ((String) obj7.element).toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (lowerCase2.endsWith(".conf")) {
                    String substring2 = ((String) obj7.element).substring(0, ((String) r0).length() - 5);
                    Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                    obj7.element = substring2;
                } else if (!endsWith) {
                    String string3 = applicationContext.getString(R.string.bad_extension_error);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    throw new IllegalArgumentException(string3.toString());
                }
                try {
                    if (endsWith) {
                        try {
                            ZipInputStream zipInputStream = new ZipInputStream(contentResolver.openInputStream(uri));
                            try {
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(zipInputStream, StandardCharsets.UTF_8));
                                while (true) {
                                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                                    if (nextEntry == null) {
                                        break;
                                    }
                                    String name = nextEntry.getName();
                                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                    obj7.element = name;
                                    int lastIndexOf$default2 = StringsKt__StringsKt.lastIndexOf$default(name, '/');
                                    if (lastIndexOf$default2 >= 0) {
                                        try {
                                            if (lastIndexOf$default2 < ((String) obj7.element).length() - 1) {
                                                Object obj8 = obj7.element;
                                                String substring3 = ((String) obj8).substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) obj8, '/') + 1);
                                                Intrinsics.checkNotNullExpressionValue(substring3, str5);
                                                obj7.element = substring3;
                                            }
                                        } catch (Throwable th10) {
                                            th = th10;
                                            str5 = null;
                                            try {
                                                throw th;
                                            } catch (Throwable th11) {
                                                ResultKt.closeFinally(zipInputStream, th);
                                                throw th11;
                                            }
                                        }
                                    }
                                    String lowerCase3 = ((String) obj7.element).toLowerCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                                    if (lowerCase3.endsWith(".conf")) {
                                        String substring4 = ((String) obj7.element).substring(0, ((String) r0).length() - 5);
                                        Intrinsics.checkNotNullExpressionValue(substring4, str5);
                                        obj7.element = substring4;
                                        try {
                                            config = Config.parse(bufferedReader);
                                        } catch (Throwable th12) {
                                            arrayList.add(th12);
                                            config = null;
                                        }
                                        if (config != null) {
                                            String str7 = (String) obj7.element;
                                            BufferedReader bufferedReader2 = bufferedReader;
                                            String str8 = str4;
                                            String str9 = str5;
                                            str5 = null;
                                            try {
                                                arrayList4.add(AwaitKt.async$default(coroutineScope, new JobImpl(), new Application$onCreate$4((Object) str7, (Object) config, (Continuation) (false ? 1 : 0), 17)));
                                                bufferedReader = bufferedReader2;
                                                str4 = str8;
                                                str5 = str9;
                                            } catch (Throwable th13) {
                                                th = th13;
                                                th = th;
                                                throw th;
                                            }
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                                zipInputStream.close();
                                str2 = str4;
                                i = 0;
                                obj4 = null;
                            } catch (Throwable th14) {
                                th = th14;
                                str5 = null;
                            }
                        } catch (Throwable th15) {
                            th = th15;
                            str5 = null;
                            str = str5;
                            obj2 = obj5;
                            obj5 = obj3;
                            r2 = 3;
                            r15 = str;
                            DefaultScheduler defaultScheduler3 = Dispatchers.Default;
                            handlerContext = MainDispatcherLoader.dispatcher.immediate;
                            application$onCreate$2 = new Application$onCreate$2(th, obj5, r15, 10);
                            this.L$0 = r15;
                            this.L$3 = r15;
                            this.L$9 = r15;
                            this.L$11 = r15;
                            this.label = r2;
                            if (AwaitKt.withContext(handlerContext, application$onCreate$2, this) == obj2) {
                            }
                            return Unit.INSTANCE;
                        }
                    } else {
                        str2 = "getString(...)";
                        i = 0;
                        try {
                            obj4 = null;
                            arrayList4.add(AwaitKt.async$default(coroutineScope, new JobImpl(), new TunnelManager$onCreate$1(obj7, contentResolver, uri, null, 13)));
                        } catch (Throwable th16) {
                            th = th16;
                            str = null;
                            obj2 = obj5;
                            obj5 = obj3;
                            r2 = 3;
                            r15 = str;
                            DefaultScheduler defaultScheduler32 = Dispatchers.Default;
                            handlerContext = MainDispatcherLoader.dispatcher.immediate;
                            application$onCreate$2 = new Application$onCreate$2(th, obj5, r15, 10);
                            this.L$0 = r15;
                            this.L$3 = r15;
                            this.L$9 = r15;
                            this.L$11 = r15;
                            this.label = r2;
                            if (AwaitKt.withContext(handlerContext, application$onCreate$2, this) == obj2) {
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    if (arrayList4.isEmpty()) {
                        if (arrayList.size() != 1) {
                            if (arrayList.isEmpty()) {
                                String string4 = applicationContext.getString(R.string.no_configs_error);
                                Intrinsics.checkNotNullExpressionValue(string4, str2);
                                throw new IllegalArgumentException(string4.toString());
                            }
                        } else {
                            throw ((Throwable) arrayList.get(i));
                        }
                    }
                    arrayList2 = new ArrayList();
                    it = arrayList4.iterator();
                    i2 = i;
                    i3 = i2;
                    i4 = i3;
                    z = endsWith;
                    r152 = obj4;
                    if (!it.hasNext()) {
                    }
                } catch (Throwable th17) {
                    th = th17;
                    str = str5;
                    obj2 = obj5;
                    obj5 = obj3;
                    r2 = 3;
                    r15 = str;
                    DefaultScheduler defaultScheduler322 = Dispatchers.Default;
                    handlerContext = MainDispatcherLoader.dispatcher.immediate;
                    application$onCreate$2 = new Application$onCreate$2(th, obj5, r15, 10);
                    this.L$0 = r15;
                    this.L$3 = r15;
                    this.L$9 = r15;
                    this.L$11 = r15;
                    this.label = r2;
                    if (AwaitKt.withContext(handlerContext, application$onCreate$2, this) == obj2) {
                    }
                    return Unit.INSTANCE;
                }
            } catch (Throwable th18) {
                th = th18;
                obj2 = obj5;
                obj5 = obj3;
                c = 3;
                r15 = 0;
                r2 = c;
                DefaultScheduler defaultScheduler3222 = Dispatchers.Default;
                handlerContext = MainDispatcherLoader.dispatcher.immediate;
                application$onCreate$2 = new Application$onCreate$2(th, obj5, r15, 10);
                this.L$0 = r15;
                this.L$3 = r15;
                this.L$9 = r15;
                this.L$11 = r15;
                this.label = r2;
                if (AwaitKt.withContext(handlerContext, application$onCreate$2, this) == obj2) {
                }
                return Unit.INSTANCE;
            }
        }
    }
}
