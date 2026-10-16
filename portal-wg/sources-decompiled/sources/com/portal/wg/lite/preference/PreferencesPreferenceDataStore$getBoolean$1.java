package com.portal.wg.lite.preference;

import androidx.activity.FullyDrawnReporter;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences$Key;
import androidx.fragment.app.FragmentKt;
import com.portal.wg.lite.util.QrCodeFromFileScanner;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class PreferencesPreferenceDataStore$getBoolean$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ boolean $defValue;
    public final /* synthetic */ Preferences$Key $pk;
    public final /* synthetic */ int $r8$classId;
    public int label;
    public final /* synthetic */ QrCodeFromFileScanner this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PreferencesPreferenceDataStore$getBoolean$1(QrCodeFromFileScanner qrCodeFromFileScanner, Preferences$Key preferences$Key, boolean z, Continuation continuation, int i) {
        super(2, continuation);
        this.$r8$classId = i;
        this.this$0 = qrCodeFromFileScanner;
        this.$pk = preferences$Key;
        this.$defValue = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                return new PreferencesPreferenceDataStore$getBoolean$1(this.this$0, this.$pk, this.$defValue, continuation, 0);
            default:
                return new PreferencesPreferenceDataStore$getBoolean$1(this.this$0, this.$pk, this.$defValue, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.$r8$classId) {
            case 0:
                return ((PreferencesPreferenceDataStore$getBoolean$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((PreferencesPreferenceDataStore$getBoolean$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                FullyDrawnReporter fullyDrawnReporter = new FullyDrawnReporter(((DataStore) this.this$0.reader).getData(), this.$pk, this.$defValue);
                this.label = 1;
                Object first = FlowKt.first(fullyDrawnReporter, this);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (first == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return first;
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
                    DataStore dataStore = (DataStore) this.this$0.reader;
                    PreferencesPreferenceDataStore$putBoolean$1$1 preferencesPreferenceDataStore$putBoolean$1$1 = new PreferencesPreferenceDataStore$putBoolean$1$1(this.$pk, this.$defValue, null);
                    this.label = 1;
                    Object edit = FragmentKt.edit(dataStore, preferencesPreferenceDataStore$putBoolean$1$1, this);
                    CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (edit == coroutineSingletons2) {
                        return coroutineSingletons2;
                    }
                }
                return Unit.INSTANCE;
        }
    }
}
