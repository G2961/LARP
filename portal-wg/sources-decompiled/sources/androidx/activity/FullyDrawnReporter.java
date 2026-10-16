package androidx.activity;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.arch.core.internal.SafeIterableMap;
import androidx.datastore.preferences.core.Preferences$Key;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.savedstate.Recreator;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryOwner;
import com.portal.wg.lite.Application$$ExternalSyntheticLambda0;
import com.portal.wg.lite.preference.PreferencesPreferenceDataStore$getBoolean$1$invokeSuspend$$inlined$map$1$2;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class FullyDrawnReporter implements Flow {
    public final Object lock;
    public final Object onReportCallbacks;
    public boolean reportedFullyDrawn;

    public FullyDrawnReporter(SavedStateRegistryOwner savedStateRegistryOwner) {
        this.lock = savedStateRegistryOwner;
        this.onReportCallbacks = new SavedStateRegistry();
    }

    @Override // kotlinx.coroutines.flow.Flow
    public Object collect(FlowCollector flowCollector, Continuation continuation) {
        Object collect = ((Flow) this.lock).collect(new PreferencesPreferenceDataStore$getBoolean$1$invokeSuspend$$inlined$map$1$2(flowCollector, (Preferences$Key) this.onReportCallbacks, this.reportedFullyDrawn), continuation);
        if (collect == CoroutineSingletons.COROUTINE_SUSPENDED) {
            return collect;
        }
        return Unit.INSTANCE;
    }

    public void performAttach() {
        SavedStateRegistryOwner savedStateRegistryOwner = (SavedStateRegistryOwner) this.lock;
        LifecycleRegistry lifecycle = savedStateRegistryOwner.getLifecycle();
        if (lifecycle.state == Lifecycle$State.INITIALIZED) {
            lifecycle.addObserver(new Recreator(0, savedStateRegistryOwner));
            final SavedStateRegistry savedStateRegistry = (SavedStateRegistry) this.onReportCallbacks;
            if (!savedStateRegistry.attached) {
                lifecycle.addObserver(new LifecycleEventObserver() { // from class: androidx.savedstate.SavedStateRegistry$$ExternalSyntheticLambda0
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle$Event lifecycle$Event) {
                        SavedStateRegistry this$0 = SavedStateRegistry.this;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        if (lifecycle$Event == Lifecycle$Event.ON_START) {
                            this$0.isAllowingSavingState = true;
                        } else if (lifecycle$Event == Lifecycle$Event.ON_STOP) {
                            this$0.isAllowingSavingState = false;
                        }
                    }
                });
                savedStateRegistry.attached = true;
                this.reportedFullyDrawn = true;
                return;
            }
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
    }

    public void performRestore(Bundle bundle) {
        Bundle bundle2;
        if (!this.reportedFullyDrawn) {
            performAttach();
        }
        LifecycleRegistry lifecycle = ((SavedStateRegistryOwner) this.lock).getLifecycle();
        if (lifecycle.state.compareTo(Lifecycle$State.STARTED) < 0) {
            SavedStateRegistry savedStateRegistry = (SavedStateRegistry) this.onReportCallbacks;
            if (savedStateRegistry.attached) {
                if (!savedStateRegistry.isRestored) {
                    if (bundle != null) {
                        bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
                    } else {
                        bundle2 = null;
                    }
                    savedStateRegistry.restoredState = bundle2;
                    savedStateRegistry.isRestored = true;
                    return;
                }
                throw new IllegalStateException("SavedStateRegistry was already restored.");
            }
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + lifecycle.state).toString());
    }

    public void performSave(Bundle outBundle) {
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        SavedStateRegistry savedStateRegistry = (SavedStateRegistry) this.onReportCallbacks;
        savedStateRegistry.getClass();
        Bundle bundle = new Bundle();
        Bundle bundle2 = savedStateRegistry.restoredState;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        SafeIterableMap safeIterableMap = savedStateRegistry.components;
        safeIterableMap.getClass();
        SafeIterableMap.IteratorWithAdditions iteratorWithAdditions = new SafeIterableMap.IteratorWithAdditions();
        safeIterableMap.mIterators.put(iteratorWithAdditions, Boolean.FALSE);
        while (iteratorWithAdditions.hasNext()) {
            Map.Entry entry = (Map.Entry) iteratorWithAdditions.next();
            bundle.putBundle((String) entry.getKey(), ((SavedStateRegistry.SavedStateProvider) entry.getValue()).saveState());
        }
        if (!bundle.isEmpty()) {
            outBundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle);
        }
    }

    public FullyDrawnReporter(ComponentActivity.ReportFullyDrawnExecutorApi16Impl reportFullyDrawnExecutorApi16Impl, Application$$ExternalSyntheticLambda0 application$$ExternalSyntheticLambda0) {
        this.lock = new Object();
        this.onReportCallbacks = new ArrayList();
    }

    public FullyDrawnReporter(Flow flow, Preferences$Key preferences$Key, boolean z) {
        this.lock = flow;
        this.onReportCallbacks = preferences$Key;
        this.reportedFullyDrawn = z;
    }
}
