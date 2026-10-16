package androidx.datastore.preferences.core;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class PreferencesKt$edit$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ SuspendLambda $transform;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PreferencesKt$edit$2(Function2 function2, Continuation continuation, int i) {
        super(2, continuation);
        this.$r8$classId = i;
        switch (i) {
            case 1:
                this.$transform = (SuspendLambda) function2;
                super(2, continuation);
                return;
            default:
                this.$transform = (SuspendLambda) function2;
                return;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                PreferencesKt$edit$2 preferencesKt$edit$2 = new PreferencesKt$edit$2(this.$transform, continuation, 0);
                preferencesKt$edit$2.L$0 = obj;
                return preferencesKt$edit$2;
            default:
                PreferencesKt$edit$2 preferencesKt$edit$22 = new PreferencesKt$edit$2(this.$transform, continuation, 1);
                preferencesKt$edit$22.L$0 = obj;
                return preferencesKt$edit$22;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MutablePreferences mutablePreferences = (MutablePreferences) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.$r8$classId) {
            case 0:
                return ((PreferencesKt$edit$2) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((PreferencesKt$edit$2) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r4v6, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        return mutablePreferences;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Map unmodifiableMap = Collections.unmodifiableMap(((MutablePreferences) this.L$0).preferencesMap);
                Intrinsics.checkNotNullExpressionValue(unmodifiableMap, "unmodifiableMap(preferencesMap)");
                MutablePreferences mutablePreferences2 = new MutablePreferences(new LinkedHashMap(unmodifiableMap), false);
                this.L$0 = mutablePreferences2;
                this.label = 1;
                Object invoke = this.$transform.invoke(mutablePreferences2, this);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (invoke == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return mutablePreferences2;
            default:
                int i2 = this.label;
                if (i2 != 0) {
                    if (i2 == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    MutablePreferences mutablePreferences3 = (MutablePreferences) this.L$0;
                    this.label = 1;
                    obj = this.$transform.invoke(mutablePreferences3, this);
                    CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (obj == coroutineSingletons2) {
                        return coroutineSingletons2;
                    }
                }
                MutablePreferences mutablePreferences4 = (MutablePreferences) obj;
                mutablePreferences4.frozen.set(true);
                return mutablePreferences4;
        }
    }
}
