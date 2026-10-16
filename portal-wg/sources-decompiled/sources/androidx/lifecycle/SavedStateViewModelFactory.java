package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.viewmodel.MutableCreationExtras;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryOwner;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class SavedStateViewModelFactory implements ViewModelProvider$Factory {
    public final Application application;
    public final Bundle defaultArgs;
    public final ViewModelProvider$AndroidViewModelFactory factory;
    public final LifecycleRegistry lifecycle;
    public final SavedStateRegistry savedStateRegistry;

    public SavedStateViewModelFactory(Application application, SavedStateRegistryOwner savedStateRegistryOwner, Bundle bundle) {
        ViewModelProvider$AndroidViewModelFactory viewModelProvider$AndroidViewModelFactory;
        this.savedStateRegistry = savedStateRegistryOwner.getSavedStateRegistry();
        this.lifecycle = savedStateRegistryOwner.getLifecycle();
        this.defaultArgs = bundle;
        this.application = application;
        if (application != null) {
            if (ViewModelProvider$AndroidViewModelFactory.sInstance == null) {
                ViewModelProvider$AndroidViewModelFactory.sInstance = new ViewModelProvider$AndroidViewModelFactory(application);
            }
            viewModelProvider$AndroidViewModelFactory = ViewModelProvider$AndroidViewModelFactory.sInstance;
            Intrinsics.checkNotNull(viewModelProvider$AndroidViewModelFactory);
        } else {
            viewModelProvider$AndroidViewModelFactory = new ViewModelProvider$AndroidViewModelFactory(null);
        }
        this.factory = viewModelProvider$AndroidViewModelFactory;
    }

    @Override // androidx.lifecycle.ViewModelProvider$Factory
    public final ViewModel create(Class cls, MutableCreationExtras mutableCreationExtras) {
        Constructor findMatchingConstructor;
        SavedStateHandleSupport$DEFAULT_ARGS_KEY$1 savedStateHandleSupport$DEFAULT_ARGS_KEY$1 = SavedStateHandleSupport$DEFAULT_ARGS_KEY$1.INSTANCE$1;
        LinkedHashMap linkedHashMap = mutableCreationExtras.map;
        String str = (String) linkedHashMap.get(savedStateHandleSupport$DEFAULT_ARGS_KEY$1);
        if (str != null) {
            if (linkedHashMap.get(LifecycleOwnerKt.SAVED_STATE_REGISTRY_OWNER_KEY) != null && linkedHashMap.get(LifecycleOwnerKt.VIEW_MODEL_STORE_OWNER_KEY) != null) {
                Application application = (Application) linkedHashMap.get(SavedStateHandleSupport$DEFAULT_ARGS_KEY$1.INSTANCE);
                boolean isAssignableFrom = AndroidViewModel.class.isAssignableFrom(cls);
                if (isAssignableFrom && application != null) {
                    findMatchingConstructor = SavedStateViewModelFactoryKt.findMatchingConstructor(cls, SavedStateViewModelFactoryKt.ANDROID_VIEWMODEL_SIGNATURE);
                } else {
                    findMatchingConstructor = SavedStateViewModelFactoryKt.findMatchingConstructor(cls, SavedStateViewModelFactoryKt.VIEWMODEL_SIGNATURE);
                }
                if (findMatchingConstructor == null) {
                    return this.factory.create(cls, mutableCreationExtras);
                }
                if (isAssignableFrom && application != null) {
                    return SavedStateViewModelFactoryKt.newInstance(cls, findMatchingConstructor, application, LifecycleOwnerKt.createSavedStateHandle(mutableCreationExtras));
                }
                return SavedStateViewModelFactoryKt.newInstance(cls, findMatchingConstructor, LifecycleOwnerKt.createSavedStateHandle(mutableCreationExtras));
            }
            if (this.lifecycle != null) {
                return create(cls, str);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.lang.Object, androidx.lifecycle.ViewModelProvider$NewInstanceFactory] */
    public final ViewModel create(Class cls, String str) {
        Constructor findMatchingConstructor;
        ViewModel newInstance;
        Object obj;
        Application application;
        LifecycleRegistry lifecycleRegistry = this.lifecycle;
        if (lifecycleRegistry != null) {
            boolean isAssignableFrom = AndroidViewModel.class.isAssignableFrom(cls);
            if (isAssignableFrom && this.application != null) {
                findMatchingConstructor = SavedStateViewModelFactoryKt.findMatchingConstructor(cls, SavedStateViewModelFactoryKt.ANDROID_VIEWMODEL_SIGNATURE);
            } else {
                findMatchingConstructor = SavedStateViewModelFactoryKt.findMatchingConstructor(cls, SavedStateViewModelFactoryKt.VIEWMODEL_SIGNATURE);
            }
            if (findMatchingConstructor == null) {
                if (this.application != null) {
                    return this.factory.create(cls);
                }
                if (ViewModelProvider$NewInstanceFactory.sInstance == null) {
                    ViewModelProvider$NewInstanceFactory.sInstance = new Object();
                }
                ViewModelProvider$NewInstanceFactory viewModelProvider$NewInstanceFactory = ViewModelProvider$NewInstanceFactory.sInstance;
                Intrinsics.checkNotNull(viewModelProvider$NewInstanceFactory);
                return viewModelProvider$NewInstanceFactory.create(cls);
            }
            SavedStateRegistry savedStateRegistry = this.savedStateRegistry;
            Intrinsics.checkNotNull(savedStateRegistry);
            Bundle bundle = this.defaultArgs;
            Bundle consumeRestoredStateForKey = savedStateRegistry.consumeRestoredStateForKey(str);
            Class[] clsArr = SavedStateHandle.ACCEPTABLE_CLASSES;
            SavedStateHandle createHandle = LifecycleOwnerKt.createHandle(consumeRestoredStateForKey, bundle);
            SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, createHandle);
            savedStateHandleController.attachToLifecycle(savedStateRegistry, lifecycleRegistry);
            Lifecycle$State lifecycle$State = lifecycleRegistry.state;
            if (lifecycle$State != Lifecycle$State.INITIALIZED && lifecycle$State.compareTo(Lifecycle$State.STARTED) < 0) {
                lifecycleRegistry.addObserver(new DefaultLifecycleObserverAdapter(lifecycleRegistry, 1, savedStateRegistry));
            } else {
                savedStateRegistry.runOnNextRecreation();
            }
            if (isAssignableFrom && (application = this.application) != null) {
                newInstance = SavedStateViewModelFactoryKt.newInstance(cls, findMatchingConstructor, application, createHandle);
            } else {
                newInstance = SavedStateViewModelFactoryKt.newInstance(cls, findMatchingConstructor, createHandle);
            }
            synchronized (newInstance.mBagOfTags) {
                try {
                    obj = newInstance.mBagOfTags.get("androidx.lifecycle.savedstate.vm.tag");
                    if (obj == 0) {
                        newInstance.mBagOfTags.put("androidx.lifecycle.savedstate.vm.tag", savedStateHandleController);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (obj != 0) {
                savedStateHandleController = obj;
            }
            if (newInstance.mCleared) {
                ViewModel.closeWithRuntimeException(savedStateHandleController);
            }
            return newInstance;
        }
        throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // androidx.lifecycle.ViewModelProvider$Factory
    public final ViewModel create(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return create(cls, canonicalName);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}
