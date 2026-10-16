package com.portal.wg.lite.preference;

import com.portal.wg.lite.preference.ToolsInstallerPreference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ToolsInstallerPreference$onClick$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public int label;
    public final /* synthetic */ ToolsInstallerPreference this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ToolsInstallerPreference$onClick$1(ToolsInstallerPreference toolsInstallerPreference, Continuation continuation, int i) {
        super(2, continuation);
        this.$r8$classId = i;
        this.this$0 = toolsInstallerPreference;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                return new ToolsInstallerPreference$onClick$1(this.this$0, continuation, 0);
            default:
                return new ToolsInstallerPreference$onClick$1(this.this$0, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.$r8$classId) {
            case 0:
                return ((ToolsInstallerPreference$onClick$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((ToolsInstallerPreference$onClick$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                int i = this.label;
                ToolsInstallerPreference.State state = ToolsInstallerPreference.State.FAILURE;
                ToolsInstallerPreference toolsInstallerPreference = this.this$0;
                try {
                    if (i != 0) {
                        if (i == 1) {
                            ResultKt.throwOnFailure(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        DefaultIoScheduler defaultIoScheduler = Dispatchers.IO;
                        ToolsInstallerPreference$onClick$1$result$1 toolsInstallerPreference$onClick$1$result$1 = new ToolsInstallerPreference$onClick$1$result$1(2, null, 0);
                        this.label = 1;
                        obj = AwaitKt.withContext(defaultIoScheduler, toolsInstallerPreference$onClick$1$result$1, this);
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    int intValue = ((Number) obj).intValue();
                    if ((intValue & 5) == 5) {
                        toolsInstallerPreference.setState(ToolsInstallerPreference.State.SUCCESS_MAGISK);
                    } else if ((intValue & 9) == 9) {
                        toolsInstallerPreference.setState(ToolsInstallerPreference.State.SUCCESS_SYSTEM);
                    } else {
                        toolsInstallerPreference.setState(state);
                    }
                } catch (Throwable unused) {
                    toolsInstallerPreference.setState(state);
                }
                return Unit.INSTANCE;
            default:
                int i2 = this.label;
                ToolsInstallerPreference.State state2 = ToolsInstallerPreference.State.INITIAL;
                ToolsInstallerPreference toolsInstallerPreference2 = this.this$0;
                try {
                    if (i2 != 0) {
                        if (i2 == 1) {
                            ResultKt.throwOnFailure(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        DefaultIoScheduler defaultIoScheduler2 = Dispatchers.IO;
                        ToolsInstallerPreference$onClick$1$result$1 toolsInstallerPreference$onClick$1$result$12 = new ToolsInstallerPreference$onClick$1$result$1(2, null, 2);
                        this.label = 1;
                        obj = AwaitKt.withContext(defaultIoScheduler2, toolsInstallerPreference$onClick$1$result$12, this);
                        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (obj == coroutineSingletons2) {
                            return coroutineSingletons2;
                        }
                    }
                    int intValue2 = ((Number) obj).intValue();
                    if (intValue2 == 0) {
                        toolsInstallerPreference2.setState(state2);
                    } else if ((intValue2 & 1) == 1) {
                        toolsInstallerPreference2.setState(ToolsInstallerPreference.State.ALREADY);
                    } else if ((intValue2 & 6) == 6) {
                        toolsInstallerPreference2.setState(ToolsInstallerPreference.State.INITIAL_MAGISK);
                    } else if ((intValue2 & 10) == 10) {
                        toolsInstallerPreference2.setState(ToolsInstallerPreference.State.INITIAL_SYSTEM);
                    } else {
                        toolsInstallerPreference2.setState(state2);
                    }
                } catch (Throwable unused2) {
                    toolsInstallerPreference2.setState(state2);
                }
                return Unit.INSTANCE;
        }
    }
}
