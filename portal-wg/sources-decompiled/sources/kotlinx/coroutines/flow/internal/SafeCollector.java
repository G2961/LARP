package kotlinx.coroutines.flow.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.LinesIterator;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.internal.ScopeCoroutine;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class SafeCollector extends ContinuationImpl implements FlowCollector {
    public final CoroutineContext collectContext;
    public final int collectContextSize;
    public final FlowCollector collector;
    public ContinuationImpl completion;
    public CoroutineContext lastEmissionContext;

    public SafeCollector(FlowCollector flowCollector, CoroutineContext coroutineContext) {
        super(NoOpContinuation.INSTANCE, EmptyCoroutineContext.INSTANCE);
        this.collector = flowCollector;
        this.collectContext = coroutineContext;
        this.collectContextSize = ((Number) coroutineContext.fold(0, SafeCollector$collectContextSize$1.INSTANCE)).intValue();
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, ContinuationImpl continuationImpl) {
        try {
            Object emit = emit(continuationImpl, obj);
            return emit == CoroutineSingletons.COROUTINE_SUSPENDED ? emit : Unit.INSTANCE;
        } catch (Throwable th) {
            this.lastEmissionContext = new DownstreamExceptionContext(th, continuationImpl.getContext());
            throw th;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl, kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public final CoroutineStackFrame getCallerFrame() {
        ContinuationImpl continuationImpl = this.completion;
        if (continuationImpl != null) {
            return continuationImpl;
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.ContinuationImpl, kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        CoroutineContext coroutineContext = this.lastEmissionContext;
        if (coroutineContext == null) {
            return EmptyCoroutineContext.INSTANCE;
        }
        return coroutineContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Throwable m2exceptionOrNullimpl = Result.m2exceptionOrNullimpl(obj);
        if (m2exceptionOrNullimpl != null) {
            this.lastEmissionContext = new DownstreamExceptionContext(m2exceptionOrNullimpl, getContext());
        }
        ContinuationImpl continuationImpl = this.completion;
        if (continuationImpl != null) {
            continuationImpl.resumeWith(obj);
        }
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01aa A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(ContinuationImpl continuationImpl, Object obj) {
        List list;
        Comparable comparable;
        String str;
        CoroutineContext context = continuationImpl.getContext();
        Job job = (Job) context.get(Job.Key.$$INSTANCE);
        if (job != null && !job.isActive()) {
            throw job.getCancellationException();
        }
        CoroutineContext coroutineContext = this.lastEmissionContext;
        if (coroutineContext != context) {
            if (coroutineContext instanceof DownstreamExceptionContext) {
                String str2 = "\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((DownstreamExceptionContext) coroutineContext).e + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
                Intrinsics.checkNotNullParameter(str2, "<this>");
                LinesIterator linesIterator = new LinesIterator(str2);
                if (!linesIterator.hasNext()) {
                    list = EmptyList.INSTANCE;
                } else {
                    Object next = linesIterator.next();
                    if (!linesIterator.hasNext()) {
                        list = ResultKt.listOf(next);
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(next);
                        while (linesIterator.hasNext()) {
                            arrayList.add(linesIterator.next());
                        }
                        list = arrayList;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    String str3 = (String) obj2;
                    Intrinsics.checkNotNullParameter(str3, "<this>");
                    int i = 0;
                    while (true) {
                        if (i < str3.length()) {
                            char charAt = str3.charAt(i);
                            if (!Character.isWhitespace(charAt) && !Character.isSpaceChar(charAt)) {
                                arrayList2.add(obj2);
                                break;
                            }
                            i++;
                        }
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    String str4 = (String) it.next();
                    int length = str4.length();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            i2 = -1;
                            break;
                        }
                        char charAt2 = str4.charAt(i2);
                        if (!Character.isWhitespace(charAt2) && !Character.isSpaceChar(charAt2)) {
                            break;
                        }
                        i2++;
                    }
                    if (i2 == -1) {
                        i2 = str4.length();
                    }
                    arrayList3.add(Integer.valueOf(i2));
                }
                Iterator it2 = arrayList3.iterator();
                if (it2.hasNext()) {
                    comparable = (Comparable) it2.next();
                    while (it2.hasNext()) {
                        Comparable comparable2 = (Comparable) it2.next();
                        if (comparable.compareTo(comparable2) > 0) {
                            comparable = comparable2;
                        }
                    }
                } else {
                    comparable = null;
                }
                Integer num = (Integer) comparable;
                int intValue = num != null ? num.intValue() : 0;
                int length2 = str2.length();
                list.size();
                int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(list);
                ArrayList arrayList4 = new ArrayList();
                int i3 = 0;
                for (Object obj3 : list) {
                    int i4 = i3 + 1;
                    if (i3 >= 0) {
                        String str5 = (String) obj3;
                        if (i3 == 0 || i3 == lastIndex) {
                            Intrinsics.checkNotNullParameter(str5, "<this>");
                            for (int i5 = 0; i5 < str5.length(); i5++) {
                                char charAt3 = str5.charAt(i5);
                                if (Character.isWhitespace(charAt3) || Character.isSpaceChar(charAt3)) {
                                }
                            }
                            str = null;
                            if (str == null) {
                                arrayList4.add(str);
                            }
                            i3 = i4;
                        }
                        Intrinsics.checkNotNullParameter(str5, "<this>");
                        if (intValue < 0) {
                            throw new IllegalArgumentException(("Requested character count " + intValue + " is less than zero.").toString());
                        }
                        int length3 = str5.length();
                        if (intValue <= length3) {
                            length3 = intValue;
                        }
                        str = str5.substring(length3);
                        Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
                        if (str == null) {
                        }
                        i3 = i4;
                    } else {
                        throw new ArithmeticException("Index overflow has happened.");
                    }
                }
                StringBuilder sb = new StringBuilder(length2);
                CollectionsKt.joinTo(arrayList4, sb, "\n", "", "", "...", null);
                throw new IllegalStateException(sb.toString().toString());
            }
            if (((Number) context.fold(0, new Function2() { // from class: kotlinx.coroutines.flow.internal.SafeCollector_commonKt$checkContext$result$1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    int i6;
                    int intValue2 = ((Number) obj4).intValue();
                    CoroutineContext.Element element = (CoroutineContext.Element) obj5;
                    CoroutineContext.Key key = element.getKey();
                    CoroutineContext.Element element2 = SafeCollector.this.collectContext.get(key);
                    if (key != Job.Key.$$INSTANCE) {
                        if (element != element2) {
                            i6 = Integer.MIN_VALUE;
                        } else {
                            i6 = intValue2 + 1;
                        }
                        return Integer.valueOf(i6);
                    }
                    Job job2 = (Job) element2;
                    Job job3 = (Job) element;
                    while (true) {
                        if (job3 == null) {
                            job3 = null;
                            break;
                        }
                        if (job3 == job2 || !(job3 instanceof ScopeCoroutine)) {
                            break;
                        }
                        job3 = job3.getParent();
                    }
                    if (job3 == job2) {
                        if (job2 != null) {
                            intValue2++;
                        }
                        return Integer.valueOf(intValue2);
                    }
                    throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + job3 + ", expected child of " + job2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                }
            })).intValue() == this.collectContextSize) {
                this.lastEmissionContext = context;
            } else {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.collectContext + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
        }
        this.completion = continuationImpl;
        Function3 function3 = SafeCollectorKt.emitFun;
        FlowCollector flowCollector = this.collector;
        Intrinsics.checkNotNull(flowCollector, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        ((SafeCollectorKt$emitFun$1) function3).getClass();
        Object emit = flowCollector.emit(obj, this);
        if (!Intrinsics.areEqual(emit, CoroutineSingletons.COROUTINE_SUSPENDED)) {
            this.completion = null;
        }
        return emit;
    }
}
