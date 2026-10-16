package com.portal.wg.lite.util;

import androidx.datastore.preferences.core.MutablePreferences;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class UserKnobs$setAppTheme$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ String $theme;
    public /* synthetic */ Object L$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ UserKnobs$setAppTheme$2(String str, Continuation continuation, int i) {
        super(2, continuation);
        this.$r8$classId = i;
        this.$theme = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                UserKnobs$setAppTheme$2 userKnobs$setAppTheme$2 = new UserKnobs$setAppTheme$2(this.$theme, continuation, 0);
                userKnobs$setAppTheme$2.L$0 = obj;
                return userKnobs$setAppTheme$2;
            default:
                UserKnobs$setAppTheme$2 userKnobs$setAppTheme$22 = new UserKnobs$setAppTheme$2(this.$theme, continuation, 1);
                userKnobs$setAppTheme$22.L$0 = obj;
                return userKnobs$setAppTheme$22;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MutablePreferences mutablePreferences = (MutablePreferences) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.$r8$classId) {
            case 0:
                UserKnobs$setAppTheme$2 userKnobs$setAppTheme$2 = (UserKnobs$setAppTheme$2) create(mutablePreferences, continuation);
                Unit unit = Unit.INSTANCE;
                userKnobs$setAppTheme$2.invokeSuspend(unit);
                return unit;
            default:
                UserKnobs$setAppTheme$2 userKnobs$setAppTheme$22 = (UserKnobs$setAppTheme$2) create(mutablePreferences, continuation);
                Unit unit2 = Unit.INSTANCE;
                userKnobs$setAppTheme$22.invokeSuspend(unit2);
                return unit2;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        String str = this.$theme;
        switch (i) {
            case 0:
                MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
                ResultKt.throwOnFailure(obj);
                mutablePreferences.set(UserKnobs.APP_THEME, str);
                return unit;
            default:
                MutablePreferences mutablePreferences2 = (MutablePreferences) this.L$0;
                ResultKt.throwOnFailure(obj);
                if (str == null) {
                    mutablePreferences2.remove(UserKnobs.LAST_USED_TUNNEL);
                } else {
                    mutablePreferences2.set(UserKnobs.LAST_USED_TUNNEL, str);
                }
                return unit;
        }
    }
}
