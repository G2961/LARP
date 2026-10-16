package kotlinx.coroutines.flow;

import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences$Key;
import com.portal.wg.lite.Application$onCreate$2;
import com.portal.wg.lite.preference.PreferencesPreferenceDataStore$getString$1$invokeSuspend$$inlined$map$1$2$1;
import com.portal.wg.lite.preference.PreferencesPreferenceDataStore$getStringSet$1$invokeSuspend$$inlined$map$1$2$1;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class FlowKt__LimitKt$dropWhile$1$1 implements FlowCollector {
    public final /* synthetic */ Object $matched;
    public final /* synthetic */ Object $predicate;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ FlowCollector $this_unsafeFlow;

    public FlowKt__LimitKt$dropWhile$1$1(Ref$BooleanRef ref$BooleanRef, FlowCollector flowCollector, Application$onCreate$2 application$onCreate$2) {
        this.$r8$classId = 0;
        this.$matched = ref$BooleanRef;
        this.$this_unsafeFlow = flowCollector;
        this.$predicate = application$onCreate$2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e8  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, ContinuationImpl continuationImpl) {
        FlowKt__LimitKt$dropWhile$1$1$emit$1 flowKt__LimitKt$dropWhile$1$1$emit$1;
        Object obj2;
        int i;
        FlowKt__LimitKt$dropWhile$1$1 flowKt__LimitKt$dropWhile$1$1;
        PreferencesPreferenceDataStore$getString$1$invokeSuspend$$inlined$map$1$2$1 preferencesPreferenceDataStore$getString$1$invokeSuspend$$inlined$map$1$2$1;
        int i2;
        PreferencesPreferenceDataStore$getStringSet$1$invokeSuspend$$inlined$map$1$2$1 preferencesPreferenceDataStore$getStringSet$1$invokeSuspend$$inlined$map$1$2$1;
        int i3;
        switch (this.$r8$classId) {
            case 0:
                if (continuationImpl instanceof FlowKt__LimitKt$dropWhile$1$1$emit$1) {
                    flowKt__LimitKt$dropWhile$1$1$emit$1 = (FlowKt__LimitKt$dropWhile$1$1$emit$1) continuationImpl;
                    int i4 = flowKt__LimitKt$dropWhile$1$1$emit$1.label;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        flowKt__LimitKt$dropWhile$1$1$emit$1.label = i4 - Integer.MIN_VALUE;
                        obj2 = flowKt__LimitKt$dropWhile$1$1$emit$1.result;
                        i = flowKt__LimitKt$dropWhile$1$1$emit$1.label;
                        Unit unit = Unit.INSTANCE;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (i == 0) {
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                } else {
                                    obj = flowKt__LimitKt$dropWhile$1$1$emit$1.L$1;
                                    flowKt__LimitKt$dropWhile$1$1 = flowKt__LimitKt$dropWhile$1$1$emit$1.L$0;
                                    ResultKt.throwOnFailure(obj2);
                                }
                            }
                            ResultKt.throwOnFailure(obj2);
                            return unit;
                        }
                        ResultKt.throwOnFailure(obj2);
                        if (((Ref$BooleanRef) this.$matched).element) {
                            flowKt__LimitKt$dropWhile$1$1$emit$1.label = 1;
                            if (this.$this_unsafeFlow.emit(obj, flowKt__LimitKt$dropWhile$1$1$emit$1) != coroutineSingletons) {
                                return unit;
                            }
                        } else {
                            Application$onCreate$2 application$onCreate$2 = (Application$onCreate$2) this.$predicate;
                            flowKt__LimitKt$dropWhile$1$1$emit$1.L$0 = this;
                            flowKt__LimitKt$dropWhile$1$1$emit$1.L$1 = obj;
                            flowKt__LimitKt$dropWhile$1$1$emit$1.label = 2;
                            obj2 = application$onCreate$2.invoke(obj, flowKt__LimitKt$dropWhile$1$1$emit$1);
                            if (obj2 != coroutineSingletons) {
                                flowKt__LimitKt$dropWhile$1$1 = this;
                            }
                        }
                        return coroutineSingletons;
                        if (((Boolean) obj2).booleanValue()) {
                            ((Ref$BooleanRef) flowKt__LimitKt$dropWhile$1$1.$matched).element = true;
                            FlowCollector flowCollector = flowKt__LimitKt$dropWhile$1$1.$this_unsafeFlow;
                            flowKt__LimitKt$dropWhile$1$1$emit$1.L$0 = null;
                            flowKt__LimitKt$dropWhile$1$1$emit$1.L$1 = null;
                            flowKt__LimitKt$dropWhile$1$1$emit$1.label = 3;
                            if (flowCollector.emit(obj, flowKt__LimitKt$dropWhile$1$1$emit$1) != coroutineSingletons) {
                                return unit;
                            }
                            return coroutineSingletons;
                        }
                        return unit;
                    }
                }
                flowKt__LimitKt$dropWhile$1$1$emit$1 = new FlowKt__LimitKt$dropWhile$1$1$emit$1(this, continuationImpl);
                obj2 = flowKt__LimitKt$dropWhile$1$1$emit$1.result;
                i = flowKt__LimitKt$dropWhile$1$1$emit$1.label;
                Unit unit2 = Unit.INSTANCE;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (i == 0) {
                }
                if (((Boolean) obj2).booleanValue()) {
                }
            case 1:
                if (continuationImpl instanceof PreferencesPreferenceDataStore$getString$1$invokeSuspend$$inlined$map$1$2$1) {
                    preferencesPreferenceDataStore$getString$1$invokeSuspend$$inlined$map$1$2$1 = (PreferencesPreferenceDataStore$getString$1$invokeSuspend$$inlined$map$1$2$1) continuationImpl;
                    int i5 = preferencesPreferenceDataStore$getString$1$invokeSuspend$$inlined$map$1$2$1.label;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        preferencesPreferenceDataStore$getString$1$invokeSuspend$$inlined$map$1$2$1.label = i5 - Integer.MIN_VALUE;
                        Object obj3 = preferencesPreferenceDataStore$getString$1$invokeSuspend$$inlined$map$1$2$1.result;
                        i2 = preferencesPreferenceDataStore$getString$1$invokeSuspend$$inlined$map$1$2$1.label;
                        if (i2 == 0) {
                            if (i2 == 1) {
                                ResultKt.throwOnFailure(obj3);
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            ResultKt.throwOnFailure(obj3);
                            String str = (String) ((MutablePreferences) obj).get((Preferences$Key) this.$matched);
                            if (str == null) {
                                str = (String) this.$predicate;
                            }
                            preferencesPreferenceDataStore$getString$1$invokeSuspend$$inlined$map$1$2$1.label = 1;
                            Object emit = this.$this_unsafeFlow.emit(str, preferencesPreferenceDataStore$getString$1$invokeSuspend$$inlined$map$1$2$1);
                            CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                            if (emit == coroutineSingletons3) {
                                return coroutineSingletons3;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }
                preferencesPreferenceDataStore$getString$1$invokeSuspend$$inlined$map$1$2$1 = new PreferencesPreferenceDataStore$getString$1$invokeSuspend$$inlined$map$1$2$1(this, continuationImpl);
                Object obj32 = preferencesPreferenceDataStore$getString$1$invokeSuspend$$inlined$map$1$2$1.result;
                i2 = preferencesPreferenceDataStore$getString$1$invokeSuspend$$inlined$map$1$2$1.label;
                if (i2 == 0) {
                }
                return Unit.INSTANCE;
            default:
                if (continuationImpl instanceof PreferencesPreferenceDataStore$getStringSet$1$invokeSuspend$$inlined$map$1$2$1) {
                    preferencesPreferenceDataStore$getStringSet$1$invokeSuspend$$inlined$map$1$2$1 = (PreferencesPreferenceDataStore$getStringSet$1$invokeSuspend$$inlined$map$1$2$1) continuationImpl;
                    int i6 = preferencesPreferenceDataStore$getStringSet$1$invokeSuspend$$inlined$map$1$2$1.label;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        preferencesPreferenceDataStore$getStringSet$1$invokeSuspend$$inlined$map$1$2$1.label = i6 - Integer.MIN_VALUE;
                        Object obj4 = preferencesPreferenceDataStore$getStringSet$1$invokeSuspend$$inlined$map$1$2$1.result;
                        i3 = preferencesPreferenceDataStore$getStringSet$1$invokeSuspend$$inlined$map$1$2$1.label;
                        if (i3 == 0) {
                            if (i3 == 1) {
                                ResultKt.throwOnFailure(obj4);
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            ResultKt.throwOnFailure(obj4);
                            Set set = (Set) ((MutablePreferences) obj).get((Preferences$Key) this.$matched);
                            if (set == null) {
                                set = (Set) this.$predicate;
                            }
                            preferencesPreferenceDataStore$getStringSet$1$invokeSuspend$$inlined$map$1$2$1.label = 1;
                            Object emit2 = this.$this_unsafeFlow.emit(set, preferencesPreferenceDataStore$getStringSet$1$invokeSuspend$$inlined$map$1$2$1);
                            CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                            if (emit2 == coroutineSingletons4) {
                                return coroutineSingletons4;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }
                preferencesPreferenceDataStore$getStringSet$1$invokeSuspend$$inlined$map$1$2$1 = new PreferencesPreferenceDataStore$getStringSet$1$invokeSuspend$$inlined$map$1$2$1(this, continuationImpl);
                Object obj42 = preferencesPreferenceDataStore$getStringSet$1$invokeSuspend$$inlined$map$1$2$1.result;
                i3 = preferencesPreferenceDataStore$getStringSet$1$invokeSuspend$$inlined$map$1$2$1.label;
                if (i3 == 0) {
                }
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ FlowKt__LimitKt$dropWhile$1$1(FlowCollector flowCollector, Preferences$Key preferences$Key, Object obj, int i) {
        this.$r8$classId = i;
        this.$this_unsafeFlow = flowCollector;
        this.$matched = preferences$Key;
        this.$predicate = obj;
    }
}
