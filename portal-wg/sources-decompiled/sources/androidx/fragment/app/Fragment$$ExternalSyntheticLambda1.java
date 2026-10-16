package androidx.fragment.app;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.activity.ComponentActivity;
import androidx.activity.ComponentDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.Toolbar;
import androidx.collection.internal.Lock;
import androidx.core.app.ActivityRecreator;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.TypefaceCompat;
import androidx.core.os.BundleKt;
import androidx.core.os.TraceCompat;
import androidx.core.provider.FontsContractCompat$FontInfo;
import androidx.core.view.MenuHostHelper;
import androidx.core.view.MenuProvider;
import androidx.customview.widget.ViewDragHelper;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.emoji2.text.FontRequestEmojiCompatConfig;
import androidx.emoji2.text.MetadataRepo;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.material.textfield.ClearTextEndIconDelegate;
import com.google.android.material.textfield.DropdownMenuEndIconDelegate;
import com.google.android.material.textfield.TextInputLayout;
import com.google.android.material.timepicker.RadialViewGroup;
import com.journeyapps.barcodescanner.BarcodeView;
import com.journeyapps.barcodescanner.camera.AutoFocusManager;
import com.portal.wg.lite.backend.AwgQuickBackend;
import com.portal.wg.lite.backend.GoBackend;
import com.portal.wg.lite.backend.Tunnel;
import com.portal.wg.lite.model.ObservableTunnel;
import com.portal.wg.lite.model.TunnelManager;
import com.portal.wg.lite.model.TunnelManager$onCreate$1;
import java.lang.reflect.Method;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final /* synthetic */ class Fragment$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ Fragment$$ExternalSyntheticLambda1(int i, Object obj) {
        this.$r8$classId = i;
        this.f$0 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        long j;
        long j2;
        Continuation continuation = null;
        int i = 2;
        int i2 = 0;
        int i3 = 1;
        switch (this.$r8$classId) {
            case 0:
                Fragment fragment = (Fragment) this.f$0;
                fragment.mViewLifecycleOwner.mSavedStateRegistryController.performRestore(fragment.mSavedViewRegistryState);
                fragment.mSavedViewRegistryState = null;
                return;
            case 1:
                ((AppCompatActivity) this.f$0).invalidateOptionsMenu();
                return;
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                ComponentActivity.ReportFullyDrawnExecutorApi16Impl reportFullyDrawnExecutorApi16Impl = (ComponentActivity.ReportFullyDrawnExecutorApi16Impl) this.f$0;
                Runnable runnable = reportFullyDrawnExecutorApi16Impl.mRunnable;
                if (runnable != null) {
                    runnable.run();
                    reportFullyDrawnExecutorApi16Impl.mRunnable = null;
                    return;
                }
                return;
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                ComponentDialog.$r8$lambda$qrzmfDOyDuplJFtpJLozn3P9EZI((ComponentDialog) this.f$0);
                return;
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                Toolbar toolbar = (Toolbar) this.f$0;
                Iterator it = toolbar.mProvidedMenuItems.iterator();
                while (it.hasNext()) {
                    toolbar.getMenu().removeItem(((MenuItem) it.next()).getItemId());
                }
                MenuBuilder menu = toolbar.getMenu();
                ArrayList currentMenuItems = toolbar.getCurrentMenuItems();
                MenuHostHelper menuHostHelper = toolbar.mMenuHostHelper;
                SupportMenuInflater supportMenuInflater = new SupportMenuInflater(toolbar.getContext());
                Iterator it2 = ((CopyOnWriteArrayList) menuHostHelper.mMenuProviders).iterator();
                while (it2.hasNext()) {
                    ((MenuProvider) it2.next()).onCreateMenu(menu, supportMenuInflater);
                }
                ArrayList currentMenuItems2 = toolbar.getCurrentMenuItems();
                currentMenuItems2.removeAll(currentMenuItems);
                toolbar.mProvidedMenuItems = currentMenuItems2;
                return;
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                Activity activity = (Activity) this.f$0;
                if (!activity.isFinishing()) {
                    Handler handler = ActivityRecreator.mainHandler;
                    Method method = ActivityRecreator.requestRelaunchActivityMethod;
                    int i4 = Build.VERSION.SDK_INT;
                    if (i4 >= 28) {
                        activity.recreate();
                        return;
                    }
                    if (((i4 != 26 && i4 != 27) || method != null) && (ActivityRecreator.performStopActivity2ParamsMethod != null || ActivityRecreator.performStopActivity3ParamsMethod != null)) {
                        try {
                            Object obj2 = ActivityRecreator.tokenField.get(activity);
                            if (obj2 != null && (obj = ActivityRecreator.mainThreadField.get(activity)) != null) {
                                Application application = activity.getApplication();
                                ActivityRecreator.LifecycleCheckCallbacks lifecycleCheckCallbacks = new ActivityRecreator.LifecycleCheckCallbacks(activity);
                                application.registerActivityLifecycleCallbacks(lifecycleCheckCallbacks);
                                handler.post(new ActivityRecreator.AnonymousClass1(lifecycleCheckCallbacks, obj2, i2, null == true ? 1 : 0));
                                if (i4 != 26 && i4 != 27) {
                                    i3 = 0;
                                }
                                try {
                                    if (i3 != 0) {
                                        Boolean bool = Boolean.FALSE;
                                        method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                                    } else {
                                        activity.recreate();
                                    }
                                    handler.post(new ActivityRecreator.AnonymousClass1(application, i, lifecycleCheckCallbacks));
                                    return;
                                } finally {
                                    handler.post(new ActivityRecreator.AnonymousClass1(application, i, lifecycleCheckCallbacks));
                                }
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    activity.recreate();
                    return;
                }
                return;
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                FontRequestEmojiCompatConfig.FontRequestMetadataLoader fontRequestMetadataLoader = (FontRequestEmojiCompatConfig.FontRequestMetadataLoader) this.f$0;
                synchronized (fontRequestMetadataLoader.mLock) {
                    try {
                        if (fontRequestMetadataLoader.mCallback != null) {
                            try {
                                FontsContractCompat$FontInfo retrieveFontInfo = fontRequestMetadataLoader.retrieveFontInfo();
                                int i5 = retrieveFontInfo.mResultCode;
                                if (i5 == 2) {
                                    synchronized (fontRequestMetadataLoader.mLock) {
                                    }
                                }
                                if (i5 == 0) {
                                    try {
                                        int i6 = TraceCompat.$r8$clinit;
                                        TraceCompat.Api18Impl.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                        Lock lock = fontRequestMetadataLoader.mFontProviderHelper;
                                        Context context = fontRequestMetadataLoader.mContext;
                                        lock.getClass();
                                        Typeface createFromFontInfo = TypefaceCompat.sTypefaceCompatImpl.createFromFontInfo(context, new FontsContractCompat$FontInfo[]{retrieveFontInfo}, 0);
                                        MappedByteBuffer mmap = BundleKt.mmap(fontRequestMetadataLoader.mContext, retrieveFontInfo.mUri);
                                        if (mmap != null && createFromFontInfo != null) {
                                            try {
                                                TraceCompat.Api18Impl.beginSection("EmojiCompat.MetadataRepo.create");
                                                MetadataRepo metadataRepo = new MetadataRepo(createFromFontInfo, FragmentKt.read(mmap));
                                                TraceCompat.Api18Impl.endSection();
                                                TraceCompat.Api18Impl.endSection();
                                                synchronized (fontRequestMetadataLoader.mLock) {
                                                    try {
                                                        FragmentKt fragmentKt = fontRequestMetadataLoader.mCallback;
                                                        if (fragmentKt != null) {
                                                            fragmentKt.onLoaded(metadataRepo);
                                                        }
                                                    } finally {
                                                    }
                                                }
                                                fontRequestMetadataLoader.cleanUp();
                                                return;
                                            } finally {
                                                int i7 = TraceCompat.$r8$clinit;
                                                TraceCompat.Api18Impl.endSection();
                                            }
                                        }
                                        throw new RuntimeException("Unable to open file.");
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                throw new RuntimeException("fetchFonts result is not OK. (" + i5 + ")");
                            } catch (Throwable th2) {
                                synchronized (fontRequestMetadataLoader.mLock) {
                                    try {
                                        FragmentKt fragmentKt2 = fontRequestMetadataLoader.mCallback;
                                        if (fragmentKt2 != null) {
                                            fragmentKt2.onFailed(th2);
                                        }
                                        fontRequestMetadataLoader.cleanUp();
                                        return;
                                    } finally {
                                    }
                                }
                            }
                        }
                        return;
                    } finally {
                    }
                }
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                ProcessLifecycleOwner processLifecycleOwner = (ProcessLifecycleOwner) this.f$0;
                LifecycleRegistry lifecycleRegistry = processLifecycleOwner.registry;
                if (processLifecycleOwner.resumedCounter == 0) {
                    processLifecycleOwner.pauseSent = true;
                    lifecycleRegistry.handleLifecycleEvent(Lifecycle$Event.ON_PAUSE);
                }
                if (processLifecycleOwner.startedCounter == 0 && processLifecycleOwner.pauseSent) {
                    lifecycleRegistry.handleLifecycleEvent(Lifecycle$Event.ON_STOP);
                    processLifecycleOwner.stopSent = true;
                    return;
                }
                return;
            case 8:
                ((CarouselLayoutManager) this.f$0).requestLayout();
                return;
            case 9:
                View view = (View) this.f$0;
                ((InputMethodManager) ContextCompat.Api23Impl.getSystemService(view.getContext(), InputMethodManager.class)).showSoftInput(view, 1);
                return;
            case 10:
                SideSheetBehavior.StateSettlingTracker stateSettlingTracker = (SideSheetBehavior.StateSettlingTracker) this.f$0;
                stateSettlingTracker.isContinueSettlingRunnablePosted = false;
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) stateSettlingTracker.this$0;
                ViewDragHelper viewDragHelper = sideSheetBehavior.viewDragHelper;
                if (viewDragHelper != null && viewDragHelper.continueSettling()) {
                    stateSettlingTracker.continueSettlingToState(stateSettlingTracker.targetState);
                    return;
                } else {
                    if (sideSheetBehavior.state == 2) {
                        sideSheetBehavior.setStateInternal(stateSettlingTracker.targetState);
                        return;
                    }
                    return;
                }
            case 11:
                ((ClearTextEndIconDelegate) this.f$0).animateIcon(true);
                return;
            case 12:
                DropdownMenuEndIconDelegate dropdownMenuEndIconDelegate = (DropdownMenuEndIconDelegate) this.f$0;
                boolean isPopupShowing = dropdownMenuEndIconDelegate.autoCompleteTextView.isPopupShowing();
                dropdownMenuEndIconDelegate.setEndIconChecked(isPopupShowing);
                dropdownMenuEndIconDelegate.dropdownPopupDirty = isPopupShowing;
                return;
            case 13:
                ((TextInputLayout) this.f$0).editText.requestLayout();
                return;
            case 14:
                ((RadialViewGroup) this.f$0).updateLayoutParams();
                return;
            case 15:
                BarcodeView barcodeView = (BarcodeView) ((SafeFlow) this.f$0).block;
                int i8 = BarcodeView.$r8$clinit;
                if (barcodeView.cameraInstance != null && barcodeView.windowManager.getDefaultDisplay().getRotation() != barcodeView.openedOrientation) {
                    barcodeView.pause();
                    barcodeView.resume();
                    return;
                }
                return;
            case 16:
                AutoFocusManager autoFocusManager = AutoFocusManager.this;
                autoFocusManager.focusing = false;
                autoFocusManager.autoFocusAgainLater();
                return;
            case 17:
                AwgQuickBackend awgQuickBackend = (AwgQuickBackend) this.f$0;
                while (true) {
                    if (!Thread.currentThread().isInterrupted()) {
                        Tunnel tunnel = awgQuickBackend.currentTunnel;
                        if (awgQuickBackend.getState(tunnel) != Tunnel.State.UP) {
                            j = -3;
                        } else {
                            ArrayList arrayList = new ArrayList();
                            try {
                                if (awgQuickBackend.rootShell.run(arrayList, "awg show '" + ((ObservableTunnel) tunnel).name + "' latest-handshakes") != 0) {
                                    Log.e("AmneziaWG/AwgQuickBackend", "Failed to get latest handshakes");
                                } else {
                                    Iterator it3 = arrayList.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            String[] split = ((String) it3.next()).split("\\t");
                                            if (split.length >= 2) {
                                                try {
                                                    j = Long.parseLong(split[1]);
                                                } catch (NumberFormatException unused2) {
                                                    Log.e("AmneziaWG/AwgQuickBackend", "Failed to parse handshake time");
                                                }
                                            }
                                        } else {
                                            Log.e("AmneziaWG/AwgQuickBackend", "No handshake time found");
                                            j = -1;
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                Log.e("AmneziaWG/AwgQuickBackend", "Failed to get latest handshakes", e);
                            }
                            j = -2;
                        }
                        if (j == -3) {
                            Log.d("AmneziaWG/AwgQuickBackend", "Tunnel is no longer active, stopping status job");
                        } else if (j == 0) {
                            try {
                                Thread.sleep(1000L);
                            } catch (InterruptedException unused3) {
                                Thread.currentThread().interrupt();
                            }
                        } else if (j > 0) {
                            SafeFlow safeFlow = awgQuickBackend.statusCallback;
                            if (safeFlow != null) {
                                ContextScope applicationScope = ResultKt.getApplicationScope(safeFlow);
                                DefaultScheduler defaultScheduler = Dispatchers.Default;
                                AwaitKt.launch$default(applicationScope, MainDispatcherLoader.dispatcher, new TunnelManager$onCreate$1.AnonymousClass1((TunnelManager) safeFlow.block, continuation, i3), 2);
                            }
                        } else {
                            try {
                                Thread.sleep(1000L);
                            } catch (InterruptedException unused4) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    }
                }
                awgQuickBackend.statusThread = null;
                return;
            default:
                GoBackend goBackend = (GoBackend) this.f$0;
                while (true) {
                    if (!Thread.currentThread().isInterrupted()) {
                        int i9 = goBackend.currentTunnelHandle;
                        if (i9 == -1) {
                            j2 = -3;
                        } else {
                            String awgGetConfig = com.portal.wg.lite.GoBackend.awgGetConfig(i9);
                            if (awgGetConfig == null) {
                                Log.e("AmneziaWG/GoBackend", "Failed to get tunnel config");
                            } else {
                                String[] split2 = awgGetConfig.split("\\n");
                                int length = split2.length;
                                int i10 = 0;
                                while (true) {
                                    if (i10 < length) {
                                        String str = split2[i10];
                                        if (str.startsWith("last_handshake_time_sec=")) {
                                            try {
                                                j2 = Long.parseLong(str.substring(24));
                                            } catch (NumberFormatException unused5) {
                                                Log.e("AmneziaWG/GoBackend", "Failed to parse last_handshake_time_sec");
                                            }
                                        } else {
                                            i10++;
                                        }
                                    } else {
                                        Log.e("AmneziaWG/GoBackend", "Failed to get last_handshake_time_sec");
                                        j2 = -1;
                                    }
                                }
                            }
                            j2 = -2;
                        }
                        if (j2 == -3) {
                            Log.d("AmneziaWG/GoBackend", "Tunnel is no longer active, stopping status job");
                        } else if (j2 == 0) {
                            try {
                                Thread.sleep(1000L);
                            } catch (InterruptedException unused6) {
                                Thread.currentThread().interrupt();
                            }
                        } else if (j2 > 0) {
                            SafeFlow safeFlow2 = goBackend.statusCallback;
                            if (safeFlow2 != null) {
                                ContextScope applicationScope2 = ResultKt.getApplicationScope(safeFlow2);
                                DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                                AwaitKt.launch$default(applicationScope2, MainDispatcherLoader.dispatcher, new TunnelManager$onCreate$1.AnonymousClass1((TunnelManager) safeFlow2.block, continuation, i3), 2);
                            }
                        } else {
                            try {
                                Thread.sleep(1000L);
                            } catch (InterruptedException unused7) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    }
                }
                goBackend.statusThread = null;
                return;
        }
    }
}
