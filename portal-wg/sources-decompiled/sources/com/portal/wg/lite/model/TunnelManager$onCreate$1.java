package com.portal.wg.lite.model;

import android.app.NotificationManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.net.Uri;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatDelegateImpl;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.fragment.app.FragmentManagerImpl;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.preference.Preference;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.zxing.Result;
import com.google.zxing.qrcode.QRCodeReader;
import com.portal.wg.lite.Application;
import com.portal.wg.lite.Application$determineBackend$3$1;
import com.portal.wg.lite.Application$onCreate$2;
import com.portal.wg.lite.Application$onCreate$4;
import com.portal.wg.lite.R;
import com.portal.wg.lite.activity.SettingsActivity;
import com.portal.wg.lite.activity.SettingsActivity$SettingsFragment$onCreatePreferences$5$1$$ExternalSyntheticLambda0;
import com.portal.wg.lite.backend.Backend;
import com.portal.wg.lite.backend.Tunnel;
import com.portal.wg.lite.config.Config;
import com.portal.wg.lite.configStore.FileConfigStore;
import com.portal.wg.lite.databinding.ConfigNamingDialogFragmentBinding;
import com.portal.wg.lite.databinding.Keyed;
import com.portal.wg.lite.databinding.ObservableSortedKeyedArrayList;
import com.portal.wg.lite.databinding.TunnelDetailFragmentBinding;
import com.portal.wg.lite.databinding.TunnelEditorFragmentBinding;
import com.portal.wg.lite.databinding.TunnelListFragmentBinding;
import com.portal.wg.lite.fragment.ConfigNamingDialogFragment;
import com.portal.wg.lite.fragment.TunnelEditorFragment;
import com.portal.wg.lite.fragment.TunnelListFragment;
import com.portal.wg.lite.fragment.TunnelListFragment$$ExternalSyntheticLambda4;
import com.portal.wg.lite.model.ObservableTunnel;
import com.portal.wg.lite.model.TunnelManager$create$2;
import com.portal.wg.lite.model.TunnelManager$delete$2;
import com.portal.wg.lite.preference.VersionPreference;
import com.portal.wg.lite.service.UpdateDownloadService;
import com.portal.wg.lite.util.ErrorMessages;
import com.portal.wg.lite.util.GlobalSplitTunnel;
import com.portal.wg.lite.util.QrCodeFromFileScanner;
import com.portal.wg.lite.util.TunnelImporter$importTunnel$2;
import com.portal.wg.lite.util.UpdateChecker;
import com.portal.wg.lite.util.UpdateProgress;
import com.portal.wg.lite.util.WarpGenerator;
import com.portal.wg.lite.widget.MultiselectableRelativeLayout;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptySet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.random.Random;
import kotlin.ranges.IntProgression;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class TunnelManager$onCreate$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public Object L$0;
    public Object L$1;
    public int label;
    public Object this$0;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: com.portal.wg.lite.model.TunnelManager$onCreate$1$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ TunnelManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(TunnelManager tunnelManager, Continuation continuation, int i) {
            super(2, continuation);
            this.$r8$classId = i;
            this.this$0 = tunnelManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    return new AnonymousClass1(this.this$0, continuation, 0);
                default:
                    return new AnonymousClass1(this.this$0, continuation, 1);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            CoroutineScope coroutineScope = (CoroutineScope) obj;
            Continuation continuation = (Continuation) obj2;
            switch (this.$r8$classId) {
                case 0:
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                default:
                    AnonymousClass1 anonymousClass1 = (AnonymousClass1) create(coroutineScope, continuation);
                    Unit unit = Unit.INSTANCE;
                    anonymousClass1.invokeSuspend(unit);
                    return unit;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            switch (this.$r8$classId) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    String[] fileList = this.this$0.configStore.context.fileList();
                    Intrinsics.checkNotNullExpressionValue(fileList, "fileList(...)");
                    ArrayList arrayList = new ArrayList();
                    for (String str : fileList) {
                        Intrinsics.checkNotNull(str);
                        if (str.endsWith(".conf")) {
                            arrayList.add(str);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str2 = (String) it.next();
                        Intrinsics.checkNotNull(str2);
                        String substring = str2.substring(0, str2.length() - 5);
                        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                        arrayList2.add(substring);
                    }
                    return CollectionsKt.toSet(arrayList2);
                default:
                    ResultKt.throwOnFailure(obj);
                    Iterator it2 = this.this$0.tunnelMap.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            obj2 = it2.next();
                            if (((ObservableTunnel) obj2).state == Tunnel.State.UP) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    ObservableTunnel observableTunnel = (ObservableTunnel) obj2;
                    if (observableTunnel != null) {
                        observableTunnel.onConnectionStatusChanged(ObservableTunnel.ConnectionStatus.CONNECTED);
                    }
                    return Unit.INSTANCE;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TunnelManager$onCreate$1(ObservableTunnel observableTunnel, Config config, TunnelManager tunnelManager, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = 11;
        this.this$0 = observableTunnel;
        this.L$1 = config;
        this.L$0 = tunnelManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                return new TunnelManager$onCreate$1((TunnelManager) this.this$0, continuation);
            case 1:
                return new TunnelManager$onCreate$1((Context) this.L$0, (Preference) this.this$0, (SettingsActivity.SettingsFragment) this.L$1, continuation, 1);
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                return new TunnelManager$onCreate$1((String) this.L$0, (ConfigNamingDialogFragment) this.this$0, (ConfigNamingDialogFragmentBinding) this.L$1, continuation, 2);
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                return new TunnelManager$onCreate$1((TunnelDetailFragmentBinding) this.this$0, (ObservableTunnel) this.L$1, continuation, 3);
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                return new TunnelManager$onCreate$1((TunnelEditorFragment) this.this$0, (Config) this.L$1, continuation, 4);
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                return new TunnelManager$onCreate$1((TunnelListFragment) this.L$0, (WarpGenerator.GenerationResult) this.this$0, (Context) this.L$1, continuation, 5);
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                return new TunnelManager$onCreate$1((Context) this.L$0, (AlertDialog) this.this$0, (TunnelListFragment) this.L$1, continuation, 6);
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                return new TunnelManager$onCreate$1((ObservableTunnel) this.L$0, (TunnelListFragment) this.this$0, (ObservableTunnel) this.L$1, continuation, 7);
            case 8:
                return new TunnelManager$onCreate$1((ContentResolver) this.L$0, (Uri) this.this$0, (TunnelListFragment) this.L$1, continuation, 8);
            case 9:
                return new TunnelManager$onCreate$1((ObservableTunnel) this.L$1, (TunnelManager) this.L$0, continuation);
            case 10:
                TunnelManager$onCreate$1 tunnelManager$onCreate$1 = new TunnelManager$onCreate$1((TunnelManager) this.L$0, (Set) this.L$1, continuation);
                tunnelManager$onCreate$1.this$0 = obj;
                return tunnelManager$onCreate$1;
            case 11:
                return new TunnelManager$onCreate$1((ObservableTunnel) this.this$0, (Config) this.L$1, (TunnelManager) this.L$0, continuation);
            case 12:
                return new TunnelManager$onCreate$1((UpdateDownloadService) this.L$0, (String) this.this$0, (String) this.L$1, continuation, 12);
            default:
                return new TunnelManager$onCreate$1((Ref$ObjectRef) this.L$0, (ContentResolver) this.this$0, (Uri) this.L$1, continuation, 13);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.$r8$classId) {
            case 0:
                return ((TunnelManager$onCreate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((TunnelManager$onCreate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                return ((TunnelManager$onCreate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                return ((TunnelManager$onCreate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                return ((TunnelManager$onCreate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                return ((TunnelManager$onCreate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((TunnelManager$onCreate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((TunnelManager$onCreate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            case 8:
                return ((TunnelManager$onCreate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            case 9:
                return ((TunnelManager$onCreate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            case 10:
                return ((TunnelManager$onCreate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            case 11:
                return ((TunnelManager$onCreate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            case 12:
                return ((TunnelManager$onCreate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((TunnelManager$onCreate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:205:0x0373, code lost:
    
        if (r3 == r14) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x0598, code lost:
    
        if (r0.setConfigAsync(r2, r22) == r14) goto L259;
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x0740, code lost:
    
        if (r5 == r14) goto L333;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:258:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v16, types: [kotlin.ranges.IntProgression, kotlin.ranges.IntRange] */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.portal.wg.lite.activity.SettingsActivity$SettingsFragment$onCreatePreferences$5$1$$ExternalSyntheticLambda0] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object withContext;
        TunnelManager tunnelManager;
        Iterable<String> iterable;
        Object withContext2;
        Tunnel.State state;
        Object withContext3;
        Object configAsync;
        TunnelDetailFragmentBinding tunnelDetailFragmentBinding;
        Object create;
        TunnelEditorFragment tunnelEditorFragment;
        ObservableTunnel observableTunnel;
        Object withContext4;
        Object awaitInternal;
        KeyEvent.Callback callback;
        RecyclerView recyclerView;
        RecyclerView.ViewHolder findViewHolderForAdapterPosition;
        View view;
        MultiselectableRelativeLayout multiselectableRelativeLayout;
        RecyclerView recyclerView2;
        RecyclerView.ViewHolder findViewHolderForAdapterPosition2;
        Object withContext5;
        ObservableTunnel observableTunnel2;
        Object withContext6;
        Object backend;
        int i = this.$r8$classId;
        int i2 = 4;
        int i3 = 2;
        MultiselectableRelativeLayout multiselectableRelativeLayout2 = null;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        final int i4 = 0;
        Unit unit = Unit.INSTANCE;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        final int i5 = 1;
        switch (i) {
            case 0:
                TunnelManager tunnelManager2 = (TunnelManager) this.this$0;
                int i6 = this.label;
                try {
                    if (i6 != 0) {
                        if (i6 != 1) {
                            if (i6 == 2) {
                                iterable = (Iterable) this.L$1;
                                tunnelManager = (TunnelManager) this.L$0;
                                ResultKt.throwOnFailure(obj);
                                withContext2 = obj;
                                Intrinsics.checkNotNullExpressionValue(withContext2, "withContext(...)");
                                Collection collection = (Collection) withContext2;
                                tunnelManager.getClass();
                                for (String str : iterable) {
                                    if (collection.contains(str)) {
                                        state = Tunnel.State.UP;
                                    } else {
                                        state = Tunnel.State.DOWN;
                                    }
                                    tunnelManager.tunnelMap.add((Keyed) new ObservableTunnel(tunnelManager, str, null, state));
                                }
                                AwaitKt.launch$default(ResultKt.getApplicationScope(tunnelManager), null, new TunnelManager$onTunnelsLoaded$1(tunnelManager, z4 ? 1 : 0, i4), 3);
                                AwaitKt.launch$default(ResultKt.getApplicationScope(tunnelManager2), null, new TunnelManager$onTunnelsLoaded$1(tunnelManager2, z3 ? 1 : 0, i3), 3);
                                return unit;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        TunnelManager tunnelManager3 = (TunnelManager) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        tunnelManager = tunnelManager3;
                        withContext = obj;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        DefaultIoScheduler defaultIoScheduler = Dispatchers.IO;
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(tunnelManager2, z ? 1 : 0, i4);
                        this.L$0 = tunnelManager2;
                        this.label = 1;
                        withContext = AwaitKt.withContext(defaultIoScheduler, anonymousClass1, this);
                        if (withContext != coroutineSingletons) {
                            tunnelManager = tunnelManager2;
                        } else {
                            return coroutineSingletons;
                        }
                    }
                    iterable = (Iterable) withContext;
                    DefaultIoScheduler defaultIoScheduler2 = Dispatchers.IO;
                    Application$determineBackend$3$1 application$determineBackend$3$1 = new Application$determineBackend$3$1(i3, z2 ? 1 : 0, i5);
                    this.L$0 = tunnelManager;
                    this.L$1 = iterable;
                    this.label = 2;
                    withContext2 = AwaitKt.withContext(defaultIoScheduler2, application$determineBackend$3$1, this);
                    break;
                } catch (Throwable th) {
                    Log.e("AmneziaWG/TunnelManager", Log.getStackTraceString(th));
                    return unit;
                }
            case 1:
                Preference preference = (Preference) this.this$0;
                final Context context = (Context) this.L$0;
                final SettingsActivity.SettingsFragment settingsFragment = (SettingsActivity.SettingsFragment) this.L$1;
                int i7 = this.label;
                if (i7 != 0) {
                    if (i7 == 1) {
                        ResultKt.throwOnFailure(obj);
                        withContext3 = obj;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    withContext3 = AwaitKt.withContext(Dispatchers.IO, new Application$onCreate$2(context, z5 ? 1 : 0, 11), this);
                    if (withContext3 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                final UpdateChecker.ReleaseInfo releaseInfo = (UpdateChecker.ReleaseInfo) withContext3;
                preference.setEnabled(true);
                preference.setSummary(settingsFragment.getString(R.string.check_update_summary));
                if (releaseInfo != null) {
                    UpdateChecker.showUpdateNotification(context, releaseInfo);
                    MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(context);
                    AlertController.AlertParams alertParams = (AlertController.AlertParams) materialAlertDialogBuilder.P;
                    alertParams.mTitle = settingsFragment.getString(R.string.update_available_title);
                    alertParams.mMessage = settingsFragment.getString(R.string.update_available_text, releaseInfo.versionName);
                    materialAlertDialogBuilder.setPositiveButton(settingsFragment.getString(R.string.update_install_now), (SettingsActivity$SettingsFragment$onCreatePreferences$5$1$$ExternalSyntheticLambda0) new DialogInterface.OnClickListener() { // from class: com.portal.wg.lite.activity.SettingsActivity$SettingsFragment$onCreatePreferences$5$1$$ExternalSyntheticLambda0
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i8) {
                            int i9 = i4;
                            UpdateChecker.ReleaseInfo releaseInfo2 = releaseInfo;
                            Object obj2 = settingsFragment;
                            switch (i9) {
                                case 0:
                                    SettingsActivity.SettingsFragment settingsFragment2 = (SettingsActivity.SettingsFragment) obj2;
                                    String str2 = releaseInfo2.downloadUrl;
                                    Context requireContext = settingsFragment2.requireContext();
                                    LayoutInflater layoutInflater = settingsFragment2.mLayoutInflater;
                                    if (layoutInflater == null) {
                                        layoutInflater = settingsFragment2.onGetLayoutInflater(null);
                                        settingsFragment2.mLayoutInflater = layoutInflater;
                                    }
                                    View inflate = layoutInflater.inflate(R.layout.dialog_download_progress, (ViewGroup) null);
                                    ProgressBar progressBar = (ProgressBar) inflate.findViewById(R.id.download_progress_bar);
                                    TextView textView = (TextView) inflate.findViewById(R.id.download_status_text);
                                    MaterialAlertDialogBuilder materialAlertDialogBuilder2 = new MaterialAlertDialogBuilder(requireContext);
                                    String string = settingsFragment2.getString(R.string.update_downloading_title);
                                    AlertController.AlertParams alertParams2 = (AlertController.AlertParams) materialAlertDialogBuilder2.P;
                                    alertParams2.mTitle = string;
                                    alertParams2.mView = inflate;
                                    alertParams2.mCancelable = false;
                                    AlertDialog create2 = materialAlertDialogBuilder2.create();
                                    create2.show();
                                    UpdateProgress._state.setValue(UpdateProgress.State.Idle.INSTANCE);
                                    int i10 = UpdateDownloadService.$r8$clinit;
                                    AppCompatDelegateImpl.Api26Impl.start(requireContext, str2);
                                    AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(settingsFragment2), null, new TunnelManager$create$2(textView, progressBar, settingsFragment2, create2, requireContext, null), 3);
                                    return;
                                default:
                                    Context context2 = (Context) obj2;
                                    String publishedAt = releaseInfo2.publishedAt;
                                    Intrinsics.checkNotNullParameter(context2, "context");
                                    Intrinsics.checkNotNullParameter(publishedAt, "publishedAt");
                                    context2.getSharedPreferences("update_prefs", 0).edit().putString("skipped_published_at", publishedAt).apply();
                                    Object systemService = context2.getSystemService("notification");
                                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                                    ((NotificationManager) systemService).cancel(9002);
                                    return;
                            }
                        }
                    });
                    String string = settingsFragment.getString(R.string.update_skip);
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.portal.wg.lite.activity.SettingsActivity$SettingsFragment$onCreatePreferences$5$1$$ExternalSyntheticLambda0
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i8) {
                            int i9 = i5;
                            UpdateChecker.ReleaseInfo releaseInfo2 = releaseInfo;
                            Object obj2 = context;
                            switch (i9) {
                                case 0:
                                    SettingsActivity.SettingsFragment settingsFragment2 = (SettingsActivity.SettingsFragment) obj2;
                                    String str2 = releaseInfo2.downloadUrl;
                                    Context requireContext = settingsFragment2.requireContext();
                                    LayoutInflater layoutInflater = settingsFragment2.mLayoutInflater;
                                    if (layoutInflater == null) {
                                        layoutInflater = settingsFragment2.onGetLayoutInflater(null);
                                        settingsFragment2.mLayoutInflater = layoutInflater;
                                    }
                                    View inflate = layoutInflater.inflate(R.layout.dialog_download_progress, (ViewGroup) null);
                                    ProgressBar progressBar = (ProgressBar) inflate.findViewById(R.id.download_progress_bar);
                                    TextView textView = (TextView) inflate.findViewById(R.id.download_status_text);
                                    MaterialAlertDialogBuilder materialAlertDialogBuilder2 = new MaterialAlertDialogBuilder(requireContext);
                                    String string2 = settingsFragment2.getString(R.string.update_downloading_title);
                                    AlertController.AlertParams alertParams2 = (AlertController.AlertParams) materialAlertDialogBuilder2.P;
                                    alertParams2.mTitle = string2;
                                    alertParams2.mView = inflate;
                                    alertParams2.mCancelable = false;
                                    AlertDialog create2 = materialAlertDialogBuilder2.create();
                                    create2.show();
                                    UpdateProgress._state.setValue(UpdateProgress.State.Idle.INSTANCE);
                                    int i10 = UpdateDownloadService.$r8$clinit;
                                    AppCompatDelegateImpl.Api26Impl.start(requireContext, str2);
                                    AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(settingsFragment2), null, new TunnelManager$create$2(textView, progressBar, settingsFragment2, create2, requireContext, null), 3);
                                    return;
                                default:
                                    Context context2 = (Context) obj2;
                                    String publishedAt = releaseInfo2.publishedAt;
                                    Intrinsics.checkNotNullParameter(context2, "context");
                                    Intrinsics.checkNotNullParameter(publishedAt, "publishedAt");
                                    context2.getSharedPreferences("update_prefs", 0).edit().putString("skipped_published_at", publishedAt).apply();
                                    Object systemService = context2.getSystemService("notification");
                                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                                    ((NotificationManager) systemService).cancel(9002);
                                    return;
                            }
                        }
                    };
                    alertParams.mNegativeButtonText = string;
                    alertParams.mNegativeButtonListener = onClickListener;
                    materialAlertDialogBuilder.create().show();
                    return unit;
                }
                MaterialAlertDialogBuilder materialAlertDialogBuilder2 = new MaterialAlertDialogBuilder(context);
                AlertController.AlertParams alertParams2 = (AlertController.AlertParams) materialAlertDialogBuilder2.P;
                alertParams2.mTitle = settingsFragment.getString(R.string.check_update_title);
                alertParams2.mMessage = settingsFragment.getString(R.string.update_up_to_date);
                alertParams2.mPositiveButtonText = alertParams2.mContext.getText(android.R.string.ok);
                alertParams2.mPositiveButtonListener = null;
                materialAlertDialogBuilder2.create().show();
                return unit;
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                ConfigNamingDialogFragment configNamingDialogFragment = (ConfigNamingDialogFragment) this.this$0;
                int i8 = this.label;
                try {
                    if (i8 != 0) {
                        if (i8 == 1) {
                            ResultKt.throwOnFailure(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        String str2 = Application.USER_AGENT;
                        TunnelManager tunnelManager4 = ResultKt.getTunnelManager();
                        String str3 = (String) this.L$0;
                        Config config = configNamingDialogFragment.config;
                        this.label = 1;
                        if (tunnelManager4.create(str3, config, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    configNamingDialogFragment.dismissInternal(false, false);
                    return unit;
                } catch (Throwable th2) {
                    ((ConfigNamingDialogFragmentBinding) this.L$1).tunnelNameTextLayout.setError(th2.getMessage());
                    return unit;
                }
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                TunnelDetailFragmentBinding tunnelDetailFragmentBinding2 = (TunnelDetailFragmentBinding) this.this$0;
                int i9 = this.label;
                try {
                    if (i9 != 0) {
                        if (i9 == 1) {
                            TunnelDetailFragmentBinding tunnelDetailFragmentBinding3 = (TunnelDetailFragmentBinding) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            tunnelDetailFragmentBinding = tunnelDetailFragmentBinding3;
                            configAsync = obj;
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        ObservableTunnel observableTunnel3 = (ObservableTunnel) this.L$1;
                        this.L$0 = tunnelDetailFragmentBinding2;
                        this.label = 1;
                        configAsync = observableTunnel3.getConfigAsync(this);
                        if (configAsync == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        tunnelDetailFragmentBinding = tunnelDetailFragmentBinding2;
                    }
                    tunnelDetailFragmentBinding.setConfig((Config) configAsync);
                    return unit;
                } catch (Throwable unused) {
                    tunnelDetailFragmentBinding2.setConfig(null);
                    return unit;
                }
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                Config config2 = (Config) this.L$1;
                TunnelEditorFragment tunnelEditorFragment2 = (TunnelEditorFragment) this.this$0;
                int i10 = this.label;
                try {
                    try {
                        try {
                        } catch (Throwable th3) {
                            TunnelEditorFragment.access$onTunnelCreated(tunnelEditorFragment2, null, th3);
                            return unit;
                        }
                    } catch (Throwable th4) {
                        ObservableTunnel observableTunnel4 = tunnelEditorFragment2.tunnel;
                        Intrinsics.checkNotNull(observableTunnel4);
                        tunnelEditorFragment2.onConfigSaved(observableTunnel4, th4);
                        return unit;
                    }
                } catch (Throwable th5) {
                    ObservableTunnel observableTunnel5 = tunnelEditorFragment2.tunnel;
                    Intrinsics.checkNotNull(observableTunnel5);
                    this.label = 4;
                    if (TunnelEditorFragment.access$onTunnelRenamed(tunnelEditorFragment2, observableTunnel5, config2, th5, this) != coroutineSingletons) {
                        return unit;
                    }
                }
                if (i10 != 0) {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 != 3) {
                                if (i10 != 4) {
                                    if (i10 == 5) {
                                        ResultKt.throwOnFailure(obj);
                                        ObservableTunnel observableTunnel6 = tunnelEditorFragment2.tunnel;
                                        Intrinsics.checkNotNull(observableTunnel6);
                                        tunnelEditorFragment2.onConfigSaved(observableTunnel6, null);
                                        return unit;
                                    }
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj);
                                return unit;
                            }
                            ResultKt.throwOnFailure(obj);
                            return unit;
                        }
                        ResultKt.throwOnFailure(obj);
                        observableTunnel = tunnelEditorFragment2.tunnel;
                        Intrinsics.checkNotNull(observableTunnel);
                        this.label = 3;
                        if (TunnelEditorFragment.access$onTunnelRenamed(tunnelEditorFragment2, observableTunnel, config2, null, this) != coroutineSingletons) {
                            return unit;
                        }
                        return coroutineSingletons;
                    }
                    TunnelEditorFragment tunnelEditorFragment3 = (TunnelEditorFragment) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    tunnelEditorFragment = tunnelEditorFragment3;
                    create = obj;
                    TunnelEditorFragment.access$onTunnelCreated(tunnelEditorFragment, (ObservableTunnel) create, null);
                    return unit;
                }
                ResultKt.throwOnFailure(obj);
                ObservableTunnel observableTunnel7 = tunnelEditorFragment2.tunnel;
                if (observableTunnel7 == null) {
                    TunnelEditorFragmentBinding tunnelEditorFragmentBinding = tunnelEditorFragment2.binding;
                    Intrinsics.checkNotNull(tunnelEditorFragmentBinding);
                    Log.d("AmneziaWG/TunnelEditorFragment", "Attempting to create new tunnel " + tunnelEditorFragmentBinding.mName);
                    String str4 = Application.USER_AGENT;
                    TunnelManager tunnelManager5 = ResultKt.getTunnelManager();
                    TunnelEditorFragmentBinding tunnelEditorFragmentBinding2 = tunnelEditorFragment2.binding;
                    Intrinsics.checkNotNull(tunnelEditorFragmentBinding2);
                    String str5 = tunnelEditorFragmentBinding2.mName;
                    Intrinsics.checkNotNull(str5);
                    this.L$0 = tunnelEditorFragment2;
                    this.label = 1;
                    create = tunnelManager5.create(str5, config2, this);
                    if (create != coroutineSingletons) {
                        tunnelEditorFragment = tunnelEditorFragment2;
                        TunnelEditorFragment.access$onTunnelCreated(tunnelEditorFragment, (ObservableTunnel) create, null);
                        return unit;
                    }
                } else {
                    String str6 = observableTunnel7.name;
                    TunnelEditorFragmentBinding tunnelEditorFragmentBinding3 = tunnelEditorFragment2.binding;
                    Intrinsics.checkNotNull(tunnelEditorFragmentBinding3);
                    if (!Intrinsics.areEqual(str6, tunnelEditorFragmentBinding3.mName)) {
                        TunnelEditorFragmentBinding tunnelEditorFragmentBinding4 = tunnelEditorFragment2.binding;
                        Intrinsics.checkNotNull(tunnelEditorFragmentBinding4);
                        Log.d("AmneziaWG/TunnelEditorFragment", "Attempting to rename tunnel to " + tunnelEditorFragmentBinding4.mName);
                        ObservableTunnel observableTunnel8 = tunnelEditorFragment2.tunnel;
                        Intrinsics.checkNotNull(observableTunnel8);
                        TunnelEditorFragmentBinding tunnelEditorFragmentBinding5 = tunnelEditorFragment2.binding;
                        Intrinsics.checkNotNull(tunnelEditorFragmentBinding5);
                        String str7 = tunnelEditorFragmentBinding5.mName;
                        Intrinsics.checkNotNull(str7);
                        this.label = 2;
                        DefaultScheduler defaultScheduler = Dispatchers.Default;
                        if (AwaitKt.withContext(MainDispatcherLoader.dispatcher.immediate, new Application$onCreate$4((Object) str7, (Object) observableTunnel8, (Continuation) (z6 ? 1 : 0), 8), this) == coroutineSingletons) {
                        }
                        observableTunnel = tunnelEditorFragment2.tunnel;
                        Intrinsics.checkNotNull(observableTunnel);
                        this.label = 3;
                        if (TunnelEditorFragment.access$onTunnelRenamed(tunnelEditorFragment2, observableTunnel, config2, null, this) != coroutineSingletons) {
                        }
                    } else {
                        ObservableTunnel observableTunnel9 = tunnelEditorFragment2.tunnel;
                        Intrinsics.checkNotNull(observableTunnel9);
                        Log.d("AmneziaWG/TunnelEditorFragment", "Attempting to save config of " + observableTunnel9.name);
                        ObservableTunnel observableTunnel10 = tunnelEditorFragment2.tunnel;
                        Intrinsics.checkNotNull(observableTunnel10);
                        this.label = 5;
                        break;
                    }
                }
                return coroutineSingletons;
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                TunnelListFragment tunnelListFragment = (TunnelListFragment) this.L$0;
                int i11 = this.label;
                try {
                    if (i11 != 0) {
                        if (i11 == 1) {
                            ResultKt.throwOnFailure(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        ?? intProgression = new IntProgression(1000, 9999, 1);
                        Random.Default r7 = Random.Default;
                        try {
                            int nextInt = ResultKt.nextInt(intProgression);
                            String str8 = tunnelListFragment.getString(R.string.warp_tunnel_name) + nextInt;
                            String str9 = ((WarpGenerator.GenerationResult) this.this$0).config;
                            Charset UTF_8 = StandardCharsets.UTF_8;
                            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                            byte[] bytes = str9.getBytes(UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            Config parse = Config.parse(new ByteArrayInputStream(bytes));
                            Context context2 = (Context) this.L$1;
                            SharedPreferences sharedPreferences = context2.getSharedPreferences("global_split_tunnel", 0);
                            Set<String> set = EmptySet.INSTANCE;
                            Set<String> stringSet = sharedPreferences.getStringSet("selected_apps", set);
                            if (stringSet != null) {
                                set = stringSet;
                            }
                            Config buildConfigWithApps = GlobalSplitTunnel.buildConfigWithApps(parse, set, context2.getSharedPreferences("global_split_tunnel", 0).getBoolean("is_excluded", true));
                            String str10 = Application.USER_AGENT;
                            TunnelManager tunnelManager6 = ResultKt.getTunnelManager();
                            this.label = 1;
                            if (tunnelManager6.create(str8, buildConfigWithApps, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } catch (IllegalArgumentException e) {
                            throw new NoSuchElementException(e.getMessage());
                        }
                    }
                    String string2 = tunnelListFragment.getString(R.string.warp_success);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    tunnelListFragment.showSnackbar(string2);
                    return unit;
                } catch (Exception e2) {
                    String str11 = ErrorMessages.get(e2);
                    tunnelListFragment.showSnackbar(tunnelListFragment.getString(R.string.warp_error) + ": " + str11);
                    return unit;
                }
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                TunnelListFragment tunnelListFragment2 = (TunnelListFragment) this.L$1;
                Context context3 = (Context) this.L$0;
                int i12 = this.label;
                Continuation continuation = null;
                if (i12 != 0) {
                    if (i12 != 1) {
                        if (i12 == 2) {
                            ResultKt.throwOnFailure(obj);
                            return unit;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    withContext4 = obj;
                } else {
                    ResultKt.throwOnFailure(obj);
                    List list = WarpGenerator.MIRRORS;
                    this.label = 1;
                    withContext4 = AwaitKt.withContext(Dispatchers.IO, new VersionPreference.AnonymousClass1.C00011(context3, continuation, i2), this);
                    break;
                }
                WarpGenerator.GenerationResult generationResult = (WarpGenerator.GenerationResult) withContext4;
                ((AlertDialog) this.this$0).dismiss();
                if (generationResult.success && generationResult.config != null) {
                    DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                    HandlerContext handlerContext = MainDispatcherLoader.dispatcher;
                    TunnelManager$onCreate$1 tunnelManager$onCreate$1 = new TunnelManager$onCreate$1(tunnelListFragment2, generationResult, context3, continuation, 5);
                    this.label = 2;
                    if (AwaitKt.withContext(handlerContext, tunnelManager$onCreate$1, this) != coroutineSingletons) {
                        return unit;
                    }
                    return coroutineSingletons;
                }
                String str12 = generationResult.errorMessage;
                if (str12 == null) {
                    str12 = tunnelListFragment2.getString(R.string.warp_error);
                    Intrinsics.checkNotNullExpressionValue(str12, "getString(...)");
                }
                tunnelListFragment2.showSnackbar(str12);
                return unit;
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                TunnelListFragment tunnelListFragment3 = (TunnelListFragment) this.this$0;
                int i13 = this.label;
                if (i13 != 0) {
                    if (i13 == 1) {
                        ResultKt.throwOnFailure(obj);
                        awaitInternal = obj;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    String str13 = Application.USER_AGENT;
                    TunnelManager tunnelManager7 = ResultKt.getTunnelManager();
                    this.label = 1;
                    awaitInternal = tunnelManager7.tunnels.awaitInternal(this);
                    if (awaitInternal == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                ObservableSortedKeyedArrayList observableSortedKeyedArrayList = (ObservableSortedKeyedArrayList) awaitInternal;
                ObservableTunnel observableTunnel11 = (ObservableTunnel) this.L$0;
                if (observableTunnel11 != null) {
                    TunnelListFragmentBinding tunnelListFragmentBinding = tunnelListFragment3.binding;
                    if (tunnelListFragmentBinding != null && (recyclerView2 = tunnelListFragmentBinding.tunnelList) != null && (findViewHolderForAdapterPosition2 = recyclerView2.findViewHolderForAdapterPosition(observableSortedKeyedArrayList.indexOf(observableTunnel11))) != null) {
                        view = findViewHolderForAdapterPosition2.itemView;
                    } else {
                        view = null;
                    }
                    if (view instanceof MultiselectableRelativeLayout) {
                        multiselectableRelativeLayout = (MultiselectableRelativeLayout) view;
                    } else {
                        multiselectableRelativeLayout = null;
                    }
                    if (multiselectableRelativeLayout != null) {
                        if (multiselectableRelativeLayout.multiselected) {
                            multiselectableRelativeLayout.multiselected = false;
                            multiselectableRelativeLayout.refreshDrawableState();
                        }
                        multiselectableRelativeLayout.setActivated(true);
                    }
                }
                ObservableTunnel observableTunnel12 = (ObservableTunnel) this.L$1;
                if (observableTunnel12 != null) {
                    TunnelListFragmentBinding tunnelListFragmentBinding2 = tunnelListFragment3.binding;
                    if (tunnelListFragmentBinding2 != null && (recyclerView = tunnelListFragmentBinding2.tunnelList) != null && (findViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(observableSortedKeyedArrayList.indexOf(observableTunnel12))) != null) {
                        callback = findViewHolderForAdapterPosition.itemView;
                    } else {
                        callback = null;
                    }
                    if (callback instanceof MultiselectableRelativeLayout) {
                        multiselectableRelativeLayout2 = (MultiselectableRelativeLayout) callback;
                    }
                    if (multiselectableRelativeLayout2 != null) {
                        if (multiselectableRelativeLayout2.multiselected) {
                            multiselectableRelativeLayout2.multiselected = false;
                            multiselectableRelativeLayout2.refreshDrawableState();
                        }
                        multiselectableRelativeLayout2.setActivated(false);
                        return unit;
                    }
                    return unit;
                }
                return unit;
            case 8:
                Uri data = (Uri) this.this$0;
                ContentResolver contentResolver = (ContentResolver) this.L$0;
                TunnelListFragment tunnelListFragment4 = (TunnelListFragment) this.L$1;
                int i14 = this.label;
                try {
                    if (i14 != 0) {
                        if (i14 != 1) {
                            if (i14 == 2) {
                                ResultKt.throwOnFailure(obj);
                                return unit;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        withContext5 = obj;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        Intrinsics.checkNotNullParameter(data, "data");
                        String type = contentResolver.getType(data);
                        if (type != null && StringsKt__StringsKt.startsWith(type, "image/", false)) {
                            QrCodeFromFileScanner qrCodeFromFileScanner = new QrCodeFromFileScanner(contentResolver, new QRCodeReader());
                            this.label = 1;
                            withContext5 = AwaitKt.withContext(Dispatchers.Default, new Application$onCreate$2(qrCodeFromFileScanner, data, z7 ? 1 : 0, 9), this);
                            if (withContext5 == coroutineSingletons) {
                            }
                        } else {
                            TunnelListFragment$$ExternalSyntheticLambda4 tunnelListFragment$$ExternalSyntheticLambda4 = new TunnelListFragment$$ExternalSyntheticLambda4(tunnelListFragment4, 3);
                            this.label = 2;
                            Object withContext7 = AwaitKt.withContext(Dispatchers.IO, new TunnelImporter$importTunnel$2(contentResolver, data, tunnelListFragment$$ExternalSyntheticLambda4, null), this);
                            if (withContext7 != coroutineSingletons) {
                                withContext7 = unit;
                            }
                            if (withContext7 != coroutineSingletons) {
                                return unit;
                            }
                        }
                        return coroutineSingletons;
                    }
                    FragmentManagerImpl parentFragmentManager = tunnelListFragment4.getParentFragmentManager();
                    String str14 = ((Result) withContext5).text;
                    Intrinsics.checkNotNullExpressionValue(str14, "getText(...)");
                    ResultKt.importTunnel(parentFragmentManager, str14, new TunnelListFragment$$ExternalSyntheticLambda4(tunnelListFragment4, 2));
                    return unit;
                } catch (Exception e3) {
                    String str15 = ErrorMessages.get(e3);
                    String str16 = Application.USER_AGENT;
                    String string3 = ResultKt.get().getResources().getString(R.string.import_error, str15);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    Log.e("AmneziaWG/TunnelListFragment", string3, e3);
                    tunnelListFragment4.showSnackbar(string3);
                    return unit;
                }
            case 9:
                int i15 = this.label;
                if (i15 != 0) {
                    if (i15 == 1) {
                        observableTunnel2 = (ObservableTunnel) this.this$0;
                        ResultKt.throwOnFailure(obj);
                        withContext6 = obj;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    observableTunnel2 = (ObservableTunnel) this.L$1;
                    DefaultIoScheduler defaultIoScheduler3 = Dispatchers.IO;
                    TunnelManager$delete$2.AnonymousClass2 anonymousClass2 = new TunnelManager$delete$2.AnonymousClass2((TunnelManager) this.L$0, observableTunnel2, z8 ? 1 : 0, i5);
                    this.this$0 = observableTunnel2;
                    this.label = 1;
                    withContext6 = AwaitKt.withContext(defaultIoScheduler3, anonymousClass2, this);
                    if (withContext6 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                Config config3 = (Config) withContext6;
                observableTunnel2.config = config3;
                observableTunnel2.notifyPropertyChanged(6);
                Intrinsics.checkNotNull(config3);
                return config3;
            case 10:
                TunnelManager tunnelManager8 = (TunnelManager) this.L$0;
                CoroutineScope coroutineScope = (CoroutineScope) this.this$0;
                int i16 = this.label;
                try {
                    if (i16 != 0) {
                        if (i16 == 1) {
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    ObservableSortedKeyedArrayList observableSortedKeyedArrayList2 = tunnelManager8.tunnelMap;
                    Set set2 = (Set) this.L$1;
                    ArrayList arrayList = new ArrayList();
                    Iterator it = observableSortedKeyedArrayList2.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (set2.contains(((ObservableTunnel) next).name)) {
                            arrayList.add(next);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList));
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ObservableTunnel observableTunnel13 = (ObservableTunnel) it2.next();
                        DefaultIoScheduler defaultIoScheduler4 = Dispatchers.IO;
                        JobImpl jobImpl = new JobImpl();
                        defaultIoScheduler4.getClass();
                        arrayList2.add(AwaitKt.async$default(coroutineScope, ResultKt.plus(defaultIoScheduler4, jobImpl), new Application$onCreate$4((Object) tunnelManager8, (Object) observableTunnel13, (Continuation) (z9 ? 1 : 0), 10)));
                    }
                    this.this$0 = null;
                    this.label = 1;
                    Object awaitAll = AwaitKt.awaitAll(arrayList2, this);
                    if (awaitAll != coroutineSingletons) {
                        return awaitAll;
                    }
                    return coroutineSingletons;
                } catch (Throwable th6) {
                    return new Integer(Log.e("AmneziaWG/TunnelManager", Log.getStackTraceString(th6)));
                }
            case 11:
                Config config4 = (Config) this.L$1;
                ObservableTunnel observableTunnel14 = (ObservableTunnel) this.this$0;
                int i17 = this.label;
                if (i17 != 0) {
                    if (i17 == 1) {
                        ResultKt.throwOnFailure(obj);
                        backend = obj;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    String str17 = Application.USER_AGENT;
                    this.label = 1;
                    backend = ResultKt.getBackend(this);
                    if (backend == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                ((Backend) backend).setState(observableTunnel14.state, observableTunnel14, config4);
                FileConfigStore fileConfigStore = ((TunnelManager) this.L$0).configStore;
                String name = observableTunnel14.name;
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(config4, "config");
                Log.d("AmneziaWG/FileConfigStore", "Saving configuration for tunnel ".concat(name));
                File fileFor = fileConfigStore.fileFor(name);
                if (fileFor.isFile()) {
                    FileOutputStream fileOutputStream = new FileOutputStream(fileFor, false);
                    try {
                        String awgQuickString = config4.toAwgQuickString();
                        Intrinsics.checkNotNullExpressionValue(awgQuickString, "toAwgQuickString(...)");
                        Charset UTF_82 = StandardCharsets.UTF_8;
                        Intrinsics.checkNotNullExpressionValue(UTF_82, "UTF_8");
                        byte[] bytes2 = awgQuickString.getBytes(UTF_82);
                        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                        fileOutputStream.write(bytes2);
                        fileOutputStream.close();
                        return config4;
                    } catch (Throwable th7) {
                        try {
                            throw th7;
                        } catch (Throwable th8) {
                            ResultKt.closeFinally(fileOutputStream, th7);
                            throw th8;
                        }
                    }
                }
                throw new FileNotFoundException(fileConfigStore.context.getString(R.string.config_not_found_error, fileFor.getName()));
            case 12:
                UpdateDownloadService updateDownloadService = (UpdateDownloadService) this.L$0;
                int i18 = this.label;
                if (i18 != 0) {
                    if (i18 == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    String str18 = (String) this.this$0;
                    String str19 = (String) this.L$1;
                    this.label = 1;
                    if (UpdateDownloadService.access$download(updateDownloadService, str18, str19, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                updateDownloadService.stopSelf();
                return unit;
            default:
                int i19 = this.label;
                if (i19 != 0) {
                    if (i19 == 1) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                String str20 = Application.USER_AGENT;
                TunnelManager tunnelManager9 = ResultKt.getTunnelManager();
                String str21 = (String) ((Ref$ObjectRef) this.L$0).element;
                InputStream openInputStream = ((ContentResolver) this.this$0).openInputStream((Uri) this.L$1);
                Intrinsics.checkNotNull(openInputStream);
                Config parse2 = Config.parse(openInputStream);
                this.label = 1;
                Object create2 = tunnelManager9.create(str21, parse2, this);
                if (create2 != coroutineSingletons) {
                    return create2;
                }
                return coroutineSingletons;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TunnelManager$onCreate$1(ObservableTunnel observableTunnel, TunnelManager tunnelManager, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = 9;
        this.L$1 = observableTunnel;
        this.L$0 = tunnelManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TunnelManager$onCreate$1(TunnelManager tunnelManager, Set set, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = 10;
        this.L$0 = tunnelManager;
        this.L$1 = set;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TunnelManager$onCreate$1(TunnelManager tunnelManager, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = 0;
        this.this$0 = tunnelManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TunnelManager$onCreate$1(Object obj, Object obj2, Object obj3, Continuation continuation, int i) {
        super(2, continuation);
        this.$r8$classId = i;
        this.L$0 = obj;
        this.this$0 = obj2;
        this.L$1 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TunnelManager$onCreate$1(Object obj, Object obj2, Continuation continuation, int i) {
        super(2, continuation);
        this.$r8$classId = i;
        this.this$0 = obj;
        this.L$1 = obj2;
    }
}
