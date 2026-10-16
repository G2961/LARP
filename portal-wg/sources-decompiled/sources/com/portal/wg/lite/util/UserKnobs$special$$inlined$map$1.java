package com.portal.wg.lite.util;

import androidx.datastore.core.Data;
import androidx.datastore.core.Final;
import androidx.datastore.core.ReadException;
import androidx.datastore.core.SingleProcessDataStore$data$1$invokeSuspend$$inlined$map$1$2$1;
import androidx.datastore.core.State;
import androidx.datastore.core.UnInitialized;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.datastore.preferences.core.MutablePreferences;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class UserKnobs$special$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: com.portal.wg.lite.util.UserKnobs$special$$inlined$map$1$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass2 implements FlowCollector {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ FlowCollector $this_unsafeFlow;

        /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
        /* renamed from: com.portal.wg.lite.util.UserKnobs$special$$inlined$map$1$2$1, reason: invalid class name */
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
                return AnonymousClass2.this.emit(null, this);
            }
        }

        public /* synthetic */ AnonymousClass2(FlowCollector flowCollector, int i) {
            this.$r8$classId = i;
            this.$this_unsafeFlow = flowCollector;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:111:0x01bc  */
        /* JADX WARN: Removed duplicated region for block: B:117:0x01ca  */
        /* JADX WARN: Removed duplicated region for block: B:132:0x0212  */
        /* JADX WARN: Removed duplicated region for block: B:138:0x0220  */
        /* JADX WARN: Removed duplicated region for block: B:152:0x0260  */
        /* JADX WARN: Removed duplicated region for block: B:158:0x026e  */
        /* JADX WARN: Removed duplicated region for block: B:173:0x02b6  */
        /* JADX WARN: Removed duplicated region for block: B:179:0x02c4  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
        /* JADX WARN: Removed duplicated region for block: B:206:0x0324  */
        /* JADX WARN: Removed duplicated region for block: B:212:0x0332  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0072  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0080  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x00c8  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x00d6  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x011e  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x012c  */
        /* JADX WARN: Removed duplicated region for block: B:90:0x0166  */
        /* JADX WARN: Removed duplicated region for block: B:96:0x0174  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(Object obj, ContinuationImpl continuationImpl) {
            AnonymousClass1 anonymousClass1;
            int i;
            boolean z;
            SingleProcessDataStore$data$1$invokeSuspend$$inlined$map$1$2$1 singleProcessDataStore$data$1$invokeSuspend$$inlined$map$1$2$1;
            int i2;
            UserKnobs$special$$inlined$map$2$2$1 userKnobs$special$$inlined$map$2$2$1;
            int i3;
            boolean z2;
            UserKnobs$special$$inlined$map$3$2$1 userKnobs$special$$inlined$map$3$2$1;
            int i4;
            UserKnobs$special$$inlined$map$4$2$1 userKnobs$special$$inlined$map$4$2$1;
            int i5;
            boolean z3;
            UserKnobs$special$$inlined$map$5$2$1 userKnobs$special$$inlined$map$5$2$1;
            int i6;
            boolean z4;
            UserKnobs$special$$inlined$map$6$2$1 userKnobs$special$$inlined$map$6$2$1;
            int i7;
            UserKnobs$special$$inlined$map$7$2$1 userKnobs$special$$inlined$map$7$2$1;
            int i8;
            boolean z5;
            UserKnobs$special$$inlined$map$8$2$1 userKnobs$special$$inlined$map$8$2$1;
            int i9;
            boolean z6;
            UserKnobs$special$$inlined$map$9$2$1 userKnobs$special$$inlined$map$9$2$1;
            int i10;
            switch (this.$r8$classId) {
                case 0:
                    if (continuationImpl instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuationImpl;
                        int i11 = anonymousClass1.label;
                        if ((i11 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i11 - Integer.MIN_VALUE;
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
                                Boolean bool = (Boolean) ((MutablePreferences) obj).get(UserKnobs.ENABLE_KERNEL_MODULE);
                                if (bool != null) {
                                    z = bool.booleanValue();
                                } else {
                                    z = false;
                                }
                                Boolean valueOf = Boolean.valueOf(z);
                                anonymousClass1.label = 1;
                                Object emit = this.$this_unsafeFlow.emit(valueOf, anonymousClass1);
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
                case 1:
                    if (continuationImpl instanceof SingleProcessDataStore$data$1$invokeSuspend$$inlined$map$1$2$1) {
                        singleProcessDataStore$data$1$invokeSuspend$$inlined$map$1$2$1 = (SingleProcessDataStore$data$1$invokeSuspend$$inlined$map$1$2$1) continuationImpl;
                        int i12 = singleProcessDataStore$data$1$invokeSuspend$$inlined$map$1$2$1.label;
                        if ((i12 & Integer.MIN_VALUE) != 0) {
                            singleProcessDataStore$data$1$invokeSuspend$$inlined$map$1$2$1.label = i12 - Integer.MIN_VALUE;
                            Object obj3 = singleProcessDataStore$data$1$invokeSuspend$$inlined$map$1$2$1.result;
                            i2 = singleProcessDataStore$data$1$invokeSuspend$$inlined$map$1$2$1.label;
                            if (i2 == 0) {
                                if (i2 == 1) {
                                    ResultKt.throwOnFailure(obj3);
                                } else {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                            } else {
                                ResultKt.throwOnFailure(obj3);
                                State state = (State) obj;
                                if (!(state instanceof ReadException)) {
                                    if (!(state instanceof Final)) {
                                        if (state instanceof Data) {
                                            Object obj4 = ((Data) state).value;
                                            singleProcessDataStore$data$1$invokeSuspend$$inlined$map$1$2$1.label = 1;
                                            Object emit2 = this.$this_unsafeFlow.emit(obj4, singleProcessDataStore$data$1$invokeSuspend$$inlined$map$1$2$1);
                                            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                                            if (emit2 == coroutineSingletons2) {
                                                return coroutineSingletons2;
                                            }
                                        } else {
                                            if (state instanceof UnInitialized) {
                                                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                                            }
                                            throw new RuntimeException();
                                        }
                                    } else {
                                        throw ((Final) state).finalException;
                                    }
                                } else {
                                    throw ((ReadException) state).readException;
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    singleProcessDataStore$data$1$invokeSuspend$$inlined$map$1$2$1 = new SingleProcessDataStore$data$1$invokeSuspend$$inlined$map$1$2$1(this, continuationImpl);
                    Object obj32 = singleProcessDataStore$data$1$invokeSuspend$$inlined$map$1$2$1.result;
                    i2 = singleProcessDataStore$data$1$invokeSuspend$$inlined$map$1$2$1.label;
                    if (i2 == 0) {
                    }
                    return Unit.INSTANCE;
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    if (continuationImpl instanceof UserKnobs$special$$inlined$map$2$2$1) {
                        userKnobs$special$$inlined$map$2$2$1 = (UserKnobs$special$$inlined$map$2$2$1) continuationImpl;
                        int i13 = userKnobs$special$$inlined$map$2$2$1.label;
                        if ((i13 & Integer.MIN_VALUE) != 0) {
                            userKnobs$special$$inlined$map$2$2$1.label = i13 - Integer.MIN_VALUE;
                            Object obj5 = userKnobs$special$$inlined$map$2$2$1.result;
                            i3 = userKnobs$special$$inlined$map$2$2$1.label;
                            if (i3 == 0) {
                                if (i3 == 1) {
                                    ResultKt.throwOnFailure(obj5);
                                } else {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                            } else {
                                ResultKt.throwOnFailure(obj5);
                                Boolean bool2 = (Boolean) ((MutablePreferences) obj).get(UserKnobs.MULTIPLE_TUNNELS);
                                if (bool2 != null) {
                                    z2 = bool2.booleanValue();
                                } else {
                                    z2 = false;
                                }
                                Boolean valueOf2 = Boolean.valueOf(z2);
                                userKnobs$special$$inlined$map$2$2$1.label = 1;
                                Object emit3 = this.$this_unsafeFlow.emit(valueOf2, userKnobs$special$$inlined$map$2$2$1);
                                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                                if (emit3 == coroutineSingletons3) {
                                    return coroutineSingletons3;
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    userKnobs$special$$inlined$map$2$2$1 = new UserKnobs$special$$inlined$map$2$2$1(this, continuationImpl);
                    Object obj52 = userKnobs$special$$inlined$map$2$2$1.result;
                    i3 = userKnobs$special$$inlined$map$2$2$1.label;
                    if (i3 == 0) {
                    }
                    return Unit.INSTANCE;
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    if (continuationImpl instanceof UserKnobs$special$$inlined$map$3$2$1) {
                        userKnobs$special$$inlined$map$3$2$1 = (UserKnobs$special$$inlined$map$3$2$1) continuationImpl;
                        int i14 = userKnobs$special$$inlined$map$3$2$1.label;
                        if ((i14 & Integer.MIN_VALUE) != 0) {
                            userKnobs$special$$inlined$map$3$2$1.label = i14 - Integer.MIN_VALUE;
                            Object obj6 = userKnobs$special$$inlined$map$3$2$1.result;
                            i4 = userKnobs$special$$inlined$map$3$2$1.label;
                            if (i4 == 0) {
                                if (i4 == 1) {
                                    ResultKt.throwOnFailure(obj6);
                                } else {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                            } else {
                                ResultKt.throwOnFailure(obj6);
                                String str = (String) ((MutablePreferences) obj).get(UserKnobs.APP_THEME);
                                if (str == null) {
                                    str = "amoled";
                                }
                                userKnobs$special$$inlined$map$3$2$1.label = 1;
                                Object emit4 = this.$this_unsafeFlow.emit(str, userKnobs$special$$inlined$map$3$2$1);
                                CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                                if (emit4 == coroutineSingletons4) {
                                    return coroutineSingletons4;
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    userKnobs$special$$inlined$map$3$2$1 = new UserKnobs$special$$inlined$map$3$2$1(this, continuationImpl);
                    Object obj62 = userKnobs$special$$inlined$map$3$2$1.result;
                    i4 = userKnobs$special$$inlined$map$3$2$1.label;
                    if (i4 == 0) {
                    }
                    return Unit.INSTANCE;
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    if (continuationImpl instanceof UserKnobs$special$$inlined$map$4$2$1) {
                        userKnobs$special$$inlined$map$4$2$1 = (UserKnobs$special$$inlined$map$4$2$1) continuationImpl;
                        int i15 = userKnobs$special$$inlined$map$4$2$1.label;
                        if ((i15 & Integer.MIN_VALUE) != 0) {
                            userKnobs$special$$inlined$map$4$2$1.label = i15 - Integer.MIN_VALUE;
                            Object obj7 = userKnobs$special$$inlined$map$4$2$1.result;
                            i5 = userKnobs$special$$inlined$map$4$2$1.label;
                            if (i5 == 0) {
                                if (i5 == 1) {
                                    ResultKt.throwOnFailure(obj7);
                                } else {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                            } else {
                                ResultKt.throwOnFailure(obj7);
                                Boolean bool3 = (Boolean) ((MutablePreferences) obj).get(UserKnobs.ALLOW_REMOTE_CONTROL_INTENTS);
                                if (bool3 != null) {
                                    z3 = bool3.booleanValue();
                                } else {
                                    z3 = false;
                                }
                                Boolean valueOf3 = Boolean.valueOf(z3);
                                userKnobs$special$$inlined$map$4$2$1.label = 1;
                                Object emit5 = this.$this_unsafeFlow.emit(valueOf3, userKnobs$special$$inlined$map$4$2$1);
                                CoroutineSingletons coroutineSingletons5 = CoroutineSingletons.COROUTINE_SUSPENDED;
                                if (emit5 == coroutineSingletons5) {
                                    return coroutineSingletons5;
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    userKnobs$special$$inlined$map$4$2$1 = new UserKnobs$special$$inlined$map$4$2$1(this, continuationImpl);
                    Object obj72 = userKnobs$special$$inlined$map$4$2$1.result;
                    i5 = userKnobs$special$$inlined$map$4$2$1.label;
                    if (i5 == 0) {
                    }
                    return Unit.INSTANCE;
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    if (continuationImpl instanceof UserKnobs$special$$inlined$map$5$2$1) {
                        userKnobs$special$$inlined$map$5$2$1 = (UserKnobs$special$$inlined$map$5$2$1) continuationImpl;
                        int i16 = userKnobs$special$$inlined$map$5$2$1.label;
                        if ((i16 & Integer.MIN_VALUE) != 0) {
                            userKnobs$special$$inlined$map$5$2$1.label = i16 - Integer.MIN_VALUE;
                            Object obj8 = userKnobs$special$$inlined$map$5$2$1.result;
                            i6 = userKnobs$special$$inlined$map$5$2$1.label;
                            if (i6 == 0) {
                                if (i6 == 1) {
                                    ResultKt.throwOnFailure(obj8);
                                } else {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                            } else {
                                ResultKt.throwOnFailure(obj8);
                                Boolean bool4 = (Boolean) ((MutablePreferences) obj).get(UserKnobs.RESTORE_ON_BOOT);
                                if (bool4 != null) {
                                    z4 = bool4.booleanValue();
                                } else {
                                    z4 = false;
                                }
                                Boolean valueOf4 = Boolean.valueOf(z4);
                                userKnobs$special$$inlined$map$5$2$1.label = 1;
                                Object emit6 = this.$this_unsafeFlow.emit(valueOf4, userKnobs$special$$inlined$map$5$2$1);
                                CoroutineSingletons coroutineSingletons6 = CoroutineSingletons.COROUTINE_SUSPENDED;
                                if (emit6 == coroutineSingletons6) {
                                    return coroutineSingletons6;
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    userKnobs$special$$inlined$map$5$2$1 = new UserKnobs$special$$inlined$map$5$2$1(this, continuationImpl);
                    Object obj82 = userKnobs$special$$inlined$map$5$2$1.result;
                    i6 = userKnobs$special$$inlined$map$5$2$1.label;
                    if (i6 == 0) {
                    }
                    return Unit.INSTANCE;
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (continuationImpl instanceof UserKnobs$special$$inlined$map$6$2$1) {
                        userKnobs$special$$inlined$map$6$2$1 = (UserKnobs$special$$inlined$map$6$2$1) continuationImpl;
                        int i17 = userKnobs$special$$inlined$map$6$2$1.label;
                        if ((i17 & Integer.MIN_VALUE) != 0) {
                            userKnobs$special$$inlined$map$6$2$1.label = i17 - Integer.MIN_VALUE;
                            Object obj9 = userKnobs$special$$inlined$map$6$2$1.result;
                            i7 = userKnobs$special$$inlined$map$6$2$1.label;
                            if (i7 == 0) {
                                if (i7 == 1) {
                                    ResultKt.throwOnFailure(obj9);
                                } else {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                            } else {
                                ResultKt.throwOnFailure(obj9);
                                Object obj10 = ((MutablePreferences) obj).get(UserKnobs.LAST_USED_TUNNEL);
                                userKnobs$special$$inlined$map$6$2$1.label = 1;
                                Object emit7 = this.$this_unsafeFlow.emit(obj10, userKnobs$special$$inlined$map$6$2$1);
                                CoroutineSingletons coroutineSingletons7 = CoroutineSingletons.COROUTINE_SUSPENDED;
                                if (emit7 == coroutineSingletons7) {
                                    return coroutineSingletons7;
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    userKnobs$special$$inlined$map$6$2$1 = new UserKnobs$special$$inlined$map$6$2$1(this, continuationImpl);
                    Object obj92 = userKnobs$special$$inlined$map$6$2$1.result;
                    i7 = userKnobs$special$$inlined$map$6$2$1.label;
                    if (i7 == 0) {
                    }
                    return Unit.INSTANCE;
                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (continuationImpl instanceof UserKnobs$special$$inlined$map$7$2$1) {
                        userKnobs$special$$inlined$map$7$2$1 = (UserKnobs$special$$inlined$map$7$2$1) continuationImpl;
                        int i18 = userKnobs$special$$inlined$map$7$2$1.label;
                        if ((i18 & Integer.MIN_VALUE) != 0) {
                            userKnobs$special$$inlined$map$7$2$1.label = i18 - Integer.MIN_VALUE;
                            Object obj11 = userKnobs$special$$inlined$map$7$2$1.result;
                            i8 = userKnobs$special$$inlined$map$7$2$1.label;
                            if (i8 == 0) {
                                if (i8 == 1) {
                                    ResultKt.throwOnFailure(obj11);
                                } else {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                            } else {
                                ResultKt.throwOnFailure(obj11);
                                Boolean bool5 = (Boolean) ((MutablePreferences) obj).get(UserKnobs.HIDE_WARP_FAB);
                                if (bool5 != null) {
                                    z5 = bool5.booleanValue();
                                } else {
                                    z5 = false;
                                }
                                Boolean valueOf5 = Boolean.valueOf(z5);
                                userKnobs$special$$inlined$map$7$2$1.label = 1;
                                Object emit8 = this.$this_unsafeFlow.emit(valueOf5, userKnobs$special$$inlined$map$7$2$1);
                                CoroutineSingletons coroutineSingletons8 = CoroutineSingletons.COROUTINE_SUSPENDED;
                                if (emit8 == coroutineSingletons8) {
                                    return coroutineSingletons8;
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    userKnobs$special$$inlined$map$7$2$1 = new UserKnobs$special$$inlined$map$7$2$1(this, continuationImpl);
                    Object obj112 = userKnobs$special$$inlined$map$7$2$1.result;
                    i8 = userKnobs$special$$inlined$map$7$2$1.label;
                    if (i8 == 0) {
                    }
                    return Unit.INSTANCE;
                case 8:
                    if (continuationImpl instanceof UserKnobs$special$$inlined$map$8$2$1) {
                        userKnobs$special$$inlined$map$8$2$1 = (UserKnobs$special$$inlined$map$8$2$1) continuationImpl;
                        int i19 = userKnobs$special$$inlined$map$8$2$1.label;
                        if ((i19 & Integer.MIN_VALUE) != 0) {
                            userKnobs$special$$inlined$map$8$2$1.label = i19 - Integer.MIN_VALUE;
                            Object obj12 = userKnobs$special$$inlined$map$8$2$1.result;
                            i9 = userKnobs$special$$inlined$map$8$2$1.label;
                            if (i9 == 0) {
                                if (i9 == 1) {
                                    ResultKt.throwOnFailure(obj12);
                                } else {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                            } else {
                                ResultKt.throwOnFailure(obj12);
                                Boolean bool6 = (Boolean) ((MutablePreferences) obj).get(UserKnobs.VPN_NOTIFICATION_ENABLED);
                                if (bool6 != null) {
                                    z6 = bool6.booleanValue();
                                } else {
                                    z6 = false;
                                }
                                Boolean valueOf6 = Boolean.valueOf(z6);
                                userKnobs$special$$inlined$map$8$2$1.label = 1;
                                Object emit9 = this.$this_unsafeFlow.emit(valueOf6, userKnobs$special$$inlined$map$8$2$1);
                                CoroutineSingletons coroutineSingletons9 = CoroutineSingletons.COROUTINE_SUSPENDED;
                                if (emit9 == coroutineSingletons9) {
                                    return coroutineSingletons9;
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    userKnobs$special$$inlined$map$8$2$1 = new UserKnobs$special$$inlined$map$8$2$1(this, continuationImpl);
                    Object obj122 = userKnobs$special$$inlined$map$8$2$1.result;
                    i9 = userKnobs$special$$inlined$map$8$2$1.label;
                    if (i9 == 0) {
                    }
                    return Unit.INSTANCE;
                default:
                    if (continuationImpl instanceof UserKnobs$special$$inlined$map$9$2$1) {
                        userKnobs$special$$inlined$map$9$2$1 = (UserKnobs$special$$inlined$map$9$2$1) continuationImpl;
                        int i20 = userKnobs$special$$inlined$map$9$2$1.label;
                        if ((i20 & Integer.MIN_VALUE) != 0) {
                            userKnobs$special$$inlined$map$9$2$1.label = i20 - Integer.MIN_VALUE;
                            Object obj13 = userKnobs$special$$inlined$map$9$2$1.result;
                            i10 = userKnobs$special$$inlined$map$9$2$1.label;
                            if (i10 == 0) {
                                if (i10 == 1) {
                                    ResultKt.throwOnFailure(obj13);
                                } else {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                            } else {
                                ResultKt.throwOnFailure(obj13);
                                Object obj14 = (Set) ((MutablePreferences) obj).get(UserKnobs.RUNNING_TUNNELS);
                                if (obj14 == null) {
                                    obj14 = EmptySet.INSTANCE;
                                }
                                userKnobs$special$$inlined$map$9$2$1.label = 1;
                                Object emit10 = this.$this_unsafeFlow.emit(obj14, userKnobs$special$$inlined$map$9$2$1);
                                CoroutineSingletons coroutineSingletons10 = CoroutineSingletons.COROUTINE_SUSPENDED;
                                if (emit10 == coroutineSingletons10) {
                                    return coroutineSingletons10;
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    userKnobs$special$$inlined$map$9$2$1 = new UserKnobs$special$$inlined$map$9$2$1(this, continuationImpl);
                    Object obj132 = userKnobs$special$$inlined$map$9$2$1.result;
                    i10 = userKnobs$special$$inlined$map$9$2$1.label;
                    if (i10 == 0) {
                    }
                    return Unit.INSTANCE;
            }
        }
    }

    public /* synthetic */ UserKnobs$special$$inlined$map$1(Flow flow, int i) {
        this.$r8$classId = i;
        this.$this_unsafeTransform$inlined = flow;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Object collect = this.$this_unsafeTransform$inlined.collect(new AnonymousClass2(flowCollector, 0), continuation);
                if (collect != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    return Unit.INSTANCE;
                }
                return collect;
            case 1:
                Object collect2 = this.$this_unsafeTransform$inlined.collect(new AnonymousClass2(flowCollector, 2), continuation);
                if (collect2 != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    return Unit.INSTANCE;
                }
                return collect2;
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                Object collect3 = this.$this_unsafeTransform$inlined.collect(new AnonymousClass2(flowCollector, 3), continuation);
                if (collect3 != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    return Unit.INSTANCE;
                }
                return collect3;
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                Object collect4 = this.$this_unsafeTransform$inlined.collect(new AnonymousClass2(flowCollector, 4), continuation);
                if (collect4 != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    return Unit.INSTANCE;
                }
                return collect4;
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                Object collect5 = this.$this_unsafeTransform$inlined.collect(new AnonymousClass2(flowCollector, 5), continuation);
                if (collect5 != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    return Unit.INSTANCE;
                }
                return collect5;
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                Object collect6 = this.$this_unsafeTransform$inlined.collect(new AnonymousClass2(flowCollector, 6), continuation);
                if (collect6 != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    return Unit.INSTANCE;
                }
                return collect6;
            default:
                Object collect7 = this.$this_unsafeTransform$inlined.collect(new AnonymousClass2(flowCollector, 9), continuation);
                if (collect7 != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    return Unit.INSTANCE;
                }
                return collect7;
        }
    }
}
