package com.portal.wg.lite.preference;

import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences$Key;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class PreferencesPreferenceDataStore$putBoolean$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Preferences$Key $pk;
    public final /* synthetic */ boolean $value;
    public /* synthetic */ Object L$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreferencesPreferenceDataStore$putBoolean$1$1(Preferences$Key preferences$Key, boolean z, Continuation continuation) {
        super(2, continuation);
        this.$pk = preferences$Key;
        this.$value = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PreferencesPreferenceDataStore$putBoolean$1$1 preferencesPreferenceDataStore$putBoolean$1$1 = new PreferencesPreferenceDataStore$putBoolean$1$1(this.$pk, this.$value, continuation);
        preferencesPreferenceDataStore$putBoolean$1$1.L$0 = obj;
        return preferencesPreferenceDataStore$putBoolean$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        PreferencesPreferenceDataStore$putBoolean$1$1 preferencesPreferenceDataStore$putBoolean$1$1 = (PreferencesPreferenceDataStore$putBoolean$1$1) create((MutablePreferences) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        preferencesPreferenceDataStore$putBoolean$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
        ResultKt.throwOnFailure(obj);
        mutablePreferences.set(this.$pk, Boolean.valueOf(this.$value));
        return Unit.INSTANCE;
    }
}
