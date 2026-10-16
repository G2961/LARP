package com.portal.wg.lite.preference;

import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences$Key;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class PreferencesPreferenceDataStore$getInt$1$invokeSuspend$$inlined$map$1$2 implements FlowCollector {
    public final /* synthetic */ int $defValue$inlined;
    public final /* synthetic */ Preferences$Key $pk$inlined;
    public final /* synthetic */ FlowCollector $this_unsafeFlow;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: com.portal.wg.lite.preference.PreferencesPreferenceDataStore$getInt$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PreferencesPreferenceDataStore$getInt$1$invokeSuspend$$inlined$map$1$2.this.emit(null, this);
        }
    }

    public PreferencesPreferenceDataStore$getInt$1$invokeSuspend$$inlined$map$1$2(FlowCollector flowCollector, Preferences$Key preferences$Key, int i) {
        this.$this_unsafeFlow = flowCollector;
        this.$pk$inlined = preferences$Key;
        this.$defValue$inlined = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, ContinuationImpl continuationImpl) {
        AnonymousClass1 anonymousClass1;
        int i;
        int i2;
        if (continuationImpl instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuationImpl;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
                Object obj2 = anonymousClass1.result;
                i = anonymousClass1.label;
                if (i == 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj2);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj2);
                    Integer num = (Integer) ((MutablePreferences) obj).get(this.$pk$inlined);
                    if (num != null) {
                        i2 = num.intValue();
                    } else {
                        i2 = this.$defValue$inlined;
                    }
                    Integer num2 = new Integer(i2);
                    anonymousClass1.label = 1;
                    Object emit = this.$this_unsafeFlow.emit(num2, anonymousClass1);
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (emit == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return Unit.INSTANCE;
            }
        }
        anonymousClass1 = new AnonymousClass1(continuationImpl);
        Object obj22 = anonymousClass1.result;
        i = anonymousClass1.label;
        if (i == 0) {
        }
        return Unit.INSTANCE;
    }
}
