package androidx.core.view;

import android.animation.ValueAnimator;
import android.app.KeyguardManager;
import android.content.ClipDescription;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.hardware.biometrics.BiometricManager;
import android.hardware.fingerprint.FingerprintManager;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.activity.result.ActivityResultRegistry$2;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.appcompat.widget.AppCompatTextHelper;
import androidx.biometric.BiometricManager$Api29Impl;
import androidx.biometric.BiometricManager$Api30Impl;
import androidx.biometric.BiometricViewModel;
import androidx.biometric.KeyguardUtils$Api23Impl;
import androidx.biometric.PackageUtils$Api23Impl;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.hardware.fingerprint.FingerprintManagerCompat$Api23Impl;
import androidx.core.os.BundleKt;
import androidx.core.view.ViewCompat;
import androidx.core.view.inputmethod.InputConnectionCompat$$ExternalSyntheticLambda0;
import androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl;
import androidx.datastore.preferences.core.Preferences$Key;
import androidx.fragment.app.FragmentManager$1;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.SavedStateHandleSupport$DEFAULT_ARGS_KEY$1;
import androidx.lifecycle.SavedStateViewModelFactory;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider$Factory;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.MutableCreationExtras;
import androidx.recyclerview.widget.ChildHelper$Bucket;
import androidx.recyclerview.widget.RecyclerView;
import androidx.savedstate.SavedStateRegistry;
import androidx.transition.Transition;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.motion.MaterialBackHandler;
import com.google.zxing.FormatException;
import com.google.zxing.client.android.BeepManager;
import com.google.zxing.common.BitArray;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.oned.rss.expanded.decoders.DecodedChar;
import com.google.zxing.oned.rss.expanded.decoders.DecodedInformation;
import com.google.zxing.oned.rss.expanded.decoders.DecodedNumeric;
import com.google.zxing.oned.rss.expanded.decoders.FieldParser;
import com.google.zxing.qrcode.decoder.Version;
import com.journeyapps.barcodescanner.ScanContract;
import com.portal.wg.lite.Application$onCreate$4;
import com.portal.wg.lite.R;
import com.portal.wg.lite.activity.LogViewerActivity$saveLog$2;
import com.portal.wg.lite.configStore.FileConfigStore;
import com.portal.wg.lite.crypto.KeyPair;
import com.portal.wg.lite.databinding.TunnelListFragmentBinding;
import com.portal.wg.lite.fragment.TunnelListFragment;
import com.portal.wg.lite.util.DownloadsFileSaver$DownloadsFile;
import com.portal.wg.lite.util.DownloadsFileSaver$save$2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__CollectKt$launchIn$1;
import kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class MenuHostHelper implements InputContentInfoCompat$InputContentInfoCompatImpl, ExtendedFloatingActionButton.Size, ActionMode.Callback, Flow {
    public static MenuHostHelper sInstance;
    public final /* synthetic */ int $r8$classId;
    public Object mMenuProviders;
    public Object mOnInvalidateMenuCallback;
    public Object mProviderToLifecycleContainers;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class LifecycleContainer {
        public final LifecycleRegistry mLifecycle;
        public MenuHostHelper$$ExternalSyntheticLambda0 mObserver;

        public LifecycleContainer(LifecycleRegistry lifecycleRegistry, MenuHostHelper$$ExternalSyntheticLambda0 menuHostHelper$$ExternalSyntheticLambda0) {
            this.mLifecycle = lifecycleRegistry;
            this.mObserver = menuHostHelper$$ExternalSyntheticLambda0;
            lifecycleRegistry.addObserver(menuHostHelper$$ExternalSyntheticLambda0);
        }
    }

    public /* synthetic */ MenuHostHelper(int i, Object obj, Object obj2, Object obj3) {
        this.$r8$classId = i;
        this.mOnInvalidateMenuCallback = obj;
        this.mMenuProviders = obj2;
        this.mProviderToLifecycleContainers = obj3;
    }

    public static int extractNumericValueFromBitArray(int i, int i2, BitArray bitArray) {
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            if (bitArray.get(i + i4)) {
                i3 |= 1 << ((i2 - i4) - 1);
            }
        }
        return i3;
    }

    public static MenuHostHelper obtainStyledAttributes(Context context, AttributeSet attributeSet, int[] iArr) {
        return new MenuHostHelper(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public void addState(int[] iArr, ValueAnimator valueAnimator) {
        Object obj = new Object();
        valueAnimator.addListener((Transition.AnonymousClass3) this.mProviderToLifecycleContainers);
        ((ArrayList) this.mOnInvalidateMenuCallback).add(obj);
    }

    public void addView(View view, int i, boolean z) {
        int offset;
        RecyclerView recyclerView = RecyclerView.this;
        if (i < 0) {
            offset = recyclerView.getChildCount();
        } else {
            offset = getOffset(i);
        }
        ((ChildHelper$Bucket) this.mMenuProviders).insert(offset, z);
        if (z) {
            hideViewInternal(view);
        }
        recyclerView.addView(view, offset);
        RecyclerView.getChildViewHolderInt(view);
    }

    public void animateFab(final FloatingActionButton floatingActionButton, final boolean z) {
        int i;
        if (floatingActionButton == null) {
            return;
        }
        Context context = ((TunnelListFragment) this.mProviderToLifecycleContainers).getContext();
        if (z) {
            i = R.anim.scale_up;
        } else {
            i = R.anim.scale_down;
        }
        Animation loadAnimation = AnimationUtils.loadAnimation(context, i);
        loadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.portal.wg.lite.fragment.TunnelListFragment$ActionModeListener$animateFab$1
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                if (!z) {
                    floatingActionButton.setVisibility(8);
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
                if (z) {
                    floatingActionButton.setVisibility(0);
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }
        });
        floatingActionButton.startAnimation(loadAnimation);
    }

    public void attachViewToParent(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int offset;
        RecyclerView recyclerView = RecyclerView.this;
        if (i < 0) {
            offset = recyclerView.getChildCount();
        } else {
            offset = getOffset(i);
        }
        ((ChildHelper$Bucket) this.mMenuProviders).insert(offset, z);
        if (z) {
            hideViewInternal(view);
        }
        RecyclerView.ViewHolder childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            if (!childViewHolderInt.isTmpDetached() && !childViewHolderInt.shouldIgnore()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + childViewHolderInt + recyclerView.exceptionLabel());
            }
            childViewHolderInt.mFlags &= -257;
        }
        RecyclerView.access$000(recyclerView, view, offset, layoutParams);
    }

    public int canAuthenticate(int i) {
        boolean isDeviceSecure;
        boolean isDeviceSecure2;
        FileConfigStore fileConfigStore = (FileConfigStore) this.mOnInvalidateMenuCallback;
        int i2 = Build.VERSION.SDK_INT;
        boolean z = true;
        if (i2 >= 30) {
            BiometricManager biometricManager = (BiometricManager) this.mMenuProviders;
            if (biometricManager == null) {
                Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                return 1;
            }
            return BiometricManager$Api30Impl.canAuthenticate(biometricManager, i);
        }
        if (!BundleKt.isSupportedCombination(i)) {
            return -2;
        }
        if (i != 0) {
            Context context = fileConfigStore.context;
            if (KeyguardUtils$Api23Impl.getKeyguardManager(context) != null) {
                if (BundleKt.isDeviceCredentialAllowed(i)) {
                    KeyguardManager keyguardManager = KeyguardUtils$Api23Impl.getKeyguardManager(context);
                    if (keyguardManager == null) {
                        isDeviceSecure2 = false;
                    } else {
                        isDeviceSecure2 = KeyguardUtils$Api23Impl.isDeviceSecure(keyguardManager);
                    }
                    if (isDeviceSecure2) {
                        return 0;
                    }
                    return 11;
                }
                if (i2 == 29) {
                    BiometricManager biometricManager2 = (BiometricManager) this.mMenuProviders;
                    if (biometricManager2 == null) {
                        Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                        return 1;
                    }
                    return BiometricManager$Api29Impl.canAuthenticate(biometricManager2);
                }
                if (i2 == 28) {
                    if (context == null || context.getPackageManager() == null || !PackageUtils$Api23Impl.hasSystemFeatureFingerprint(context.getPackageManager())) {
                        z = false;
                    }
                    if (z) {
                        KeyguardManager keyguardManager2 = KeyguardUtils$Api23Impl.getKeyguardManager(fileConfigStore.context);
                        if (keyguardManager2 == null) {
                            isDeviceSecure = false;
                        } else {
                            isDeviceSecure = KeyguardUtils$Api23Impl.isDeviceSecure(keyguardManager2);
                        }
                        if (!isDeviceSecure) {
                            return canAuthenticateWithFingerprint();
                        }
                        if (canAuthenticateWithFingerprint() == 0) {
                            return 0;
                        }
                        return -1;
                    }
                    return 12;
                }
                return canAuthenticateWithFingerprint();
            }
            return 12;
        }
        return 12;
    }

    public int canAuthenticateWithFingerprint() {
        FileConfigStore fileConfigStore = (FileConfigStore) this.mProviderToLifecycleContainers;
        if (fileConfigStore == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        }
        Context context = fileConfigStore.context;
        FingerprintManager fingerprintManagerOrNull = FingerprintManagerCompat$Api23Impl.getFingerprintManagerOrNull(context);
        if (fingerprintManagerOrNull != null && FingerprintManagerCompat$Api23Impl.isHardwareDetected(fingerprintManagerOrNull)) {
            FingerprintManager fingerprintManagerOrNull2 = FingerprintManagerCompat$Api23Impl.getFingerprintManagerOrNull(context);
            if (fingerprintManagerOrNull2 != null && FingerprintManagerCompat$Api23Impl.hasEnrolledFingerprints(fingerprintManagerOrNull2)) {
                return 0;
            }
            return 11;
        }
        return 12;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 16:
                Object collect = ((Flow) this.mOnInvalidateMenuCallback).collect(new FlowKt__LimitKt$dropWhile$1$1(flowCollector, (Preferences$Key) this.mMenuProviders, (String) this.mProviderToLifecycleContainers, 1), continuation);
                if (collect != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    return Unit.INSTANCE;
                }
                return collect;
            default:
                Object collect2 = ((Flow) this.mOnInvalidateMenuCallback).collect(new FlowKt__LimitKt$dropWhile$1$1(flowCollector, (Preferences$Key) this.mMenuProviders, (Set) this.mProviderToLifecycleContainers, 2), continuation);
                if (collect2 != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    return Unit.INSTANCE;
                }
                return collect2;
        }
    }

    public String decodeAllCodes(StringBuilder sb, int i) {
        String str;
        String str2 = null;
        while (true) {
            DecodedInformation decodeGeneralPurposeField = decodeGeneralPurposeField(str2, i);
            String parseFieldsInGeneralPurpose = FieldParser.parseFieldsInGeneralPurpose(decodeGeneralPurposeField.newString);
            if (parseFieldsInGeneralPurpose != null) {
                sb.append(parseFieldsInGeneralPurpose);
            }
            if (decodeGeneralPurposeField.remaining) {
                str = String.valueOf(decodeGeneralPurposeField.remainingValue);
            } else {
                str = null;
            }
            int i2 = decodeGeneralPurposeField.newPosition;
            if (i != i2) {
                i = i2;
                str2 = str;
            } else {
                return sb.toString();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:151:0x0211, code lost:
    
        if (r6 <= r2.size) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0214, code lost:
    
        if (r5 >= r6) goto L241;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x021a, code lost:
    
        if (r2.get(r5) == false) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0238, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x023b, code lost:
    
        r3.count += 3;
        r3.dataCodewords = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0246, code lost:
    
        r5 = new com.google.zxing.client.android.BeepManager((java.lang.Object) null, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0222, code lost:
    
        if (isAlphaTo646ToAlphaLatch(r3.count) == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0224, code lost:
    
        r5 = r3.count;
        r6 = r5 + 5;
        r7 = r2.size;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x022a, code lost:
    
        if (r6 >= r7) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x022c, code lost:
    
        r3.count = r5 + 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0235, code lost:
    
        r3.dataCodewords = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0232, code lost:
    
        r3.count = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x02d5, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02fa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0330 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DecodedInformation decodeGeneralPurposeField(String str, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        BeepManager beepManager;
        boolean z4;
        boolean z5;
        DecodedNumeric decodedNumeric;
        boolean z6;
        boolean z7;
        DecodedInformation decodedInformation;
        boolean z8;
        boolean z9;
        int extractNumericValueFromBitArray;
        int extractNumericValueFromBitArray2;
        int extractNumericValueFromBitArray3;
        char c;
        DecodedChar decodedChar;
        int i2;
        DecodedInformation decodedInformation2;
        int i3;
        int extractNumericValueFromBitArray4;
        int extractNumericValueFromBitArray5;
        char c2;
        DecodedChar decodedChar2;
        DecodedChar decodedChar3;
        BitArray bitArray = (BitArray) this.mOnInvalidateMenuCallback;
        Version.ECB ecb = (Version.ECB) this.mMenuProviders;
        StringBuilder sb = (StringBuilder) this.mProviderToLifecycleContainers;
        sb.setLength(0);
        if (str != null) {
            sb.append(str);
        }
        ecb.count = i;
        do {
            int i4 = ecb.count;
            int i5 = ecb.dataCodewords;
            if (i5 == 2) {
                while (true) {
                    int i6 = ecb.count;
                    int i7 = i6 + 5;
                    i3 = bitArray.size;
                    if (i7 <= i3 && (((extractNumericValueFromBitArray4 = extractNumericValueFromBitArray(i6, 5, bitArray)) >= 5 && extractNumericValueFromBitArray4 < 16) || (i6 + 6 <= i3 && (extractNumericValueFromBitArray5 = extractNumericValueFromBitArray(i6, 6, bitArray)) >= 16 && extractNumericValueFromBitArray5 < 63))) {
                        int i8 = ecb.count;
                        int extractNumericValueFromBitArray6 = extractNumericValueFromBitArray(i8, 5, bitArray);
                        if (extractNumericValueFromBitArray6 == 15) {
                            decodedChar3 = new DecodedChar('$', i8 + 5);
                        } else {
                            if (extractNumericValueFromBitArray6 >= 5 && extractNumericValueFromBitArray6 < 15) {
                                decodedChar2 = new DecodedChar((char) (extractNumericValueFromBitArray6 + 43), i8 + 5);
                            } else {
                                int extractNumericValueFromBitArray7 = extractNumericValueFromBitArray(i8, 6, bitArray);
                                if (extractNumericValueFromBitArray7 >= 32 && extractNumericValueFromBitArray7 < 58) {
                                    decodedChar2 = new DecodedChar((char) (extractNumericValueFromBitArray7 + 33), i8 + 6);
                                } else {
                                    switch (extractNumericValueFromBitArray7) {
                                        case 58:
                                            c2 = '*';
                                            break;
                                        case 59:
                                            c2 = ',';
                                            break;
                                        case 60:
                                            c2 = '-';
                                            break;
                                        case 61:
                                            c2 = '.';
                                            break;
                                        case 62:
                                            c2 = '/';
                                            break;
                                        default:
                                            throw new IllegalStateException("Decoding invalid alphanumeric value: ".concat(String.valueOf(extractNumericValueFromBitArray7)));
                                    }
                                    decodedChar2 = new DecodedChar(c2, i8 + 6);
                                }
                            }
                            decodedChar3 = decodedChar2;
                        }
                        int i9 = decodedChar3.newPosition;
                        ecb.count = i9;
                        char c3 = decodedChar3.value;
                        if (c3 == '$') {
                            beepManager = new BeepManager((Object) new DecodedInformation(sb.toString(), i9), true);
                        } else {
                            sb.append(c3);
                        }
                    }
                }
                int i10 = ecb.count;
                int i11 = i10 + 3;
                if (i11 <= bitArray.size) {
                    while (i10 < i11) {
                        if (!bitArray.get(i10)) {
                            i10++;
                        }
                    }
                    ecb.count += 3;
                    ecb.dataCodewords = 1;
                    beepManager = new BeepManager((Object) null, false);
                    z9 = beepManager.beepEnabled;
                }
                if (isAlphaTo646ToAlphaLatch(ecb.count)) {
                    int i12 = ecb.count;
                    if (i12 + 5 < i3) {
                        ecb.count = i12 + 5;
                    } else {
                        ecb.count = i3;
                    }
                    ecb.dataCodewords = 3;
                }
                beepManager = new BeepManager((Object) null, false);
                z9 = beepManager.beepEnabled;
            } else if (i5 == 3) {
                while (true) {
                    int i13 = ecb.count;
                    int i14 = i13 + 5;
                    int i15 = bitArray.size;
                    if (i14 <= i15 && (((extractNumericValueFromBitArray = extractNumericValueFromBitArray(i13, 5, bitArray)) >= 5 && extractNumericValueFromBitArray < 16) || (i13 + 7 <= i15 && (((extractNumericValueFromBitArray2 = extractNumericValueFromBitArray(i13, 7, bitArray)) >= 64 && extractNumericValueFromBitArray2 < 116) || (i13 + 8 <= i15 && (extractNumericValueFromBitArray3 = extractNumericValueFromBitArray(i13, 8, bitArray)) >= 232 && extractNumericValueFromBitArray3 < 253))))) {
                        int i16 = ecb.count;
                        int extractNumericValueFromBitArray8 = extractNumericValueFromBitArray(i16, 5, bitArray);
                        if (extractNumericValueFromBitArray8 == 15) {
                            decodedChar = new DecodedChar('$', i16 + 5);
                        } else if (extractNumericValueFromBitArray8 >= 5 && extractNumericValueFromBitArray8 < 15) {
                            decodedChar = new DecodedChar((char) (extractNumericValueFromBitArray8 + 43), i16 + 5);
                        } else {
                            int extractNumericValueFromBitArray9 = extractNumericValueFromBitArray(i16, 7, bitArray);
                            if (extractNumericValueFromBitArray9 >= 64 && extractNumericValueFromBitArray9 < 90) {
                                decodedChar = new DecodedChar((char) (extractNumericValueFromBitArray9 + 1), i16 + 7);
                            } else if (extractNumericValueFromBitArray9 >= 90 && extractNumericValueFromBitArray9 < 116) {
                                decodedChar = new DecodedChar((char) (extractNumericValueFromBitArray9 + 7), i16 + 7);
                            } else {
                                switch (extractNumericValueFromBitArray(i16, 8, bitArray)) {
                                    case 232:
                                        c = '!';
                                        break;
                                    case 233:
                                        c = '\"';
                                        break;
                                    case 234:
                                        c = '%';
                                        break;
                                    case 235:
                                        c = '&';
                                        break;
                                    case 236:
                                        c = '\'';
                                        break;
                                    case 237:
                                        c = '(';
                                        break;
                                    case 238:
                                        c = ')';
                                        break;
                                    case 239:
                                        c = '*';
                                        break;
                                    case 240:
                                        c = '+';
                                        break;
                                    case 241:
                                        c = ',';
                                        break;
                                    case 242:
                                        c = '-';
                                        break;
                                    case 243:
                                        c = '.';
                                        break;
                                    case 244:
                                        c = '/';
                                        break;
                                    case 245:
                                        c = ':';
                                        break;
                                    case 246:
                                        c = ';';
                                        break;
                                    case 247:
                                        c = '<';
                                        break;
                                    case 248:
                                        c = '=';
                                        break;
                                    case 249:
                                        c = '>';
                                        break;
                                    case 250:
                                        c = '?';
                                        break;
                                    case 251:
                                        c = '_';
                                        break;
                                    case 252:
                                        c = ' ';
                                        break;
                                    default:
                                        throw FormatException.getFormatInstance();
                                }
                                decodedChar = new DecodedChar(c, i16 + 8);
                            }
                        }
                        int i17 = decodedChar.newPosition;
                        ecb.count = i17;
                        char c4 = decodedChar.value;
                        if (c4 == '$') {
                            beepManager = new BeepManager((Object) new DecodedInformation(sb.toString(), i17), true);
                        } else {
                            sb.append(c4);
                        }
                    }
                }
                z9 = beepManager.beepEnabled;
            } else {
                while (true) {
                    int i18 = ecb.count;
                    int i19 = i18 + 7;
                    int i20 = bitArray.size;
                    if (i19 > i20) {
                        if (i18 + 4 > i20) {
                            z = false;
                            if (z) {
                                int i21 = ecb.count;
                                int i22 = i21 + 7;
                                if (i22 > i20) {
                                    int extractNumericValueFromBitArray10 = extractNumericValueFromBitArray(i21, 4, bitArray);
                                    if (extractNumericValueFromBitArray10 == 0) {
                                        decodedNumeric = new DecodedNumeric(i20, 10, 10);
                                    } else {
                                        decodedNumeric = new DecodedNumeric(i20, extractNumericValueFromBitArray10 - 1, 10);
                                    }
                                } else {
                                    int extractNumericValueFromBitArray11 = extractNumericValueFromBitArray(i21, 7, bitArray) - 8;
                                    decodedNumeric = new DecodedNumeric(i22, extractNumericValueFromBitArray11 / 11, extractNumericValueFromBitArray11 % 11);
                                }
                                int i23 = decodedNumeric.newPosition;
                                ecb.count = i23;
                                int i24 = decodedNumeric.firstDigit;
                                if (i24 == 10) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                int i25 = decodedNumeric.secondDigit;
                                if (z6) {
                                    if (i25 == 10) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    if (z7) {
                                        decodedInformation = new DecodedInformation(sb.toString(), i23);
                                    } else {
                                        decodedInformation = new DecodedInformation(i23, i25, sb.toString());
                                    }
                                    beepManager = new BeepManager((Object) decodedInformation, true);
                                    z2 = true;
                                } else {
                                    sb.append(i24);
                                    if (i25 == 10) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    if (z8) {
                                        z2 = true;
                                        beepManager = new BeepManager((Object) new DecodedInformation(sb.toString(), ecb.count), true);
                                    } else {
                                        sb.append(i25);
                                    }
                                }
                            } else {
                                z2 = true;
                                int i26 = ecb.count;
                                if (i26 + 1 <= i20) {
                                    for (int i27 = 0; i27 < 4; i27++) {
                                        int i28 = i27 + i26;
                                        if (i28 < i20) {
                                            if (!bitArray.get(i28)) {
                                            }
                                        } else {
                                            z3 = true;
                                            if (z3) {
                                                ecb.dataCodewords = 2;
                                                ecb.count += 4;
                                            }
                                            z4 = false;
                                            beepManager = new BeepManager((Object) null, false);
                                        }
                                    }
                                    z3 = true;
                                    if (z3) {
                                    }
                                    z4 = false;
                                    beepManager = new BeepManager((Object) null, false);
                                }
                                z3 = false;
                                if (z3) {
                                }
                                z4 = false;
                                beepManager = new BeepManager((Object) null, false);
                            }
                        }
                        z = true;
                        if (z) {
                        }
                    } else {
                        int i29 = i18;
                        while (true) {
                            int i30 = i18 + 3;
                            if (i29 < i30) {
                                if (!bitArray.get(i29)) {
                                    i29++;
                                }
                            } else {
                                z = bitArray.get(i30);
                            }
                        }
                        z = true;
                        if (z) {
                        }
                    }
                    i2 = ecb.count;
                    if (i4 == i2) {
                        z2 = z4;
                    }
                    if (!z2 || z5) {
                    }
                    decodedInformation2 = (DecodedInformation) beepManager.context;
                    if (decodedInformation2 == null && decodedInformation2.remaining) {
                        return new DecodedInformation(i2, decodedInformation2.remainingValue, sb.toString());
                    }
                    return new DecodedInformation(sb.toString(), i2);
                }
                z5 = beepManager.beepEnabled;
                i2 = ecb.count;
                if (i4 == i2) {
                }
                if (!z2) {
                }
            }
            z5 = z9;
            z4 = false;
            z2 = true;
            i2 = ecb.count;
            if (i4 == i2) {
            }
            if (!z2) {
            }
        } while (!z5);
        decodedInformation2 = (DecodedInformation) beepManager.context;
        if (decodedInformation2 == null) {
        }
        return new DecodedInformation(sb.toString(), i2);
    }

    public void detachViewFromParent(int i) {
        RecyclerView.ViewHolder childViewHolderInt;
        int offset = getOffset(i);
        ((ChildHelper$Bucket) this.mMenuProviders).remove(offset);
        RecyclerView recyclerView = RecyclerView.this;
        View childAt = recyclerView.getChildAt(offset);
        if (childAt != null && (childViewHolderInt = RecyclerView.getChildViewHolderInt(childAt)) != null) {
            if (childViewHolderInt.isTmpDetached() && !childViewHolderInt.shouldIgnore()) {
                throw new IllegalArgumentException("called detach on an already detached child " + childViewHolderInt + recyclerView.exceptionLabel());
            }
            childViewHolderInt.addFlags(256);
        }
        RecyclerView.access$100(recyclerView, offset);
    }

    public ViewModel get(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return get(cls, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName));
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public View getChildAt(int i) {
        return RecyclerView.this.getChildAt(getOffset(i));
    }

    public int getChildCount() {
        return RecyclerView.this.getChildCount() - ((ArrayList) this.mProviderToLifecycleContainers).size();
    }

    public ColorStateList getColorStateList(int i) {
        int resourceId;
        ColorStateList colorStateList;
        TypedArray typedArray = (TypedArray) this.mMenuProviders;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0 && (colorStateList = ContextCompat.getColorStateList((Context) this.mOnInvalidateMenuCallback, resourceId)) != null) {
            return colorStateList;
        }
        return typedArray.getColorStateList(i);
    }

    @Override // androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl
    public Uri getContentUri() {
        return (Uri) this.mOnInvalidateMenuCallback;
    }

    @Override // androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl
    public ClipDescription getDescription() {
        return (ClipDescription) this.mMenuProviders;
    }

    public Drawable getDrawable(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.mMenuProviders;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0) {
            return BundleKt.getDrawable((Context) this.mOnInvalidateMenuCallback, resourceId);
        }
        return typedArray.getDrawable(i);
    }

    public Drawable getDrawableIfKnown(int i) {
        int resourceId;
        Drawable drawable;
        if (((TypedArray) this.mMenuProviders).hasValue(i) && (resourceId = ((TypedArray) this.mMenuProviders).getResourceId(i, 0)) != 0) {
            AppCompatDrawableManager appCompatDrawableManager = AppCompatDrawableManager.get();
            Context context = (Context) this.mOnInvalidateMenuCallback;
            synchronized (appCompatDrawableManager) {
                drawable = appCompatDrawableManager.mResourceManager.getDrawable(context, resourceId, true);
            }
            return drawable;
        }
        return null;
    }

    public Typeface getFont(int i, int i2, AppCompatTextHelper.AnonymousClass1 anonymousClass1) {
        int resourceId = ((TypedArray) this.mMenuProviders).getResourceId(i, 0);
        if (resourceId != 0) {
            if (((TypedValue) this.mProviderToLifecycleContainers) == null) {
                this.mProviderToLifecycleContainers = new TypedValue();
            }
            Context context = (Context) this.mOnInvalidateMenuCallback;
            TypedValue typedValue = (TypedValue) this.mProviderToLifecycleContainers;
            ThreadLocal threadLocal = ResourcesCompat.sTempTypedValue;
            if (context.isRestricted()) {
                return null;
            }
            return ResourcesCompat.loadFont(context, resourceId, typedValue, i2, anonymousClass1, true, false);
        }
        return null;
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
    public int getHeight() {
        int i = ((ExtendedFloatingActionButton) this.mProviderToLifecycleContainers).originalHeight;
        if (i == -1) {
            return ((KeyPair) this.mOnInvalidateMenuCallback).getHeight();
        }
        if (i != 0 && i != -2) {
            return i;
        }
        return ((ExtendedFloatingActionButton.AnonymousClass1) this.mMenuProviders).this$0.getMeasuredHeight();
    }

    @Override // androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl
    public Object getInputContentInfo() {
        return null;
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
    public ViewGroup.LayoutParams getLayoutParams() {
        ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) this.mProviderToLifecycleContainers;
        int i = extendedFloatingActionButton.originalWidth;
        int i2 = -2;
        if (i == 0) {
            i = -2;
        }
        int i3 = extendedFloatingActionButton.originalHeight;
        if (i3 != 0) {
            i2 = i3;
        }
        return new ViewGroup.LayoutParams(i, i2);
    }

    @Override // androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl
    public Uri getLinkUri() {
        return (Uri) this.mProviderToLifecycleContainers;
    }

    public int getOffset(int i) {
        ChildHelper$Bucket childHelper$Bucket = (ChildHelper$Bucket) this.mMenuProviders;
        if (i < 0) {
            return -1;
        }
        int childCount = RecyclerView.this.getChildCount();
        int i2 = i;
        while (i2 < childCount) {
            int countOnesBefore = i - (i2 - childHelper$Bucket.countOnesBefore(i2));
            if (countOnesBefore == 0) {
                while (childHelper$Bucket.get(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += countOnesBefore;
        }
        return -1;
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
    public int getPaddingEnd() {
        return ((ExtendedFloatingActionButton) this.mProviderToLifecycleContainers).extendedPaddingEnd;
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
    public int getPaddingStart() {
        return ((ExtendedFloatingActionButton) this.mProviderToLifecycleContainers).extendedPaddingStart;
    }

    public View getUnfilteredChildAt(int i) {
        return RecyclerView.this.getChildAt(i);
    }

    public int getUnfilteredChildCount() {
        return RecyclerView.this.getChildCount();
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
    public int getWidth() {
        int i = ((ExtendedFloatingActionButton) this.mProviderToLifecycleContainers).originalWidth;
        if (i == -1) {
            return ((KeyPair) this.mOnInvalidateMenuCallback).getWidth();
        }
        if (i != 0 && i != -2) {
            return i;
        }
        return ((ExtendedFloatingActionButton.AnonymousClass1) this.mMenuProviders).getWidth();
    }

    public void hideViewInternal(View view) {
        ((ArrayList) this.mProviderToLifecycleContainers).add(view);
        RecyclerView.AnonymousClass4 anonymousClass4 = (RecyclerView.AnonymousClass4) this.mOnInvalidateMenuCallback;
        RecyclerView.ViewHolder childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            View view2 = childViewHolderInt.itemView;
            RecyclerView recyclerView = RecyclerView.this;
            int i = childViewHolderInt.mPendingAccessibilityState;
            if (i != -1) {
                childViewHolderInt.mWasImportantForAccessibilityBeforeHidden = i;
            } else {
                WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                childViewHolderInt.mWasImportantForAccessibilityBeforeHidden = ViewCompat.Api16Impl.getImportantForAccessibility(view2);
            }
            if (recyclerView.isComputingLayout()) {
                childViewHolderInt.mPendingAccessibilityState = 4;
                recyclerView.mPendingAccessibilityImportanceChange.add(childViewHolderInt);
            } else {
                WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
                ViewCompat.Api16Impl.setImportantForAccessibility(view2, 4);
            }
        }
    }

    public boolean isAlphaTo646ToAlphaLatch(int i) {
        int i2;
        int i3 = i + 1;
        BitArray bitArray = (BitArray) this.mOnInvalidateMenuCallback;
        if (i3 > bitArray.size) {
            return false;
        }
        for (int i4 = 0; i4 < 5 && (i2 = i4 + i) < bitArray.size; i4++) {
            if (i4 == 2) {
                if (!bitArray.get(i + 2)) {
                    return false;
                }
            } else if (bitArray.get(i2)) {
                return false;
            }
        }
        return true;
    }

    public boolean measure(int i, ConstraintWidget constraintWidget, ConstraintLayout.Measurer measurer) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        BasicMeasure$Measure basicMeasure$Measure = (BasicMeasure$Measure) this.mMenuProviders;
        int[] iArr = constraintWidget.mListDimensionBehaviors;
        int[] iArr2 = constraintWidget.mResolvedMatchConstraintDefault;
        basicMeasure$Measure.horizontalBehavior = iArr[0];
        basicMeasure$Measure.verticalBehavior = iArr[1];
        basicMeasure$Measure.horizontalDimension = constraintWidget.getWidth();
        basicMeasure$Measure.verticalDimension = constraintWidget.getHeight();
        basicMeasure$Measure.measuredNeedsSolverPass = false;
        basicMeasure$Measure.measureStrategy = i;
        if (basicMeasure$Measure.horizontalBehavior == 3) {
            z = true;
        } else {
            z = false;
        }
        if (basicMeasure$Measure.verticalBehavior == 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && constraintWidget.mDimensionRatio > 0.0f) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 && constraintWidget.mDimensionRatio > 0.0f) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z3 && iArr2[0] == 4) {
            basicMeasure$Measure.horizontalBehavior = 1;
        }
        if (z4 && iArr2[1] == 4) {
            basicMeasure$Measure.verticalBehavior = 1;
        }
        measurer.measure(constraintWidget, basicMeasure$Measure);
        constraintWidget.setWidth(basicMeasure$Measure.measuredWidth);
        constraintWidget.setHeight(basicMeasure$Measure.measuredHeight);
        constraintWidget.hasBaseline = basicMeasure$Measure.measuredHasBaseline;
        constraintWidget.setBaselineDistance(basicMeasure$Measure.measuredBaseline);
        basicMeasure$Measure.measureStrategy = 0;
        return basicMeasure$Measure.measuredNeedsSolverPass;
    }

    @Override // androidx.appcompat.view.ActionMode.Callback
    public boolean onActionItemClicked(ActionMode actionMode, MenuItem item) {
        FloatingActionButton floatingActionButton;
        HashSet hashSet = (HashSet) this.mOnInvalidateMenuCallback;
        TunnelListFragment tunnelListFragment = (TunnelListFragment) this.mProviderToLifecycleContainers;
        Intrinsics.checkNotNullParameter(item, "item");
        int itemId = item.getItemId();
        Continuation continuation = null;
        if (itemId == R.id.menu_action_delete) {
            AppCompatActivity activity = tunnelListFragment.getActivity();
            if (activity == null) {
                return true;
            }
            HashSet hashSet2 = new HashSet(hashSet);
            TunnelListFragmentBinding tunnelListFragmentBinding = tunnelListFragment.binding;
            if (tunnelListFragmentBinding != null && (floatingActionButton = tunnelListFragmentBinding.createFab) != null) {
                floatingActionButton.internalSetVisibility(0, true);
                floatingActionButton.setScaleX(1.0f);
                floatingActionButton.setScaleY(1.0f);
            }
            AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(activity), null, new LogViewerActivity$saveLog$2(hashSet2, tunnelListFragment, null), 3);
            hashSet.clear();
            actionMode.finish();
            return true;
        }
        if (itemId != R.id.menu_action_select_all) {
            return false;
        }
        AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(tunnelListFragment), null, new FlowKt__CollectKt$launchIn$1(this, continuation, 5), 3);
        return true;
    }

    @Override // androidx.appcompat.view.ActionMode.Callback
    public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        FloatingActionButton floatingActionButton;
        RecyclerView recyclerView;
        ActionMode actionMode2;
        Intrinsics.checkNotNullParameter(menu, "menu");
        TunnelListFragment tunnelListFragment = (TunnelListFragment) this.mProviderToLifecycleContainers;
        tunnelListFragment.actionMode = actionMode;
        FragmentManager$1 fragmentManager$1 = tunnelListFragment.backPressedCallback;
        if (fragmentManager$1 != null) {
            fragmentManager$1.setEnabled(true);
        }
        if (tunnelListFragment.getActivity() != null) {
            AppCompatActivity activity = tunnelListFragment.getActivity();
            Intrinsics.checkNotNull(activity);
            this.mMenuProviders = activity.getResources();
        }
        TunnelListFragmentBinding tunnelListFragmentBinding = tunnelListFragment.binding;
        if (tunnelListFragmentBinding != null) {
            floatingActionButton = tunnelListFragmentBinding.createFab;
        } else {
            floatingActionButton = null;
        }
        animateFab(floatingActionButton, false);
        actionMode.getMenuInflater().inflate(R.menu.tunnel_list_action_mode, menu);
        TunnelListFragmentBinding tunnelListFragmentBinding2 = tunnelListFragment.binding;
        if (tunnelListFragmentBinding2 != null && (recyclerView = tunnelListFragmentBinding2.tunnelList) != null && (actionMode2 = recyclerView.mAdapter) != null) {
            ((RecyclerView.AdapterDataObservable) actionMode2.mTag).notifyChanged();
        }
        return true;
    }

    @Override // androidx.appcompat.view.ActionMode.Callback
    public void onDestroyActionMode(ActionMode mode) {
        RecyclerView recyclerView;
        ActionMode actionMode;
        Intrinsics.checkNotNullParameter(mode, "mode");
        TunnelListFragment tunnelListFragment = (TunnelListFragment) this.mProviderToLifecycleContainers;
        FloatingActionButton floatingActionButton = null;
        tunnelListFragment.actionMode = null;
        FragmentManager$1 fragmentManager$1 = tunnelListFragment.backPressedCallback;
        if (fragmentManager$1 != null) {
            fragmentManager$1.setEnabled(false);
        }
        this.mMenuProviders = null;
        TunnelListFragmentBinding tunnelListFragmentBinding = tunnelListFragment.binding;
        if (tunnelListFragmentBinding != null) {
            floatingActionButton = tunnelListFragmentBinding.createFab;
        }
        animateFab(floatingActionButton, true);
        ((HashSet) this.mOnInvalidateMenuCallback).clear();
        TunnelListFragmentBinding tunnelListFragmentBinding2 = tunnelListFragment.binding;
        if (tunnelListFragmentBinding2 != null && (recyclerView = tunnelListFragmentBinding2.tunnelList) != null && (actionMode = recyclerView.mAdapter) != null) {
            ((RecyclerView.AdapterDataObservable) actionMode.mTag).notifyChanged();
        }
    }

    @Override // androidx.appcompat.view.ActionMode.Callback
    public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        updateTitle(actionMode);
        return false;
    }

    public boolean readModule(int i, int i2, int i3, int i4) {
        if (i < 0) {
            i += i3;
            i2 += 4 - ((i3 + 4) & 7);
        }
        if (i2 < 0) {
            i2 += i4;
            i += 4 - ((i4 + 4) & 7);
        }
        ((BitMatrix) this.mMenuProviders).set(i2, i);
        return ((BitMatrix) this.mOnInvalidateMenuCallback).get(i2, i);
    }

    public int readUtah(int i, int i2, int i3, int i4) {
        int i5 = i - 2;
        int i6 = i2 - 2;
        int i7 = (readModule(i5, i6, i3, i4) ? 1 : 0) << 1;
        int i8 = i2 - 1;
        if (readModule(i5, i8, i3, i4)) {
            i7 |= 1;
        }
        int i9 = i7 << 1;
        int i10 = i - 1;
        if (readModule(i10, i6, i3, i4)) {
            i9 |= 1;
        }
        int i11 = i9 << 1;
        if (readModule(i10, i8, i3, i4)) {
            i11 |= 1;
        }
        int i12 = i11 << 1;
        if (readModule(i10, i2, i3, i4)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        if (readModule(i, i6, i3, i4)) {
            i13 |= 1;
        }
        int i14 = i13 << 1;
        if (readModule(i, i8, i3, i4)) {
            i14 |= 1;
        }
        int i15 = i14 << 1;
        if (readModule(i, i2, i3, i4)) {
            return i15 | 1;
        }
        return i15;
    }

    public void recycle() {
        ((TypedArray) this.mMenuProviders).recycle();
    }

    public void removeMenuProvider(MenuProvider menuProvider) {
        ((CopyOnWriteArrayList) this.mMenuProviders).remove(menuProvider);
        LifecycleContainer lifecycleContainer = (LifecycleContainer) ((HashMap) this.mProviderToLifecycleContainers).remove(menuProvider);
        if (lifecycleContainer != null) {
            lifecycleContainer.mLifecycle.removeObserver(lifecycleContainer.mObserver);
            lifecycleContainer.mObserver = null;
        }
        ((Runnable) this.mOnInvalidateMenuCallback).run();
    }

    public Object save(String str, String str2, SuspendLambda suspendLambda) {
        Continuation continuation = null;
        if (Build.VERSION.SDK_INT >= 29) {
            Object withContext = AwaitKt.withContext(Dispatchers.IO, new DownloadsFileSaver$save$2(this, str, str2, null), suspendLambda);
            if (withContext == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return withContext;
            }
            return (DownloadsFileSaver$DownloadsFile) withContext;
        }
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        return AwaitKt.withContext(MainDispatcherLoader.dispatcher.immediate, new Application$onCreate$4(this, str, continuation, 16), suspendLambda);
    }

    public void setItemChecked(int i, boolean z) {
        ActionMode actionMode;
        HashSet hashSet = (HashSet) this.mOnInvalidateMenuCallback;
        TunnelListFragment tunnelListFragment = (TunnelListFragment) this.mProviderToLifecycleContainers;
        if (z) {
            hashSet.add(Integer.valueOf(i));
        } else {
            hashSet.remove(Integer.valueOf(i));
        }
        TunnelListFragmentBinding tunnelListFragmentBinding = tunnelListFragment.binding;
        if (tunnelListFragmentBinding == null) {
            actionMode = null;
        } else {
            actionMode = tunnelListFragmentBinding.tunnelList.mAdapter;
        }
        if (tunnelListFragment.actionMode == null && !hashSet.isEmpty() && tunnelListFragment.getActivity() != null) {
            AppCompatActivity activity = tunnelListFragment.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            activity.getDelegate().startSupportActionMode(this);
        } else if (tunnelListFragment.actionMode != null && hashSet.isEmpty()) {
            ActionMode actionMode2 = tunnelListFragment.actionMode;
            Intrinsics.checkNotNull(actionMode2);
            actionMode2.finish();
        }
        if (actionMode != null) {
            ((RecyclerView.AdapterDataObservable) actionMode.mTag).notifyItemRangeChanged(i, 1, null);
        }
        updateTitle(tunnelListFragment.actionMode);
    }

    public void solveLinearSystem(ConstraintWidgetContainer constraintWidgetContainer, int i, int i2, int i3) {
        int i4 = constraintWidgetContainer.mMinWidth;
        int i5 = constraintWidgetContainer.mMinHeight;
        constraintWidgetContainer.mMinWidth = 0;
        constraintWidgetContainer.mMinHeight = 0;
        constraintWidgetContainer.setWidth(i2);
        constraintWidgetContainer.setHeight(i3);
        if (i4 < 0) {
            constraintWidgetContainer.mMinWidth = 0;
        } else {
            constraintWidgetContainer.mMinWidth = i4;
        }
        if (i5 < 0) {
            constraintWidgetContainer.mMinHeight = 0;
        } else {
            constraintWidgetContainer.mMinHeight = i5;
        }
        ConstraintWidgetContainer constraintWidgetContainer2 = (ConstraintWidgetContainer) this.mProviderToLifecycleContainers;
        constraintWidgetContainer2.pass = i;
        constraintWidgetContainer2.layout();
    }

    public String toString() {
        switch (this.$r8$classId) {
            case 9:
                return ((ChildHelper$Bucket) this.mMenuProviders).toString() + ", hidden list:" + ((ArrayList) this.mProviderToLifecycleContainers).size();
            default:
                return super.toString();
        }
    }

    public void unhideViewInternal(View view) {
        if (((ArrayList) this.mProviderToLifecycleContainers).remove(view)) {
            RecyclerView.AnonymousClass4 anonymousClass4 = (RecyclerView.AnonymousClass4) this.mOnInvalidateMenuCallback;
            RecyclerView.ViewHolder childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt != null) {
                RecyclerView recyclerView = RecyclerView.this;
                int i = childViewHolderInt.mWasImportantForAccessibilityBeforeHidden;
                if (recyclerView.isComputingLayout()) {
                    childViewHolderInt.mPendingAccessibilityState = i;
                    recyclerView.mPendingAccessibilityImportanceChange.add(childViewHolderInt);
                } else {
                    View view2 = childViewHolderInt.itemView;
                    WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                    ViewCompat.Api16Impl.setImportantForAccessibility(view2, i);
                }
                childViewHolderInt.mWasImportantForAccessibilityBeforeHidden = 0;
            }
        }
    }

    public void updateHierarchy(ConstraintWidgetContainer constraintWidgetContainer) {
        ArrayList arrayList = (ArrayList) this.mOnInvalidateMenuCallback;
        arrayList.clear();
        int size = constraintWidgetContainer.mChildren.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) constraintWidgetContainer.mChildren.get(i);
            int[] iArr = constraintWidget.mListDimensionBehaviors;
            if (iArr[0] == 3 || iArr[1] == 3) {
                arrayList.add(constraintWidget);
            }
        }
        constraintWidgetContainer.mDependencyGraph.mNeedBuildGraph = true;
    }

    public void updateTitle(ActionMode actionMode) {
        if (actionMode == null) {
            return;
        }
        int size = ((HashSet) this.mOnInvalidateMenuCallback).size();
        if (size == 0) {
            actionMode.setTitle("");
            return;
        }
        Resources resources = (Resources) this.mMenuProviders;
        Intrinsics.checkNotNull(resources);
        actionMode.setTitle(resources.getQuantityString(R.plurals.delete_title, size, Integer.valueOf(size)));
    }

    public MenuHostHelper(BitMatrix bitMatrix) {
        int i;
        int i2;
        this.$r8$classId = 13;
        int i3 = bitMatrix.height;
        if (i3 >= 8 && i3 <= 144 && (i = i3 & 1) == 0) {
            int i4 = bitMatrix.width;
            com.google.zxing.datamatrix.decoder.Version[] versionArr = com.google.zxing.datamatrix.decoder.Version.VERSIONS;
            if (i == 0 && (i4 & 1) == 0) {
                com.google.zxing.datamatrix.decoder.Version[] versionArr2 = com.google.zxing.datamatrix.decoder.Version.VERSIONS;
                for (int i5 = 0; i5 < 30; i5++) {
                    com.google.zxing.datamatrix.decoder.Version version = versionArr2[i5];
                    int i6 = version.symbolSizeRows;
                    if (i6 == i3 && (i2 = version.symbolSizeColumns) == i4) {
                        this.mProviderToLifecycleContainers = version;
                        if (i3 == i6) {
                            int i7 = version.dataRegionSizeRows;
                            int i8 = version.dataRegionSizeColumns;
                            int i9 = i6 / i7;
                            int i10 = i2 / i8;
                            BitMatrix bitMatrix2 = new BitMatrix(i10 * i8, i9 * i7);
                            for (int i11 = 0; i11 < i9; i11++) {
                                int i12 = i11 * i7;
                                for (int i13 = 0; i13 < i10; i13++) {
                                    int i14 = i13 * i8;
                                    for (int i15 = 0; i15 < i7; i15++) {
                                        int i16 = ((i7 + 2) * i11) + 1 + i15;
                                        int i17 = i12 + i15;
                                        for (int i18 = 0; i18 < i8; i18++) {
                                            if (bitMatrix.get(((i8 + 2) * i13) + 1 + i18, i16)) {
                                                bitMatrix2.set(i14 + i18, i17);
                                            }
                                        }
                                    }
                                }
                            }
                            this.mOnInvalidateMenuCallback = bitMatrix2;
                            this.mMenuProviders = new BitMatrix(bitMatrix2.width, bitMatrix2.height);
                            return;
                        }
                        throw new IllegalArgumentException("Dimension of bitMatrix must match the version size");
                    }
                }
                throw FormatException.getFormatInstance();
            }
            throw FormatException.getFormatInstance();
        }
        throw FormatException.getFormatInstance();
    }

    public static MenuHostHelper obtainStyledAttributes(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new MenuHostHelper(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    public ViewModel get(Class cls, String key) {
        ViewModel viewModel;
        ViewModelProvider$Factory viewModelProvider$Factory = (ViewModelProvider$Factory) this.mMenuProviders;
        Intrinsics.checkNotNullParameter(key, "key");
        ViewModelStore viewModelStore = (ViewModelStore) this.mOnInvalidateMenuCallback;
        viewModelStore.getClass();
        LinkedHashMap linkedHashMap = viewModelStore.map;
        ViewModel viewModel2 = (ViewModel) linkedHashMap.get(key);
        if (cls.isInstance(viewModel2)) {
            SavedStateViewModelFactory savedStateViewModelFactory = viewModelProvider$Factory instanceof SavedStateViewModelFactory ? (SavedStateViewModelFactory) viewModelProvider$Factory : null;
            if (savedStateViewModelFactory != null) {
                Intrinsics.checkNotNull(viewModel2);
                LifecycleRegistry lifecycleRegistry = savedStateViewModelFactory.lifecycle;
                if (lifecycleRegistry != null) {
                    SavedStateRegistry savedStateRegistry = savedStateViewModelFactory.savedStateRegistry;
                    Intrinsics.checkNotNull(savedStateRegistry);
                    LifecycleOwnerKt.attachHandleIfNeeded(viewModel2, savedStateRegistry, lifecycleRegistry);
                }
            }
            Intrinsics.checkNotNull(viewModel2, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
            return viewModel2;
        }
        MutableCreationExtras mutableCreationExtras = new MutableCreationExtras((CreationExtras) this.mProviderToLifecycleContainers);
        mutableCreationExtras.map.put(SavedStateHandleSupport$DEFAULT_ARGS_KEY$1.INSTANCE$1, key);
        try {
            viewModel = viewModelProvider$Factory.create(cls, mutableCreationExtras);
        } catch (AbstractMethodError unused) {
            viewModel = viewModelProvider$Factory.create(cls);
        }
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ViewModel viewModel3 = (ViewModel) linkedHashMap.put(key, viewModel);
        if (viewModel3 != null) {
            viewModel3.onCleared();
        }
        return viewModel;
    }

    public MenuHostHelper(int i) {
        this.$r8$classId = i;
        switch (i) {
            case 11:
                this.mOnInvalidateMenuCallback = new ArrayList();
                this.mMenuProviders = null;
                this.mProviderToLifecycleContainers = new Transition.AnonymousClass3(7, this);
                return;
            default:
                return;
        }
    }

    public MenuHostHelper(ViewModelStore store, ViewModelProvider$Factory factory, CreationExtras defaultCreationExtras) {
        this.$r8$classId = 8;
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(defaultCreationExtras, "defaultCreationExtras");
        this.mOnInvalidateMenuCallback = store;
        this.mMenuProviders = factory;
        this.mProviderToLifecycleContainers = defaultCreationExtras;
    }

    public MenuHostHelper(BitArray bitArray) {
        this.$r8$classId = 14;
        Version.ECB ecb = new Version.ECB(5);
        ecb.count = 0;
        ecb.dataCodewords = 1;
        this.mMenuProviders = ecb;
        this.mProviderToLifecycleContainers = new StringBuilder();
        this.mOnInvalidateMenuCallback = bitArray;
    }

    public MenuHostHelper(RecyclerView.AnonymousClass4 anonymousClass4) {
        this.$r8$classId = 9;
        this.mOnInvalidateMenuCallback = anonymousClass4;
        this.mMenuProviders = new ChildHelper$Bucket();
        this.mProviderToLifecycleContainers = new ArrayList();
    }

    public MenuHostHelper(MaterialBackHandler materialBackHandler, View view) {
        Object obj;
        this.$r8$classId = 12;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            obj = new Object();
        } else {
            obj = i >= 33 ? new Object() : null;
        }
        this.mOnInvalidateMenuCallback = obj;
        this.mMenuProviders = materialBackHandler;
        this.mProviderToLifecycleContainers = view;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MenuHostHelper(ViewModelStore store, ViewModelProvider$Factory viewModelProvider$Factory) {
        this(store, viewModelProvider$Factory, CreationExtras.Empty.INSTANCE);
        this.$r8$classId = 8;
        Intrinsics.checkNotNullParameter(store, "store");
    }

    public MenuHostHelper(Runnable runnable) {
        this.$r8$classId = 0;
        this.mMenuProviders = new CopyOnWriteArrayList();
        this.mProviderToLifecycleContainers = new HashMap();
        this.mOnInvalidateMenuCallback = runnable;
    }

    public MenuHostHelper(Context context, TypedArray typedArray) {
        this.$r8$classId = 2;
        this.mOnInvalidateMenuCallback = context;
        this.mMenuProviders = typedArray;
    }

    public MenuHostHelper(Context context, LocationManager locationManager) {
        this.$r8$classId = 1;
        this.mProviderToLifecycleContainers = new Object();
        this.mOnInvalidateMenuCallback = context;
        this.mMenuProviders = locationManager;
    }

    public MenuHostHelper(ConstraintWidgetContainer constraintWidgetContainer) {
        this.$r8$classId = 6;
        this.mOnInvalidateMenuCallback = new ArrayList();
        this.mMenuProviders = new Object();
        this.mProviderToLifecycleContainers = constraintWidgetContainer;
    }

    public MenuHostHelper(BiometricViewModel.CallbackListener callbackListener) {
        this.$r8$classId = 3;
        this.mProviderToLifecycleContainers = callbackListener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MenuHostHelper(AppCompatActivity owner, int i) {
        this(owner.getViewModelStore(), owner.getDefaultViewModelProviderFactory(), owner.getDefaultViewModelCreationExtras());
        this.$r8$classId = i;
        switch (i) {
            case 18:
                this.mOnInvalidateMenuCallback = owner;
                if (Build.VERSION.SDK_INT < 29) {
                    this.mProviderToLifecycleContainers = AwaitKt.CompletableDeferred$default();
                    this.mMenuProviders = (ActivityResultRegistry$2) owner.registerForActivityResult(new InputConnectionCompat$$ExternalSyntheticLambda0(8, this), new ScanContract(3));
                    return;
                }
                return;
            default:
                Intrinsics.checkNotNullParameter(owner, "owner");
                return;
        }
    }

    @Override // androidx.core.view.inputmethod.InputContentInfoCompat$InputContentInfoCompatImpl
    public void requestPermission() {
    }

    public MenuHostHelper(FileConfigStore fileConfigStore) {
        this.$r8$classId = 4;
        Context context = fileConfigStore.context;
        this.mOnInvalidateMenuCallback = fileConfigStore;
        int i = Build.VERSION.SDK_INT;
        this.mMenuProviders = i >= 29 ? BiometricManager$Api29Impl.create(context) : null;
        this.mProviderToLifecycleContainers = i <= 29 ? new FileConfigStore(context, (byte) 0) : null;
    }

    public MenuHostHelper(TunnelListFragment tunnelListFragment) {
        this.$r8$classId = 15;
        this.mProviderToLifecycleContainers = tunnelListFragment;
        this.mOnInvalidateMenuCallback = new HashSet();
    }

    public MenuHostHelper(ExtendedFloatingActionButton extendedFloatingActionButton, KeyPair keyPair, ExtendedFloatingActionButton.AnonymousClass1 anonymousClass1) {
        this.$r8$classId = 10;
        this.mProviderToLifecycleContainers = extendedFloatingActionButton;
        this.mOnInvalidateMenuCallback = keyPair;
        this.mMenuProviders = anonymousClass1;
    }
}
