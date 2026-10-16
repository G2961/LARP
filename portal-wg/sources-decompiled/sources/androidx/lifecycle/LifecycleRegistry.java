package androidx.lifecycle;

import android.os.Looper;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.arch.core.internal.FastSafeIterableMap;
import androidx.arch.core.internal.SafeIterableMap;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.lifecycle.Lifecycle$Event;
import androidx.savedstate.Recreator;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlowImpl;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class LifecycleRegistry {
    public final StateFlowImpl _currentStateFlow;
    public int addingObserverCounter;
    public boolean handlingEvent;
    public final WeakReference lifecycleOwner;
    public boolean newEventOccurred;
    public final ArrayList parentStates;
    public Lifecycle$State state;
    public AtomicReference internalScopeRef = new AtomicReference();
    public final boolean enforceMainThread = true;
    public FastSafeIterableMap observerMap = new FastSafeIterableMap();

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class ObserverWithState {
        public LifecycleEventObserver lifecycleObserver;
        public Lifecycle$State state;

        public final void dispatchEvent(LifecycleOwner lifecycleOwner, Lifecycle$Event lifecycle$Event) {
            Lifecycle$State targetState = lifecycle$Event.getTargetState();
            Lifecycle$State state1 = this.state;
            Intrinsics.checkNotNullParameter(state1, "state1");
            if (targetState.compareTo(state1) < 0) {
                state1 = targetState;
            }
            this.state = state1;
            this.lifecycleObserver.onStateChanged(lifecycleOwner, lifecycle$Event);
            this.state = targetState;
        }
    }

    public LifecycleRegistry(LifecycleOwner lifecycleOwner) {
        Lifecycle$State lifecycle$State = Lifecycle$State.INITIALIZED;
        this.state = lifecycle$State;
        this.parentStates = new ArrayList();
        this.lifecycleOwner = new WeakReference(lifecycleOwner);
        this._currentStateFlow = new StateFlowImpl(lifecycle$State);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, androidx.lifecycle.LifecycleRegistry$ObserverWithState] */
    public final void addObserver(LifecycleObserver lifecycleObserver) {
        LifecycleEventObserver defaultLifecycleObserverAdapter;
        Object obj;
        LifecycleOwner lifecycleOwner;
        Lifecycle$Event lifecycle$Event;
        enforceMainThreadIfNeeded("addObserver");
        Lifecycle$State lifecycle$State = this.state;
        Lifecycle$State lifecycle$State2 = Lifecycle$State.DESTROYED;
        if (lifecycle$State != lifecycle$State2) {
            lifecycle$State2 = Lifecycle$State.INITIALIZED;
        }
        ?? obj2 = new Object();
        HashMap hashMap = Lifecycling.callbackCache;
        boolean z = lifecycleObserver instanceof LifecycleEventObserver;
        boolean z2 = lifecycleObserver instanceof EmojiCompatInitializer.AnonymousClass1;
        int i = 3;
        Object obj3 = null;
        int i2 = 0;
        if (z && z2) {
            defaultLifecycleObserverAdapter = new DefaultLifecycleObserverAdapter((EmojiCompatInitializer.AnonymousClass1) lifecycleObserver, i2, (LifecycleEventObserver) lifecycleObserver);
        } else if (z2) {
            defaultLifecycleObserverAdapter = new DefaultLifecycleObserverAdapter((EmojiCompatInitializer.AnonymousClass1) lifecycleObserver, i2, obj3);
        } else if (z) {
            defaultLifecycleObserverAdapter = (LifecycleEventObserver) lifecycleObserver;
        } else {
            Class<?> cls = lifecycleObserver.getClass();
            if (Lifecycling.getObserverConstructorType(cls) == 2) {
                Object obj4 = Lifecycling.classToAdapters.get(cls);
                Intrinsics.checkNotNull(obj4);
                List list = (List) obj4;
                if (list.size() != 1) {
                    int size = list.size();
                    GeneratedAdapter[] generatedAdapterArr = new GeneratedAdapter[size];
                    if (size <= 0) {
                        defaultLifecycleObserverAdapter = new Recreator(i, generatedAdapterArr);
                    } else {
                        Lifecycling.createGeneratedAdapter((Constructor) list.get(0), lifecycleObserver);
                        throw null;
                    }
                } else {
                    Lifecycling.createGeneratedAdapter((Constructor) list.get(0), lifecycleObserver);
                    throw null;
                }
            } else {
                defaultLifecycleObserverAdapter = new DefaultLifecycleObserverAdapter(lifecycleObserver);
            }
        }
        obj2.lifecycleObserver = defaultLifecycleObserverAdapter;
        obj2.state = lifecycle$State2;
        FastSafeIterableMap fastSafeIterableMap = this.observerMap;
        SafeIterableMap.Entry entry = fastSafeIterableMap.get(lifecycleObserver);
        if (entry != null) {
            obj = entry.mValue;
        } else {
            HashMap hashMap2 = fastSafeIterableMap.mHashMap;
            SafeIterableMap.Entry entry2 = new SafeIterableMap.Entry(lifecycleObserver, obj2);
            fastSafeIterableMap.mSize++;
            SafeIterableMap.Entry entry3 = fastSafeIterableMap.mEnd;
            if (entry3 == null) {
                fastSafeIterableMap.mStart = entry2;
                fastSafeIterableMap.mEnd = entry2;
            } else {
                entry3.mNext = entry2;
                entry2.mPrevious = entry3;
                fastSafeIterableMap.mEnd = entry2;
            }
            hashMap2.put(lifecycleObserver, entry2);
            obj = null;
        }
        if (((ObserverWithState) obj) != null || (lifecycleOwner = (LifecycleOwner) this.lifecycleOwner.get()) == null) {
            return;
        }
        if (this.addingObserverCounter != 0 || this.handlingEvent) {
            i2 = 1;
        }
        Lifecycle$State calculateTargetState = calculateTargetState(lifecycleObserver);
        this.addingObserverCounter++;
        while (obj2.state.compareTo(calculateTargetState) < 0 && this.observerMap.mHashMap.containsKey(lifecycleObserver)) {
            Lifecycle$State lifecycle$State3 = obj2.state;
            ArrayList arrayList = this.parentStates;
            arrayList.add(lifecycle$State3);
            Lifecycle$Event.Companion companion = Lifecycle$Event.Companion;
            Lifecycle$State state = obj2.state;
            companion.getClass();
            Intrinsics.checkNotNullParameter(state, "state");
            int ordinal = state.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        lifecycle$Event = null;
                    } else {
                        lifecycle$Event = Lifecycle$Event.ON_RESUME;
                    }
                } else {
                    lifecycle$Event = Lifecycle$Event.ON_START;
                }
            } else {
                lifecycle$Event = Lifecycle$Event.ON_CREATE;
            }
            if (lifecycle$Event != null) {
                obj2.dispatchEvent(lifecycleOwner, lifecycle$Event);
                arrayList.remove(arrayList.size() - 1);
                calculateTargetState = calculateTargetState(lifecycleObserver);
            } else {
                throw new IllegalStateException("no event up from " + obj2.state);
            }
        }
        if (i2 == 0) {
            sync();
        }
        this.addingObserverCounter--;
    }

    public final Lifecycle$State calculateTargetState(LifecycleObserver lifecycleObserver) {
        SafeIterableMap.Entry entry;
        Lifecycle$State lifecycle$State;
        ObserverWithState observerWithState;
        HashMap hashMap = this.observerMap.mHashMap;
        Lifecycle$State lifecycle$State2 = null;
        if (hashMap.containsKey(lifecycleObserver)) {
            entry = ((SafeIterableMap.Entry) hashMap.get(lifecycleObserver)).mPrevious;
        } else {
            entry = null;
        }
        if (entry != null && (observerWithState = (ObserverWithState) entry.mValue) != null) {
            lifecycle$State = observerWithState.state;
        } else {
            lifecycle$State = null;
        }
        ArrayList arrayList = this.parentStates;
        if (!arrayList.isEmpty()) {
            lifecycle$State2 = (Lifecycle$State) arrayList.get(arrayList.size() - 1);
        }
        Lifecycle$State state1 = this.state;
        Intrinsics.checkNotNullParameter(state1, "state1");
        if (lifecycle$State == null || lifecycle$State.compareTo(state1) >= 0) {
            lifecycle$State = state1;
        }
        if (lifecycle$State2 != null && lifecycle$State2.compareTo(lifecycle$State) < 0) {
            return lifecycle$State2;
        }
        return lifecycle$State;
    }

    public final void enforceMainThreadIfNeeded(String str) {
        if (this.enforceMainThread) {
            ArchTaskExecutor.getInstance().mDelegate.getClass();
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                return;
            }
            throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
        }
    }

    public final void handleLifecycleEvent(Lifecycle$Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        enforceMainThreadIfNeeded("handleLifecycleEvent");
        moveToState(event.getTargetState());
    }

    public final void moveToState(Lifecycle$State lifecycle$State) {
        Lifecycle$State lifecycle$State2 = this.state;
        if (lifecycle$State2 != lifecycle$State) {
            Lifecycle$State lifecycle$State3 = Lifecycle$State.INITIALIZED;
            Lifecycle$State lifecycle$State4 = Lifecycle$State.DESTROYED;
            if (lifecycle$State2 == lifecycle$State3 && lifecycle$State == lifecycle$State4) {
                throw new IllegalStateException(("no event down from " + this.state + " in component " + this.lifecycleOwner.get()).toString());
            }
            this.state = lifecycle$State;
            if (!this.handlingEvent && this.addingObserverCounter == 0) {
                this.handlingEvent = true;
                sync();
                this.handlingEvent = false;
                if (this.state == lifecycle$State4) {
                    this.observerMap = new FastSafeIterableMap();
                    return;
                }
                return;
            }
            this.newEventOccurred = true;
        }
    }

    public final void removeObserver(LifecycleObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        enforceMainThreadIfNeeded("removeObserver");
        this.observerMap.remove(observer);
    }

    public final void setCurrentState() {
        enforceMainThreadIfNeeded("setCurrentState");
        moveToState(Lifecycle$State.CREATED);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0030, code lost:
    
        r12.newEventOccurred = false;
        r12._currentStateFlow.setValue(r12.state);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void sync() {
        Lifecycle$Event lifecycle$Event;
        Lifecycle$Event lifecycle$Event2;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.lifecycleOwner.get();
        if (lifecycleOwner == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            FastSafeIterableMap fastSafeIterableMap = this.observerMap;
            if (fastSafeIterableMap.mSize != 0) {
                SafeIterableMap.Entry entry = fastSafeIterableMap.mStart;
                Intrinsics.checkNotNull(entry);
                Lifecycle$State lifecycle$State = ((ObserverWithState) entry.mValue).state;
                SafeIterableMap.Entry entry2 = this.observerMap.mEnd;
                Intrinsics.checkNotNull(entry2);
                Lifecycle$State lifecycle$State2 = ((ObserverWithState) entry2.mValue).state;
                if (lifecycle$State == lifecycle$State2 && this.state == lifecycle$State2) {
                    break;
                }
                this.newEventOccurred = false;
                Lifecycle$State lifecycle$State3 = this.state;
                SafeIterableMap.Entry entry3 = this.observerMap.mStart;
                Intrinsics.checkNotNull(entry3);
                int compareTo = lifecycle$State3.compareTo(((ObserverWithState) entry3.mValue).state);
                ArrayList arrayList = this.parentStates;
                if (compareTo < 0) {
                    FastSafeIterableMap fastSafeIterableMap2 = this.observerMap;
                    SafeIterableMap.AscendingIterator ascendingIterator = new SafeIterableMap.AscendingIterator(fastSafeIterableMap2.mEnd, fastSafeIterableMap2.mStart, 1);
                    fastSafeIterableMap2.mIterators.put(ascendingIterator, Boolean.FALSE);
                    while (ascendingIterator.hasNext() && !this.newEventOccurred) {
                        Map.Entry entry4 = (Map.Entry) ascendingIterator.next();
                        Intrinsics.checkNotNullExpressionValue(entry4, "next()");
                        LifecycleObserver lifecycleObserver = (LifecycleObserver) entry4.getKey();
                        ObserverWithState observerWithState = (ObserverWithState) entry4.getValue();
                        while (observerWithState.state.compareTo(this.state) > 0 && !this.newEventOccurred && this.observerMap.mHashMap.containsKey(lifecycleObserver)) {
                            Lifecycle$Event.Companion companion = Lifecycle$Event.Companion;
                            Lifecycle$State state = observerWithState.state;
                            companion.getClass();
                            Intrinsics.checkNotNullParameter(state, "state");
                            int ordinal = state.ordinal();
                            if (ordinal != 2) {
                                if (ordinal != 3) {
                                    if (ordinal != 4) {
                                        lifecycle$Event2 = null;
                                    } else {
                                        lifecycle$Event2 = Lifecycle$Event.ON_PAUSE;
                                    }
                                } else {
                                    lifecycle$Event2 = Lifecycle$Event.ON_STOP;
                                }
                            } else {
                                lifecycle$Event2 = Lifecycle$Event.ON_DESTROY;
                            }
                            if (lifecycle$Event2 != null) {
                                arrayList.add(lifecycle$Event2.getTargetState());
                                observerWithState.dispatchEvent(lifecycleOwner, lifecycle$Event2);
                                arrayList.remove(arrayList.size() - 1);
                            } else {
                                throw new IllegalStateException("no event down from " + observerWithState.state);
                            }
                        }
                    }
                }
                SafeIterableMap.Entry entry5 = this.observerMap.mEnd;
                if (!this.newEventOccurred && entry5 != null && this.state.compareTo(((ObserverWithState) entry5.mValue).state) > 0) {
                    FastSafeIterableMap fastSafeIterableMap3 = this.observerMap;
                    fastSafeIterableMap3.getClass();
                    SafeIterableMap.IteratorWithAdditions iteratorWithAdditions = new SafeIterableMap.IteratorWithAdditions();
                    fastSafeIterableMap3.mIterators.put(iteratorWithAdditions, Boolean.FALSE);
                    while (iteratorWithAdditions.hasNext() && !this.newEventOccurred) {
                        Map.Entry entry6 = (Map.Entry) iteratorWithAdditions.next();
                        LifecycleObserver lifecycleObserver2 = (LifecycleObserver) entry6.getKey();
                        ObserverWithState observerWithState2 = (ObserverWithState) entry6.getValue();
                        while (observerWithState2.state.compareTo(this.state) < 0 && !this.newEventOccurred && this.observerMap.mHashMap.containsKey(lifecycleObserver2)) {
                            arrayList.add(observerWithState2.state);
                            Lifecycle$Event.Companion companion2 = Lifecycle$Event.Companion;
                            Lifecycle$State state2 = observerWithState2.state;
                            companion2.getClass();
                            Intrinsics.checkNotNullParameter(state2, "state");
                            int ordinal2 = state2.ordinal();
                            if (ordinal2 != 1) {
                                if (ordinal2 != 2) {
                                    if (ordinal2 != 3) {
                                        lifecycle$Event = null;
                                    } else {
                                        lifecycle$Event = Lifecycle$Event.ON_RESUME;
                                    }
                                } else {
                                    lifecycle$Event = Lifecycle$Event.ON_START;
                                }
                            } else {
                                lifecycle$Event = Lifecycle$Event.ON_CREATE;
                            }
                            if (lifecycle$Event != null) {
                                observerWithState2.dispatchEvent(lifecycleOwner, lifecycle$Event);
                                arrayList.remove(arrayList.size() - 1);
                            } else {
                                throw new IllegalStateException("no event up from " + observerWithState2.state);
                            }
                        }
                    }
                }
            } else {
                break;
            }
        }
    }
}
