package com.portal.wg.lite.activity;

import android.content.ClipDescription;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.ActivityResultRegistry$2;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.WindowDecorActionBar;
import androidx.appcompat.view.ActionMode;
import androidx.collection.CircularArray;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.MenuHostHelper;
import androidx.core.view.inputmethod.InputConnectionCompat$$ExternalSyntheticLambda0;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textview.MaterialTextView;
import com.journeyapps.barcodescanner.ScanContract;
import com.portal.wg.lite.Application$onCreate$2;
import com.portal.wg.lite.R;
import com.portal.wg.lite.util.DownloadsFileSaver$DownloadsFile;
import com.portal.wg.lite.util.ErrorMessages;
import com.portal.wg.lite.util.NetworkState$$ExternalSyntheticLambda0;
import com.portal.wg.lite.util.QrCodeFromFileScanner;
import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.text.Charsets;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class LogViewerActivity extends AppCompatActivity {
    public static final ConcurrentHashMap LOGS;
    public static final Pattern THREADTIME_LINE;
    public QrCodeFromFileScanner binding;
    public final SynchronizedLazyImpl debugColor$delegate;
    public final SynchronizedLazyImpl defaultColor$delegate;
    public final SynchronizedLazyImpl errorColor$delegate;
    public final SynchronizedLazyImpl infoColor$delegate;
    public Uri lastUri;
    public LogEntryAdapter logAdapter;
    public RecyclerView recyclerView;
    public MenuItem saveButton;
    public final SynchronizedLazyImpl warningColor$delegate;
    public final CircularArray logLines = new CircularArray();
    public final CircularArray rawLogLines = new CircularArray();
    public final SynchronizedLazyImpl year$delegate = new SynchronizedLazyImpl(new NetworkState$$ExternalSyntheticLambda0(1));
    public final MenuHostHelper downloadsFileSaver = new MenuHostHelper(this, 18);

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class ExportedLogContentProvider extends ContentProvider {
        public static final /* synthetic */ int $r8$clinit = 0;

        public static byte[] logForUri(Uri uri) {
            String str;
            ConcurrentHashMap concurrentHashMap = LogViewerActivity.LOGS;
            List<String> pathSegments = uri.getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
            if (pathSegments.isEmpty()) {
                str = null;
            } else {
                str = pathSegments.get(pathSegments.size() - 1);
            }
            return (byte[]) concurrentHashMap.get(str);
        }

        @Override // android.content.ContentProvider
        public final int delete(Uri uri, String str, String[] strArr) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            return 0;
        }

        @Override // android.content.ContentProvider
        public final String[] getStreamTypes(Uri uri, String mimeTypeFilter) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(mimeTypeFilter, "mimeTypeFilter");
            String type = getType(uri);
            if (type == null || !ClipDescription.compareMimeTypes(type, mimeTypeFilter)) {
                return null;
            }
            return new String[]{type};
        }

        @Override // android.content.ContentProvider
        public final String getType(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            if (logForUri(uri) != null) {
                return "text/plain";
            }
            return null;
        }

        @Override // android.content.ContentProvider
        public final Uri insert(Uri uri, ContentValues contentValues) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            return null;
        }

        @Override // android.content.ContentProvider
        public final boolean onCreate() {
            return true;
        }

        @Override // android.content.ContentProvider
        public final ParcelFileDescriptor openFile(Uri uri, String mode) {
            byte[] logForUri;
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(mode, "mode");
            if (!mode.equals("r") || (logForUri = logForUri(uri)) == null) {
                return null;
            }
            return openPipeHelper(uri, "text/plain", null, logForUri, new Object());
        }

        @Override // android.content.ContentProvider
        public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            if (logForUri(uri) != null) {
                MatrixCursor matrixCursor = new MatrixCursor(new String[]{"_display_name", "_size"}, 1);
                matrixCursor.addRow(new Object[]{"amneziawg-log.txt", Long.valueOf(r1.length)});
                return matrixCursor;
            }
            return null;
        }

        @Override // android.content.ContentProvider
        public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            return 0;
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class LogEntryAdapter extends ActionMode {

        /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
        /* loaded from: classes.dex */
        public final class ViewHolder extends RecyclerView.ViewHolder {
            public boolean isSingleLine;
            public final View layout;

            public ViewHolder(View view) {
                super(view);
                this.layout = view;
                this.isSingleLine = true;
            }
        }

        public LogEntryAdapter() {
        }

        @Override // androidx.appcompat.view.ActionMode
        public final int getItemCount() {
            return LogViewerActivity.this.logLines.size();
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x0092, code lost:
        
            if (r5.equals("V") == false) goto L75;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x00d6, code lost:
        
            r0 = ((java.lang.Number) r0.debugColor$delegate.getValue()).intValue();
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00c7, code lost:
        
            if (r5.equals("D") == false) goto L75;
         */
        @Override // androidx.appcompat.view.ActionMode
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            SpannableString spannableString;
            int intValue;
            ViewHolder viewHolder2 = (ViewHolder) viewHolder;
            LogViewerActivity logViewerActivity = LogViewerActivity.this;
            CircularArray circularArray = logViewerActivity.logLines;
            LogLine logLine = (LogLine) circularArray.get(i);
            String str = logLine.tag;
            if (i > 0 && ((LogLine) circularArray.get(i - 1)).tag.equals(str)) {
                spannableString = new SpannableString(logLine.msg);
            } else {
                spannableString = new SpannableString(str + ": " + logLine.msg);
                spannableString.setSpan(new StyleSpan(1), 0, str.concat(":").length(), 33);
                String str2 = logLine.level;
                int hashCode = str2.hashCode();
                if (hashCode != 68) {
                    if (hashCode != 69) {
                        if (hashCode != 73) {
                            if (hashCode != 86) {
                                if (hashCode == 87 && str2.equals("W")) {
                                    intValue = ((Number) logViewerActivity.warningColor$delegate.getValue()).intValue();
                                }
                            }
                            intValue = ((Number) logViewerActivity.defaultColor$delegate.getValue()).intValue();
                        } else {
                            if (str2.equals("I")) {
                                intValue = ((Number) logViewerActivity.infoColor$delegate.getValue()).intValue();
                            }
                            intValue = ((Number) logViewerActivity.defaultColor$delegate.getValue()).intValue();
                        }
                    } else {
                        if (str2.equals("E")) {
                            intValue = ((Number) logViewerActivity.errorColor$delegate.getValue()).intValue();
                        }
                        intValue = ((Number) logViewerActivity.defaultColor$delegate.getValue()).intValue();
                    }
                }
                spannableString.setSpan(new ForegroundColorSpan(intValue), 0, str.concat(":").length(), 33);
            }
            View view = viewHolder2.layout;
            ((MaterialTextView) view.findViewById(R.id.log_date)).setText(String.valueOf(logLine.time));
            MaterialTextView materialTextView = (MaterialTextView) view.findViewById(R.id.log_msg);
            materialTextView.setSingleLine();
            materialTextView.setText(spannableString);
            materialTextView.setOnClickListener(new LogViewerActivity$$ExternalSyntheticLambda1(materialTextView, 1, viewHolder2));
        }

        @Override // androidx.appcompat.view.ActionMode
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.log_viewer_entry, viewGroup, false);
            Intrinsics.checkNotNull(inflate);
            return new ViewHolder(inflate);
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class LogLine {
        public final String level;
        public String msg;
        public final int pid;
        public final String tag;
        public final int tid;
        public final Date time;

        public LogLine(int i, int i2, Date date, String str, String str2, String str3) {
            this.pid = i;
            this.tid = i2;
            this.time = date;
            this.level = str;
            this.tag = str2;
            this.msg = str3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LogLine)) {
                return false;
            }
            LogLine logLine = (LogLine) obj;
            if (this.pid == logLine.pid && this.tid == logLine.tid && Intrinsics.areEqual(this.time, logLine.time) && Intrinsics.areEqual(this.level, logLine.level) && Intrinsics.areEqual(this.tag, logLine.tag) && Intrinsics.areEqual(this.msg, logLine.msg)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode;
            int hashCode2 = (Integer.hashCode(this.tid) + (Integer.hashCode(this.pid) * 31)) * 31;
            Date date = this.time;
            if (date == null) {
                hashCode = 0;
            } else {
                hashCode = date.hashCode();
            }
            return this.msg.hashCode() + ((this.tag.hashCode() + ((this.level.hashCode() + ((hashCode2 + hashCode) * 31)) * 31)) * 31);
        }

        public final String toString() {
            return "LogLine(pid=" + this.pid + ", tid=" + this.tid + ", time=" + this.time + ", level=" + this.level + ", tag=" + this.tag + ", msg=" + this.msg + ")";
        }
    }

    static {
        Pattern compile = Pattern.compile("^(\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}.\\d{3})(?:\\s+[0-9A-Za-z]+)?\\s+(\\d+)\\s+(\\d+)\\s+([A-Z])\\s+(.+?)\\s*: (.*)$");
        Intrinsics.checkNotNullExpressionValue(compile, "compile(...)");
        THREADTIME_LINE = compile;
        LOGS = new ConcurrentHashMap();
    }

    public LogViewerActivity() {
        final int i = 0;
        this.defaultColor$delegate = new SynchronizedLazyImpl(new Function0(this) { // from class: com.portal.wg.lite.activity.LogViewerActivity$$ExternalSyntheticLambda3
            public final /* synthetic */ LogViewerActivity f$0;

            {
                this.f$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2;
                int i3 = i;
                LogViewerActivity logViewerActivity = this.f$0;
                switch (i3) {
                    case 0:
                        Pattern pattern = LogViewerActivity.THREADTIME_LINE;
                        TypedValue typedValue = new TypedValue();
                        logViewerActivity.getTheme().resolveAttribute(R.attr.colorOnSurface, typedValue, true);
                        i2 = typedValue.data;
                        break;
                    case 1:
                        Pattern pattern2 = LogViewerActivity.THREADTIME_LINE;
                        Resources resources = logViewerActivity.getResources();
                        Resources.Theme theme = logViewerActivity.getTheme();
                        ThreadLocal threadLocal = ResourcesCompat.sTempTypedValue;
                        i2 = ResourcesCompat.Api23Impl.getColor(resources, R.color.debug_tag_color, theme);
                        break;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        Pattern pattern3 = LogViewerActivity.THREADTIME_LINE;
                        Resources resources2 = logViewerActivity.getResources();
                        Resources.Theme theme2 = logViewerActivity.getTheme();
                        ThreadLocal threadLocal2 = ResourcesCompat.sTempTypedValue;
                        i2 = ResourcesCompat.Api23Impl.getColor(resources2, R.color.error_tag_color, theme2);
                        break;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        Pattern pattern4 = LogViewerActivity.THREADTIME_LINE;
                        Resources resources3 = logViewerActivity.getResources();
                        Resources.Theme theme3 = logViewerActivity.getTheme();
                        ThreadLocal threadLocal3 = ResourcesCompat.sTempTypedValue;
                        i2 = ResourcesCompat.Api23Impl.getColor(resources3, R.color.info_tag_color, theme3);
                        break;
                    default:
                        Pattern pattern5 = LogViewerActivity.THREADTIME_LINE;
                        Resources resources4 = logViewerActivity.getResources();
                        Resources.Theme theme4 = logViewerActivity.getTheme();
                        ThreadLocal threadLocal4 = ResourcesCompat.sTempTypedValue;
                        i2 = ResourcesCompat.Api23Impl.getColor(resources4, R.color.warning_tag_color, theme4);
                        break;
                }
                return Integer.valueOf(i2);
            }
        });
        final int i2 = 1;
        this.debugColor$delegate = new SynchronizedLazyImpl(new Function0(this) { // from class: com.portal.wg.lite.activity.LogViewerActivity$$ExternalSyntheticLambda3
            public final /* synthetic */ LogViewerActivity f$0;

            {
                this.f$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i22;
                int i3 = i2;
                LogViewerActivity logViewerActivity = this.f$0;
                switch (i3) {
                    case 0:
                        Pattern pattern = LogViewerActivity.THREADTIME_LINE;
                        TypedValue typedValue = new TypedValue();
                        logViewerActivity.getTheme().resolveAttribute(R.attr.colorOnSurface, typedValue, true);
                        i22 = typedValue.data;
                        break;
                    case 1:
                        Pattern pattern2 = LogViewerActivity.THREADTIME_LINE;
                        Resources resources = logViewerActivity.getResources();
                        Resources.Theme theme = logViewerActivity.getTheme();
                        ThreadLocal threadLocal = ResourcesCompat.sTempTypedValue;
                        i22 = ResourcesCompat.Api23Impl.getColor(resources, R.color.debug_tag_color, theme);
                        break;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        Pattern pattern3 = LogViewerActivity.THREADTIME_LINE;
                        Resources resources2 = logViewerActivity.getResources();
                        Resources.Theme theme2 = logViewerActivity.getTheme();
                        ThreadLocal threadLocal2 = ResourcesCompat.sTempTypedValue;
                        i22 = ResourcesCompat.Api23Impl.getColor(resources2, R.color.error_tag_color, theme2);
                        break;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        Pattern pattern4 = LogViewerActivity.THREADTIME_LINE;
                        Resources resources3 = logViewerActivity.getResources();
                        Resources.Theme theme3 = logViewerActivity.getTheme();
                        ThreadLocal threadLocal3 = ResourcesCompat.sTempTypedValue;
                        i22 = ResourcesCompat.Api23Impl.getColor(resources3, R.color.info_tag_color, theme3);
                        break;
                    default:
                        Pattern pattern5 = LogViewerActivity.THREADTIME_LINE;
                        Resources resources4 = logViewerActivity.getResources();
                        Resources.Theme theme4 = logViewerActivity.getTheme();
                        ThreadLocal threadLocal4 = ResourcesCompat.sTempTypedValue;
                        i22 = ResourcesCompat.Api23Impl.getColor(resources4, R.color.warning_tag_color, theme4);
                        break;
                }
                return Integer.valueOf(i22);
            }
        });
        final int i3 = 2;
        this.errorColor$delegate = new SynchronizedLazyImpl(new Function0(this) { // from class: com.portal.wg.lite.activity.LogViewerActivity$$ExternalSyntheticLambda3
            public final /* synthetic */ LogViewerActivity f$0;

            {
                this.f$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i22;
                int i32 = i3;
                LogViewerActivity logViewerActivity = this.f$0;
                switch (i32) {
                    case 0:
                        Pattern pattern = LogViewerActivity.THREADTIME_LINE;
                        TypedValue typedValue = new TypedValue();
                        logViewerActivity.getTheme().resolveAttribute(R.attr.colorOnSurface, typedValue, true);
                        i22 = typedValue.data;
                        break;
                    case 1:
                        Pattern pattern2 = LogViewerActivity.THREADTIME_LINE;
                        Resources resources = logViewerActivity.getResources();
                        Resources.Theme theme = logViewerActivity.getTheme();
                        ThreadLocal threadLocal = ResourcesCompat.sTempTypedValue;
                        i22 = ResourcesCompat.Api23Impl.getColor(resources, R.color.debug_tag_color, theme);
                        break;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        Pattern pattern3 = LogViewerActivity.THREADTIME_LINE;
                        Resources resources2 = logViewerActivity.getResources();
                        Resources.Theme theme2 = logViewerActivity.getTheme();
                        ThreadLocal threadLocal2 = ResourcesCompat.sTempTypedValue;
                        i22 = ResourcesCompat.Api23Impl.getColor(resources2, R.color.error_tag_color, theme2);
                        break;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        Pattern pattern4 = LogViewerActivity.THREADTIME_LINE;
                        Resources resources3 = logViewerActivity.getResources();
                        Resources.Theme theme3 = logViewerActivity.getTheme();
                        ThreadLocal threadLocal3 = ResourcesCompat.sTempTypedValue;
                        i22 = ResourcesCompat.Api23Impl.getColor(resources3, R.color.info_tag_color, theme3);
                        break;
                    default:
                        Pattern pattern5 = LogViewerActivity.THREADTIME_LINE;
                        Resources resources4 = logViewerActivity.getResources();
                        Resources.Theme theme4 = logViewerActivity.getTheme();
                        ThreadLocal threadLocal4 = ResourcesCompat.sTempTypedValue;
                        i22 = ResourcesCompat.Api23Impl.getColor(resources4, R.color.warning_tag_color, theme4);
                        break;
                }
                return Integer.valueOf(i22);
            }
        });
        final int i4 = 3;
        this.infoColor$delegate = new SynchronizedLazyImpl(new Function0(this) { // from class: com.portal.wg.lite.activity.LogViewerActivity$$ExternalSyntheticLambda3
            public final /* synthetic */ LogViewerActivity f$0;

            {
                this.f$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i22;
                int i32 = i4;
                LogViewerActivity logViewerActivity = this.f$0;
                switch (i32) {
                    case 0:
                        Pattern pattern = LogViewerActivity.THREADTIME_LINE;
                        TypedValue typedValue = new TypedValue();
                        logViewerActivity.getTheme().resolveAttribute(R.attr.colorOnSurface, typedValue, true);
                        i22 = typedValue.data;
                        break;
                    case 1:
                        Pattern pattern2 = LogViewerActivity.THREADTIME_LINE;
                        Resources resources = logViewerActivity.getResources();
                        Resources.Theme theme = logViewerActivity.getTheme();
                        ThreadLocal threadLocal = ResourcesCompat.sTempTypedValue;
                        i22 = ResourcesCompat.Api23Impl.getColor(resources, R.color.debug_tag_color, theme);
                        break;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        Pattern pattern3 = LogViewerActivity.THREADTIME_LINE;
                        Resources resources2 = logViewerActivity.getResources();
                        Resources.Theme theme2 = logViewerActivity.getTheme();
                        ThreadLocal threadLocal2 = ResourcesCompat.sTempTypedValue;
                        i22 = ResourcesCompat.Api23Impl.getColor(resources2, R.color.error_tag_color, theme2);
                        break;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        Pattern pattern4 = LogViewerActivity.THREADTIME_LINE;
                        Resources resources3 = logViewerActivity.getResources();
                        Resources.Theme theme3 = logViewerActivity.getTheme();
                        ThreadLocal threadLocal3 = ResourcesCompat.sTempTypedValue;
                        i22 = ResourcesCompat.Api23Impl.getColor(resources3, R.color.info_tag_color, theme3);
                        break;
                    default:
                        Pattern pattern5 = LogViewerActivity.THREADTIME_LINE;
                        Resources resources4 = logViewerActivity.getResources();
                        Resources.Theme theme4 = logViewerActivity.getTheme();
                        ThreadLocal threadLocal4 = ResourcesCompat.sTempTypedValue;
                        i22 = ResourcesCompat.Api23Impl.getColor(resources4, R.color.warning_tag_color, theme4);
                        break;
                }
                return Integer.valueOf(i22);
            }
        });
        final int i5 = 4;
        this.warningColor$delegate = new SynchronizedLazyImpl(new Function0(this) { // from class: com.portal.wg.lite.activity.LogViewerActivity$$ExternalSyntheticLambda3
            public final /* synthetic */ LogViewerActivity f$0;

            {
                this.f$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i22;
                int i32 = i5;
                LogViewerActivity logViewerActivity = this.f$0;
                switch (i32) {
                    case 0:
                        Pattern pattern = LogViewerActivity.THREADTIME_LINE;
                        TypedValue typedValue = new TypedValue();
                        logViewerActivity.getTheme().resolveAttribute(R.attr.colorOnSurface, typedValue, true);
                        i22 = typedValue.data;
                        break;
                    case 1:
                        Pattern pattern2 = LogViewerActivity.THREADTIME_LINE;
                        Resources resources = logViewerActivity.getResources();
                        Resources.Theme theme = logViewerActivity.getTheme();
                        ThreadLocal threadLocal = ResourcesCompat.sTempTypedValue;
                        i22 = ResourcesCompat.Api23Impl.getColor(resources, R.color.debug_tag_color, theme);
                        break;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        Pattern pattern3 = LogViewerActivity.THREADTIME_LINE;
                        Resources resources2 = logViewerActivity.getResources();
                        Resources.Theme theme2 = logViewerActivity.getTheme();
                        ThreadLocal threadLocal2 = ResourcesCompat.sTempTypedValue;
                        i22 = ResourcesCompat.Api23Impl.getColor(resources2, R.color.error_tag_color, theme2);
                        break;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        Pattern pattern4 = LogViewerActivity.THREADTIME_LINE;
                        Resources resources3 = logViewerActivity.getResources();
                        Resources.Theme theme3 = logViewerActivity.getTheme();
                        ThreadLocal threadLocal3 = ResourcesCompat.sTempTypedValue;
                        i22 = ResourcesCompat.Api23Impl.getColor(resources3, R.color.info_tag_color, theme3);
                        break;
                    default:
                        Pattern pattern5 = LogViewerActivity.THREADTIME_LINE;
                        Resources resources4 = logViewerActivity.getResources();
                        Resources.Theme theme4 = logViewerActivity.getTheme();
                        ThreadLocal threadLocal4 = ResourcesCompat.sTempTypedValue;
                        i22 = ResourcesCompat.Api23Impl.getColor(resources4, R.color.warning_tag_color, theme4);
                        break;
                }
                return Integer.valueOf(i22);
            }
        });
    }

    public static final LogLine access$parseLine(LogViewerActivity logViewerActivity, String str) {
        Matcher matcher = THREADTIME_LINE.matcher(str);
        Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
        Date date = null;
        if (!matcher.matches()) {
            return null;
        }
        String group = matcher.group(2);
        Intrinsics.checkNotNull(group);
        int parseInt = Integer.parseInt(group);
        String group2 = matcher.group(3);
        Intrinsics.checkNotNull(group2);
        int parseInt2 = Integer.parseInt(group2);
        String group3 = matcher.group(1);
        Intrinsics.checkNotNull(group3);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
        try {
            date = simpleDateFormat.parse(((String) logViewerActivity.year$delegate.getValue()) + "-" + group3);
        } catch (ParseException unused) {
        }
        String group4 = matcher.group(4);
        Intrinsics.checkNotNull(group4);
        String group5 = matcher.group(5);
        Intrinsics.checkNotNull(group5);
        String group6 = matcher.group(6);
        Intrinsics.checkNotNull(group6);
        return new LogLine(parseInt, parseInt2, date, group4, group5, group6);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Type inference failed for: r6v5, types: [byte[], java.lang.Object, java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable access$rawLogBytes(LogViewerActivity logViewerActivity, ContinuationImpl continuationImpl) {
        LogViewerActivity$rawLogBytes$1 logViewerActivity$rawLogBytes$1;
        int i;
        StringBuilder sb;
        if (continuationImpl instanceof LogViewerActivity$rawLogBytes$1) {
            logViewerActivity$rawLogBytes$1 = (LogViewerActivity$rawLogBytes$1) continuationImpl;
            int i2 = logViewerActivity$rawLogBytes$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                logViewerActivity$rawLogBytes$1.label = i2 - Integer.MIN_VALUE;
                Object obj = logViewerActivity$rawLogBytes$1.result;
                i = logViewerActivity$rawLogBytes$1.label;
                if (i == 0) {
                    if (i == 1) {
                        sb = logViewerActivity$rawLogBytes$1.L$0;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    StringBuilder sb2 = new StringBuilder();
                    DefaultIoScheduler defaultIoScheduler = Dispatchers.IO;
                    Application$onCreate$2 application$onCreate$2 = new Application$onCreate$2(logViewerActivity, sb2, null, 3);
                    logViewerActivity$rawLogBytes$1.L$0 = sb2;
                    logViewerActivity$rawLogBytes$1.label = 1;
                    Object withContext = AwaitKt.withContext(defaultIoScheduler, application$onCreate$2, logViewerActivity$rawLogBytes$1);
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (withContext == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    sb = sb2;
                }
                String sb3 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
                ?? bytes = sb3.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                return bytes;
            }
        }
        logViewerActivity$rawLogBytes$1 = new LogViewerActivity$rawLogBytes$1(logViewerActivity, continuationImpl);
        Object obj2 = logViewerActivity$rawLogBytes$1.result;
        i = logViewerActivity$rawLogBytes$1.label;
        if (i == 0) {
        }
        String sb32 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb32, "toString(...)");
        ?? bytes2 = sb32.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        return bytes2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$saveLog(LogViewerActivity logViewerActivity, ContinuationImpl continuationImpl) {
        LogViewerActivity$saveLog$1 logViewerActivity$saveLog$1;
        int i;
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        MenuItem menuItem;
        Object obj;
        String string;
        int i2;
        String str;
        if (continuationImpl instanceof LogViewerActivity$saveLog$1) {
            logViewerActivity$saveLog$1 = (LogViewerActivity$saveLog$1) continuationImpl;
            int i3 = logViewerActivity$saveLog$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                logViewerActivity$saveLog$1.label = i3 - Integer.MIN_VALUE;
                Object obj2 = logViewerActivity$saveLog$1.result;
                i = logViewerActivity$saveLog$1.label;
                if (i == 0) {
                    if (i == 1) {
                        Ref$ObjectRef ref$ObjectRef3 = logViewerActivity$saveLog$1.L$1;
                        ref$ObjectRef = logViewerActivity$saveLog$1.L$0;
                        ResultKt.throwOnFailure(obj2);
                        ref$ObjectRef2 = ref$ObjectRef3;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj2);
                    ?? obj3 = new Object();
                    ?? obj4 = new Object();
                    DefaultIoScheduler defaultIoScheduler = Dispatchers.IO;
                    LogViewerActivity$saveLog$2 logViewerActivity$saveLog$2 = new LogViewerActivity$saveLog$2(obj4, logViewerActivity, obj3, null);
                    logViewerActivity$saveLog$1.L$0 = obj3;
                    logViewerActivity$saveLog$1.L$1 = obj4;
                    logViewerActivity$saveLog$1.label = 1;
                    Object withContext = AwaitKt.withContext(defaultIoScheduler, logViewerActivity$saveLog$2, logViewerActivity$saveLog$1);
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (withContext == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    ref$ObjectRef = obj3;
                    ref$ObjectRef2 = obj4;
                }
                menuItem = logViewerActivity.saveButton;
                if (menuItem != null) {
                    menuItem.setEnabled(true);
                }
                obj = ref$ObjectRef2.element;
                Unit unit = Unit.INSTANCE;
                if (obj != null) {
                    return unit;
                }
                View findViewById = logViewerActivity.findViewById(android.R.id.content);
                Object obj5 = ref$ObjectRef.element;
                if (obj5 == null) {
                    DownloadsFileSaver$DownloadsFile downloadsFileSaver$DownloadsFile = (DownloadsFileSaver$DownloadsFile) ref$ObjectRef2.element;
                    if (downloadsFileSaver$DownloadsFile != null) {
                        str = downloadsFileSaver$DownloadsFile.fileName;
                    } else {
                        str = null;
                    }
                    string = logViewerActivity.getString(R.string.log_export_success, str);
                } else {
                    Object obj6 = ErrorMessages.BCE_REASON_MAP;
                    string = logViewerActivity.getString(R.string.log_export_error, ErrorMessages.get((Throwable) obj5));
                }
                if (ref$ObjectRef.element == null) {
                    i2 = -1;
                } else {
                    i2 = 0;
                }
                Snackbar make = Snackbar.make(findViewById, string, i2);
                QrCodeFromFileScanner qrCodeFromFileScanner = logViewerActivity.binding;
                if (qrCodeFromFileScanner != null) {
                    make.setAnchorView((FloatingActionButton) qrCodeFromFileScanner.reader);
                    make.show();
                    return unit;
                }
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                throw null;
            }
        }
        logViewerActivity$saveLog$1 = new LogViewerActivity$saveLog$1(logViewerActivity, continuationImpl);
        Object obj22 = logViewerActivity$saveLog$1.result;
        i = logViewerActivity$saveLog$1.label;
        if (i == 0) {
        }
        menuItem = logViewerActivity.saveButton;
        if (menuItem != null) {
        }
        obj = ref$ObjectRef2.element;
        Unit unit2 = Unit.INSTANCE;
        if (obj != null) {
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        View view;
        View view2;
        int activityThemeRes = ResultKt.getActivityThemeRes(this);
        if (activityThemeRes != 0) {
            setTheme(activityThemeRes);
        }
        super.onCreate(bundle);
        Continuation continuation = null;
        View inflate = getLayoutInflater().inflate(R.layout.log_viewer_activity, (ViewGroup) null, false);
        boolean z = inflate instanceof ViewGroup;
        int i = R.id.recycler_view;
        if (z) {
            ViewGroup viewGroup = (ViewGroup) inflate;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                view = viewGroup.getChildAt(i2).findViewById(R.id.recycler_view);
                if (view != null) {
                    break;
                }
            }
        }
        view = null;
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView != null) {
            i = R.id.share_fab;
            if (z) {
                ViewGroup viewGroup2 = (ViewGroup) inflate;
                int childCount2 = viewGroup2.getChildCount();
                for (int i3 = 0; i3 < childCount2; i3++) {
                    view2 = viewGroup2.getChildAt(i3).findViewById(R.id.share_fab);
                    if (view2 != null) {
                        break;
                    }
                }
            }
            view2 = null;
            FloatingActionButton floatingActionButton = (FloatingActionButton) view2;
            if (floatingActionButton != null) {
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) inflate;
                this.binding = new QrCodeFromFileScanner(coordinatorLayout, recyclerView, floatingActionButton);
                setContentView(coordinatorLayout);
                WindowDecorActionBar supportActionBar = getSupportActionBar();
                if (supportActionBar != null) {
                    supportActionBar.setDisplayHomeAsUpEnabled(true);
                }
                this.logAdapter = new LogEntryAdapter();
                QrCodeFromFileScanner qrCodeFromFileScanner = this.binding;
                if (qrCodeFromFileScanner != null) {
                    RecyclerView recyclerView2 = (RecyclerView) qrCodeFromFileScanner.contentResolver;
                    this.recyclerView = recyclerView2;
                    recyclerView2.getContext();
                    recyclerView2.setLayoutManager(new LinearLayoutManager(1));
                    LogEntryAdapter logEntryAdapter = this.logAdapter;
                    if (logEntryAdapter != null) {
                        recyclerView2.setAdapter(logEntryAdapter);
                        recyclerView2.addItemDecoration(new DividerItemDecoration(recyclerView2.getContext()));
                        AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.IO, new LogViewerActivity$onCreate$2(this, continuation, 0), 2);
                        ActivityResultLauncher registerForActivityResult = registerForActivityResult(new InputConnectionCompat$$ExternalSyntheticLambda0(3, this), new ScanContract(4));
                        QrCodeFromFileScanner qrCodeFromFileScanner2 = this.binding;
                        if (qrCodeFromFileScanner2 != null) {
                            ((FloatingActionButton) qrCodeFromFileScanner2.reader).setOnClickListener(new LogViewerActivity$$ExternalSyntheticLambda1(this, 0, (ActivityResultRegistry$2) registerForActivityResult));
                            return;
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            throw null;
                        }
                    }
                    Intrinsics.throwUninitializedPropertyAccessException("logAdapter");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                throw null;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        getMenuInflater().inflate(R.menu.log_viewer, menu);
        this.saveButton = menu.findItem(R.id.save_log);
        return true;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        int itemId = item.getItemId();
        if (itemId == 16908332) {
            finish();
            return true;
        }
        if (itemId == R.id.save_log) {
            MenuItem menuItem = this.saveButton;
            if (menuItem != null) {
                menuItem.setEnabled(false);
            }
            AwaitKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, new LogViewerActivity$onCreate$2(this, null, 1), 3);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    public final void revokeLastUri() {
        String str;
        Uri uri = this.lastUri;
        if (uri != null) {
            List<String> pathSegments = uri.getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
            if (pathSegments.isEmpty()) {
                str = null;
            } else {
                str = pathSegments.get(pathSegments.size() - 1);
            }
            ConcurrentHashMap concurrentHashMap = LOGS;
            if (!(concurrentHashMap instanceof KMappedMarker)) {
                concurrentHashMap.remove(str);
                revokeUriPermission(uri, 1);
                this.lastUri = null;
                return;
            }
            TypeIntrinsics.throwCce(concurrentHashMap, "kotlin.collections.MutableMap");
            throw null;
        }
    }
}
