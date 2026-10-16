package kotlin;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.app.AppCompatDelegateImpl;
import androidx.appcompat.app.AppLocalesStorageHelper$SerialExecutor;
import androidx.appcompat.view.ActionMode;
import androidx.biometric.BiometricFragment;
import androidx.biometric.BiometricPrompt$AuthenticationResult;
import androidx.biometric.BiometricViewModel;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import androidx.core.content.ContextCompat;
import androidx.core.os.BundleKt;
import androidx.core.view.MenuHostHelper;
import androidx.datastore.core.DataStore;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManagerImpl;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.preference.Preference;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;
import com.portal.wg.lite.Application;
import com.portal.wg.lite.R;
import com.portal.wg.lite.activity.SettingsActivity;
import com.portal.wg.lite.config.Config;
import com.portal.wg.lite.config.Peer$$ExternalSyntheticLambda4;
import com.portal.wg.lite.configStore.FileConfigStore;
import com.portal.wg.lite.databinding.ObservableKeyedArrayList;
import com.portal.wg.lite.databinding.ObservableKeyedRecyclerViewAdapter;
import com.portal.wg.lite.fragment.ConfigNamingDialogFragment;
import com.portal.wg.lite.fragment.TunnelListFragment$onViewStateRestored$2;
import com.portal.wg.lite.model.ObservableTunnel;
import com.portal.wg.lite.model.TunnelManager;
import com.portal.wg.lite.util.BiometricAuthenticator$$ExternalSyntheticLambda0;
import com.portal.wg.lite.util.BiometricAuthenticator$Result;
import com.portal.wg.lite.util.ErrorMessages;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CombinedContext$$ExternalSyntheticLambda0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.internal.PlatformImplementations$ReflectThrowable;
import kotlin.internal.jdk7.JDK7PlatformImplementations$ReflectSdkVersion;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ClassBasedDeclarationContainer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.reflect.KClass;
import kotlin.text.MatcherMatchResult;
import kotlinx.coroutines.AbstractCoroutine;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CompletedExceptionally;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.internal.AtomicKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.internal.ScopeCoroutine;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class ResultKt {
    public static final MatcherMatchResult access$findNext(Matcher matcher, int i, String str) {
        if (!matcher.find(i)) {
            return null;
        }
        return new MatcherMatchResult(matcher, str);
    }

    public static void addSuppressed(Throwable th, Throwable exception) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (th != exception) {
            Integer num = JDK7PlatformImplementations$ReflectSdkVersion.sdkVersion;
            if (num != null && num.intValue() < 19) {
                Method method = PlatformImplementations$ReflectThrowable.addSuppressed;
                if (method != null) {
                    method.invoke(th, exception);
                    return;
                }
                return;
            }
            th.addSuppressed(exception);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0021, code lost:
    
        if (r7.equals("glass") == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x002a, code lost:
    
        if (r7.equals("hacker") == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x002d, code lost:
    
        r0 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0035, code lost:
    
        if (r7.equals("amoled") == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0016, code lost:
    
        if (r7.equals("white") == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0019, code lost:
    
        r0 = 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void applyNightMode(String theme) {
        int i;
        Intrinsics.checkNotNullParameter(theme, "theme");
        switch (theme.hashCode()) {
            case -1413862040:
                break;
            case -1224898674:
                break;
            case 98436988:
                break;
            case 113101865:
                break;
            default:
                i = -1;
                break;
        }
        Log.d("PortalWG/Theme", "applyNightMode(" + theme + ") → mode=" + i);
        AppLocalesStorageHelper$SerialExecutor appLocalesStorageHelper$SerialExecutor = AppCompatDelegate.sSerialExecutorForLocalesStorage;
        if (i != -1 && i != 0 && i != 1 && i != 2) {
            Log.d("AppCompatDelegate", "setDefaultNightMode() called with an unknown mode");
            return;
        }
        if (AppCompatDelegate.sDefaultNightMode != i) {
            AppCompatDelegate.sDefaultNightMode = i;
            synchronized (AppCompatDelegate.sActivityDelegatesLock) {
                try {
                    ArraySet arraySet = AppCompatDelegate.sActivityDelegates;
                    arraySet.getClass();
                    ArrayMap.KeyIterator keyIterator = new ArrayMap.KeyIterator(arraySet);
                    while (keyIterator.hasNext()) {
                        AppCompatDelegate appCompatDelegate = (AppCompatDelegate) ((WeakReference) keyIterator.next()).get();
                        if (appCompatDelegate != null) {
                            ((AppCompatDelegateImpl) appCompatDelegate).applyApplicationSpecificConfig(true, true);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void authenticate(int i, final Fragment fragment, final Function1 function1) {
        final BiometricViewModel biometricViewModel;
        BundleKt bundleKt = new BundleKt() { // from class: com.portal.wg.lite.util.BiometricAuthenticator$authenticate$authCallback$1
            @Override // androidx.core.os.BundleKt
            public final void onAuthenticationError(int i2, CharSequence errString) {
                Object obj;
                Intrinsics.checkNotNullParameter(errString, "errString");
                Log.d("AmneziaWG/BiometricAuthenticator", "BiometricAuthentication error: errorCode=" + i2 + ", msg=" + ((Object) errString));
                if (i2 != 1) {
                    if (i2 != 5) {
                        switch (i2) {
                            case 10:
                            case 13:
                                break;
                            case 11:
                            case 12:
                            case 14:
                                break;
                            default:
                                Integer valueOf = Integer.valueOf(i2);
                                String string = fragment.getString(R.string.biometric_auth_error_reason, errString);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                obj = new BiometricAuthenticator$Result.Failure(valueOf, string);
                                break;
                        }
                        Function1.this.invoke(obj);
                    }
                    obj = BiometricAuthenticator$Result.Cancelled.INSTANCE;
                    Function1.this.invoke(obj);
                }
                obj = BiometricAuthenticator$Result.HardwareUnavailableOrDisabled.INSTANCE;
                Function1.this.invoke(obj);
            }

            @Override // androidx.core.os.BundleKt
            public final void onAuthenticationFailed() {
                String string = fragment.getString(R.string.biometric_auth_error);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                Function1.this.invoke(new BiometricAuthenticator$Result.Failure(null, string));
            }

            @Override // androidx.core.os.BundleKt
            public final void onAuthenticationSucceeded(BiometricPrompt$AuthenticationResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                Function1.this.invoke(new BiometricAuthenticator$Result.Success(result.mCryptoObject));
            }
        };
        BiometricAuthenticator$$ExternalSyntheticLambda0 biometricAuthenticator$$ExternalSyntheticLambda0 = new BiometricAuthenticator$$ExternalSyntheticLambda0(0);
        AppCompatActivity activity = fragment.getActivity();
        FragmentManagerImpl childFragmentManager = fragment.getChildFragmentManager();
        if (activity != null) {
            biometricViewModel = (BiometricViewModel) new MenuHostHelper(activity, 8).get(BiometricViewModel.class);
        } else {
            biometricViewModel = null;
        }
        if (biometricViewModel != null) {
            fragment.mLifecycleRegistry.addObserver(new LifecycleObserver(biometricViewModel) { // from class: androidx.biometric.BiometricPrompt$ResetCallbackObserver
                public final WeakReference mViewModelRef;

                {
                    this.mViewModelRef = new WeakReference(biometricViewModel);
                }

                @OnLifecycleEvent(Lifecycle$Event.ON_DESTROY)
                public void resetCallback() {
                    WeakReference weakReference = this.mViewModelRef;
                    if (weakReference.get() != null) {
                        ((BiometricViewModel) weakReference.get()).mClientCallback = null;
                    }
                }
            });
        }
        if (biometricViewModel != null) {
            biometricViewModel.mClientExecutor = biometricAuthenticator$$ExternalSyntheticLambda0;
            biometricViewModel.mClientCallback = bundleKt;
        }
        String string = fragment.getString(i);
        if (!TextUtils.isEmpty(string)) {
            if (BundleKt.isSupportedCombination(33023)) {
                boolean isDeviceCredentialAllowed = BundleKt.isDeviceCredentialAllowed(33023);
                if (TextUtils.isEmpty(null) && !isDeviceCredentialAllowed) {
                    throw new IllegalArgumentException("Negative text must be set and non-empty.");
                }
                if (!TextUtils.isEmpty(null) && isDeviceCredentialAllowed) {
                    throw new IllegalArgumentException("Negative text must not be set if device credential authentication is allowed.");
                }
                Fragment.AnonymousClass7 anonymousClass7 = new Fragment.AnonymousClass7(9, string);
                if (new MenuHostHelper(new FileConfigStore(fragment.requireContext(), 1)).canAuthenticate(33023) == 0) {
                    if (childFragmentManager == null) {
                        Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
                        return;
                    }
                    if (childFragmentManager.isStateSaved()) {
                        Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
                        return;
                    }
                    BiometricFragment biometricFragment = (BiometricFragment) childFragmentManager.findFragmentByTag("androidx.biometric.BiometricFragment");
                    if (biometricFragment == null) {
                        biometricFragment = new BiometricFragment();
                        BackStackRecord backStackRecord = new BackStackRecord(childFragmentManager);
                        backStackRecord.doAddOp(0, biometricFragment, "androidx.biometric.BiometricFragment", 1);
                        backStackRecord.commitInternal(true);
                        childFragmentManager.execPendingActions(true);
                        childFragmentManager.forcePostponedTransactions();
                    }
                    AppCompatActivity activity2 = biometricFragment.getActivity();
                    if (activity2 == null) {
                        Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
                        return;
                    }
                    BiometricViewModel biometricViewModel2 = biometricFragment.mViewModel;
                    biometricViewModel2.mPromptInfo = anonymousClass7;
                    biometricViewModel2.mCryptoObject = null;
                    if (biometricFragment.isManagingDeviceCredentialButton()) {
                        biometricFragment.mViewModel.mNegativeButtonTextOverride = biometricFragment.getString(R.string.confirm_device_credential_password);
                    } else {
                        biometricFragment.mViewModel.mNegativeButtonTextOverride = null;
                    }
                    if (biometricFragment.isManagingDeviceCredentialButton() && new MenuHostHelper(new FileConfigStore(activity2, 1)).canAuthenticate(255) != 0) {
                        biometricFragment.mViewModel.mIsAwaitingResult = true;
                        biometricFragment.launchConfirmCredentialActivity();
                        return;
                    } else if (biometricFragment.mViewModel.mIsDelayingPrompt) {
                        biometricFragment.mHandler.postDelayed(new BiometricFragment.StopDelayingPromptRunnable(biometricFragment), 600L);
                        return;
                    } else {
                        biometricFragment.showPromptForAuthentication();
                        return;
                    }
                }
                function1.invoke(BiometricAuthenticator$Result.HardwareUnavailableOrDisabled.INSTANCE);
                return;
            }
            throw new IllegalArgumentException("Authenticator combination is unsupported on API " + Build.VERSION.SDK_INT + ": BIOMETRIC_WEAK | DEVICE_CREDENTIAL");
        }
        throw new IllegalArgumentException("Title must be set and non-empty.");
    }

    public static void checkRangeIndexes$kotlin_stdlib(int i, int i2, int i3) {
        if (i >= 0 && i2 <= i3) {
            if (i <= i2) {
                return;
            }
            throw new IllegalArgumentException("fromIndex: " + i + " > toIndex: " + i2);
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i + ", toIndex: " + i2 + ", size: " + i3);
    }

    public static final void closeFinally(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                addSuppressed(th, th2);
            }
        }
    }

    public static int coerceIn(int i, int i2) {
        if (i2 >= 0) {
            if (i < 0) {
                return 0;
            }
            if (i > i2) {
                return i2;
            }
            return i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i2 + " is less than minimum 0.");
    }

    public static final void copyTextView(View view) {
        Pair pair;
        Intrinsics.checkNotNullParameter(view, "view");
        if (view instanceof TextInputEditText) {
            TextInputEditText textInputEditText = (TextInputEditText) view;
            pair = new Pair(textInputEditText.getEditableText(), textInputEditText.getHint());
        } else if (view instanceof TextView) {
            TextView textView = (TextView) view;
            pair = new Pair(textView.getText(), textView.getContentDescription());
        } else {
            return;
        }
        Object obj = pair.first;
        if (obj != null) {
            CharSequence charSequence = (CharSequence) obj;
            if (charSequence.length() != 0) {
                TextView textView2 = (TextView) view;
                Context context = textView2.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ClipboardManager clipboardManager = (ClipboardManager) ContextCompat.Api23Impl.getSystemService(context, ClipboardManager.class);
                if (clipboardManager != null) {
                    Object obj2 = pair.second;
                    clipboardManager.setPrimaryClip(ClipData.newPlainText((CharSequence) obj2, charSequence));
                    if (Build.VERSION.SDK_INT < 33) {
                        Snackbar.make(view, textView2.getContext().getString(R.string.copied_to_clipboard, obj2), 0).show();
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Continuation createCoroutineUnintercepted(final Function2 function2, final AbstractCoroutine abstractCoroutine, final AbstractCoroutine abstractCoroutine2) {
        Intrinsics.checkNotNullParameter(function2, "<this>");
        if (function2 instanceof BaseContinuationImpl) {
            return ((BaseContinuationImpl) function2).create(abstractCoroutine, abstractCoroutine2);
        }
        final CoroutineContext coroutineContext = abstractCoroutine2.context;
        if (coroutineContext == EmptyCoroutineContext.INSTANCE) {
            return new BaseContinuationImpl(abstractCoroutine2, abstractCoroutine) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$3
                public final /* synthetic */ AbstractCoroutine $receiver$inlined;
                public int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(abstractCoroutine2);
                    this.$receiver$inlined = abstractCoroutine;
                    if (abstractCoroutine2.context == EmptyCoroutineContext.INSTANCE) {
                    } else {
                        throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
                    }
                }

                @Override // kotlin.coroutines.Continuation
                public final CoroutineContext getContext() {
                    return EmptyCoroutineContext.INSTANCE;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    int i = this.label;
                    if (i != 0) {
                        if (i == 1) {
                            this.label = 2;
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        throw new IllegalStateException("This coroutine had already completed");
                    }
                    this.label = 1;
                    ResultKt.throwOnFailure(obj);
                    Function2 function22 = Function2.this;
                    Intrinsics.checkNotNull(function22, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                    TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, function22);
                    return function22.invoke(this.$receiver$inlined, this);
                }
            };
        }
        return new ContinuationImpl(abstractCoroutine2, coroutineContext) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$4
            public int label;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        this.label = 2;
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    throw new IllegalStateException("This coroutine had already completed");
                }
                this.label = 1;
                ResultKt.throwOnFailure(obj);
                Function2 function22 = function2;
                Intrinsics.checkNotNull(function22, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, function22);
                return function22.invoke(abstractCoroutine, this);
            }
        };
    }

    public static final Result.Failure createFailure(Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        return new Result.Failure(exception);
    }

    public static final boolean equals(char c, char c2, boolean z) {
        if (c == c2) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c);
        char upperCase2 = Character.toUpperCase(c2);
        if (upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2)) {
            return true;
        }
        return false;
    }

    public static boolean extractLibrary(Context context, String str, File file) {
        HashSet hashSet = new HashSet();
        if (context.getApplicationInfo().sourceDir != null) {
            hashSet.add(context.getApplicationInfo().sourceDir);
        }
        if (context.getApplicationInfo().splitSourceDirs != null) {
            hashSet.addAll(Arrays.asList(context.getApplicationInfo().splitSourceDirs));
        }
        for (String str2 : Build.SUPPORTED_ABIS) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ZipFile zipFile = new ZipFile(new File((String) it.next()), 1);
                try {
                    String mapLibraryName = System.mapLibraryName(str);
                    StringBuilder sb = new StringBuilder();
                    sb.append("lib");
                    char c = File.separatorChar;
                    sb.append(c);
                    sb.append(str2);
                    sb.append(c);
                    sb.append(mapLibraryName);
                    String sb2 = sb.toString();
                    ZipEntry entry = zipFile.getEntry(sb2);
                    if (entry == null) {
                        zipFile.close();
                    } else {
                        Log.d("AmneziaWG/SharedLibraryLoader", "Extracting apk:/" + sb2 + " to " + file.getAbsolutePath());
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            InputStream inputStream = zipFile.getInputStream(entry);
                            try {
                                byte[] bArr = new byte[32768];
                                while (true) {
                                    int read = inputStream.read(bArr);
                                    if (read != -1) {
                                        fileOutputStream.write(bArr, 0, read);
                                    } else {
                                        fileOutputStream.getFD().sync();
                                        inputStream.close();
                                        fileOutputStream.close();
                                        zipFile.close();
                                        return true;
                                    }
                                }
                            } finally {
                            }
                        } catch (Throwable th) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        zipFile.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            }
        }
        return false;
    }

    public static Application get() {
        WeakReference weakReference = Application.weakSelf;
        if (weakReference != null) {
            Object obj = weakReference.get();
            Intrinsics.checkNotNull(obj);
            return (Application) obj;
        }
        Intrinsics.throwUninitializedPropertyAccessException("weakSelf");
        throw null;
    }

    public static final SettingsActivity getActivity(Preference preference) {
        SettingsActivity settingsActivity;
        Context context = preference.mContext;
        if (context instanceof SettingsActivity) {
            settingsActivity = (SettingsActivity) context;
        } else {
            settingsActivity = null;
        }
        if (settingsActivity != null) {
            return settingsActivity;
        }
        throw new IllegalStateException("Failed to resolve SettingsActivity");
    }

    public static int getActivityThemeRes(AppCompatActivity appCompatActivity) {
        int i;
        String str;
        String theme = getTheme(appCompatActivity);
        int hashCode = theme.hashCode();
        if (hashCode != -1413862040) {
            if (hashCode != -1224898674) {
                if (hashCode == 98436988 && theme.equals("glass")) {
                    i = R.style.AmneziaWgTheme_Glass;
                }
                i = 0;
            } else {
                if (theme.equals("hacker")) {
                    i = R.style.AmneziaWgTheme_Hacker;
                }
                i = 0;
            }
        } else {
            if (theme.equals("amoled")) {
                i = R.style.AmneziaWgTheme_AMOLED;
            }
            i = 0;
        }
        if (i != 0) {
            str = theme;
        } else {
            str = "default";
        }
        Log.d("PortalWG/Theme", "getActivityThemeRes() theme=" + theme + " res=" + str);
        return i;
    }

    public static final ContextScope getApplicationScope(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        String str = Application.USER_AGENT;
        return get().coroutineScope;
    }

    public static Object getBackend(Continuation continuation) {
        return get().futureBackend.awaitInternal(continuation);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x001b. Please report as an issue. */
    public static final Class getJavaObjectType(KClass kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        Class jClass = ((ClassBasedDeclarationContainer) kClass).getJClass();
        if (jClass.isPrimitive()) {
            String name = jClass.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return jClass;
    }

    public static DataStore getPreferencesDataStore() {
        Fragment.AnonymousClass7 anonymousClass7 = get().preferencesDataStore;
        if (anonymousClass7 != null) {
            return anonymousClass7;
        }
        Intrinsics.throwUninitializedPropertyAccessException("preferencesDataStore");
        throw null;
    }

    public static String getTheme(Context context) {
        String str = "amoled";
        String string = context.getSharedPreferences("portal_theme_prefs", 0).getString("app_theme", "amoled");
        if (string != null) {
            str = string;
        }
        Log.d("PortalWG/Theme", "getTheme() = ".concat(str));
        return str;
    }

    public static TunnelManager getTunnelManager() {
        TunnelManager tunnelManager = get().tunnelManager;
        if (tunnelManager != null) {
            return tunnelManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tunnelManager");
        throw null;
    }

    public static void importTunnel(FragmentManagerImpl fragmentManagerImpl, String configText, Function1 function1) {
        Intrinsics.checkNotNullParameter(configText, "configText");
        try {
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            byte[] bytes = configText.getBytes(UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            Config.parse(new ByteArrayInputStream(bytes));
            Bundle bundle = new Bundle();
            bundle.putString("config_text", configText);
            ConfigNamingDialogFragment configNamingDialogFragment = new ConfigNamingDialogFragment();
            configNamingDialogFragment.setArguments(bundle);
            configNamingDialogFragment.show(fragmentManagerImpl, null);
        } catch (Throwable th) {
            onTunnelImportFinished(EmptyList.INSTANCE, listOf(th), function1);
        }
    }

    public static Continuation intercepted(Continuation continuation) {
        ContinuationImpl continuationImpl;
        Continuation continuation2;
        Intrinsics.checkNotNullParameter(continuation, "<this>");
        if (continuation instanceof ContinuationImpl) {
            continuationImpl = (ContinuationImpl) continuation;
        } else {
            continuationImpl = null;
        }
        if (continuationImpl != null && (continuation = continuationImpl.intercepted) == null) {
            ContinuationInterceptor continuationInterceptor = (ContinuationInterceptor) continuationImpl.getContext().get(ContinuationInterceptor.Key.$$INSTANCE);
            if (continuationInterceptor != null) {
                continuation2 = new DispatchedContinuation((CoroutineDispatcher) continuationInterceptor, continuationImpl);
            } else {
                continuation2 = continuationImpl;
            }
            continuationImpl.intercepted = continuation2;
            return continuation2;
        }
        return continuation;
    }

    public static List listOf(Object obj) {
        List singletonList = Collections.singletonList(obj);
        Intrinsics.checkNotNullExpressionValue(singletonList, "singletonList(...)");
        return singletonList;
    }

    public static CoroutineContext minusKey(CoroutineContext.Element element, CoroutineContext.Key key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (Intrinsics.areEqual(element.getKey(), key)) {
            return EmptyCoroutineContext.INSTANCE;
        }
        return element;
    }

    public static final int nextInt(IntRange intRange) {
        Random.Default r0 = Random.Default;
        int i = intRange.first;
        if (!intRange.isEmpty()) {
            int i2 = intRange.last;
            if (i2 < Integer.MAX_VALUE) {
                return Random.defaultRandom.nextInt(i, i2 + 1);
            }
            if (i > Integer.MIN_VALUE) {
                return Random.defaultRandom.nextInt(i - 1, i2) + 1;
            }
            return Random.defaultRandom.nextInt();
        }
        throw new IllegalArgumentException("Cannot get random in empty range: " + intRange);
    }

    public static void onTunnelImportFinished(List list, Collection collection, Function1 function1) {
        String str = Application.USER_AGENT;
        Context applicationContext = get().getApplicationContext();
        Iterator it = collection.iterator();
        String str2 = "";
        while (it.hasNext()) {
            Throwable th = (Throwable) it.next();
            String string = applicationContext.getString(R.string.import_error, ErrorMessages.get(th));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Log.e("AmneziaWG/TunnelImporter", string, th);
            str2 = string;
        }
        if (list.size() == 1 && collection.isEmpty()) {
            str2 = applicationContext.getString(R.string.import_success, ((ObservableTunnel) list.get(0)).name);
            Intrinsics.checkNotNullExpressionValue(str2, "getString(...)");
        } else if (!list.isEmpty() || collection.size() != 1) {
            if (collection.isEmpty()) {
                str2 = applicationContext.getResources().getQuantityString(R.plurals.import_total_success, list.size(), Integer.valueOf(list.size()));
                Intrinsics.checkNotNullExpressionValue(str2, "getQuantityString(...)");
            } else if (!collection.isEmpty()) {
                str2 = applicationContext.getResources().getQuantityString(R.plurals.import_partial_success, collection.size() + list.size(), Integer.valueOf(list.size()), Integer.valueOf(collection.size() + list.size()));
                Intrinsics.checkNotNullExpressionValue(str2, "getQuantityString(...)");
            }
        }
        function1.invoke(str2);
    }

    public static CoroutineContext plus(CoroutineContext.Element element, CoroutineContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context == EmptyCoroutineContext.INSTANCE) {
            return element;
        }
        return (CoroutineContext) context.fold(element, new CombinedContext$$ExternalSyntheticLambda0(1));
    }

    public static final String readText(BufferedReader bufferedReader) {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        int read = bufferedReader.read(cArr);
        while (read >= 0) {
            stringWriter.write(cArr, 0, read);
            read = bufferedReader.read(cArr);
        }
        String stringWriter2 = stringWriter.toString();
        Intrinsics.checkNotNullExpressionValue(stringWriter2, "toString(...)");
        return stringWriter2;
    }

    public static void saveTheme(Context context, String theme) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        Log.d("PortalWG/Theme", "saveTheme(" + theme + ") — writing to SharedPreferences");
        context.getSharedPreferences("portal_theme_prefs", 0).edit().putString("app_theme", theme).commit();
        Log.d("PortalWG/Theme", "saveTheme(" + theme + ") — done");
    }

    public static final void setFilter(TextView view, InputFilter inputFilter) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setFilters(new InputFilter[]{inputFilter});
    }

    public static final void setItems(RecyclerView view, ObservableKeyedArrayList observableKeyedArrayList, int i, ObservableKeyedArrayList observableKeyedArrayList2, int i2, TunnelListFragment$onViewStateRestored$2 tunnelListFragment$onViewStateRestored$2) {
        ObservableKeyedRecyclerViewAdapter observableKeyedRecyclerViewAdapter;
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.mLayout == null) {
            view.getContext();
            view.setLayoutManager(new LinearLayoutManager(1));
        }
        if (observableKeyedArrayList != observableKeyedArrayList2 || i != i2) {
            ActionMode actionMode = view.mAdapter;
            if (actionMode instanceof ObservableKeyedRecyclerViewAdapter) {
                observableKeyedRecyclerViewAdapter = (ObservableKeyedRecyclerViewAdapter) actionMode;
            } else {
                observableKeyedRecyclerViewAdapter = null;
            }
            if (observableKeyedRecyclerViewAdapter != null && observableKeyedArrayList != null && i != i2) {
                observableKeyedRecyclerViewAdapter.setList(null);
                observableKeyedRecyclerViewAdapter = null;
            }
            if (observableKeyedArrayList2 != null && i2 != 0) {
                if (observableKeyedRecyclerViewAdapter == null) {
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    observableKeyedRecyclerViewAdapter = new ObservableKeyedRecyclerViewAdapter(context, i2, observableKeyedArrayList2);
                    view.setAdapter(observableKeyedRecyclerViewAdapter);
                }
                if (tunnelListFragment$onViewStateRestored$2 == null) {
                    tunnelListFragment$onViewStateRestored$2 = null;
                }
                observableKeyedRecyclerViewAdapter.rowConfigurationHandler = tunnelListFragment$onViewStateRestored$2;
                observableKeyedRecyclerViewAdapter.setList(observableKeyedArrayList2);
            }
        }
    }

    public static final void setOptionalText(TextView view, Optional optional) {
        Optional map;
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        String str2 = "";
        if (optional != null && (map = optional.map(new Peer$$ExternalSyntheticLambda4(2))) != null && (str = (String) map.orElse("")) != null) {
            str2 = str;
        }
        view.setText(str2);
    }

    public static void startCoroutineCancellable$default(Function2 function2, AbstractCoroutine abstractCoroutine, AbstractCoroutine abstractCoroutine2) {
        try {
            AtomicKt.resumeCancellableWith(Unit.INSTANCE, intercepted(createCoroutineUnintercepted(function2, abstractCoroutine, abstractCoroutine2)));
        } catch (Throwable th) {
            abstractCoroutine2.resumeWith(createFailure(th));
            throw th;
        }
    }

    public static final Object startUndispatchedOrReturn(ScopeCoroutine scopeCoroutine, ScopeCoroutine scopeCoroutine2, Function2 function2) {
        Object completedExceptionally;
        Object makeCompletingOnce$kotlinx_coroutines_core;
        try {
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, function2);
            completedExceptionally = function2.invoke(scopeCoroutine2, scopeCoroutine);
        } catch (Throwable th) {
            completedExceptionally = new CompletedExceptionally(th, false);
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (completedExceptionally != coroutineSingletons && (makeCompletingOnce$kotlinx_coroutines_core = scopeCoroutine.makeCompletingOnce$kotlinx_coroutines_core(completedExceptionally)) != AwaitKt.COMPLETING_WAITING_CHILDREN) {
            if (!(makeCompletingOnce$kotlinx_coroutines_core instanceof CompletedExceptionally)) {
                return AwaitKt.unboxState(makeCompletingOnce$kotlinx_coroutines_core);
            }
            throw ((CompletedExceptionally) makeCompletingOnce$kotlinx_coroutines_core).cause;
        }
        return coroutineSingletons;
    }

    public static final void throwOnFailure(Object obj) {
        if (!(obj instanceof Result.Failure)) {
        } else {
            throw ((Result.Failure) obj).exception;
        }
    }
}
