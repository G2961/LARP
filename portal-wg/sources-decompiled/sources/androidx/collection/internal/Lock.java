package androidx.collection.internal;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.WeakListener;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.emoji2.text.TypefaceEmojiSpan;
import androidx.emoji2.viewsintegration.EmojiInputConnection;
import androidx.fragment.app.FragmentManagerViewModel;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider$Factory;
import androidx.loader.app.LoaderManagerImpl$LoaderViewModel;
import androidx.preference.EditTextPreference;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback;
import com.portal.wg.lite.R;
import java.lang.ref.ReferenceQueue;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class Lock implements MenuPresenter.Callback, ViewModelProvider$Factory, ProfileInstaller$DiagnosticsCallback {
    public static Lock DEFAULT;
    public static Lock sSimpleSummaryProvider;
    public static Lock sSimpleSummaryProvider$1;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ Lock(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0045, code lost:
    
        if (java.lang.Character.isHighSurrogate(r5) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0082, code lost:
    
        if (java.lang.Character.isLowSurrogate(r5) != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0075, code lost:
    
        if (r11 != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00a2, code lost:
    
        if (r10 != (-1)) goto L70;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean handleDeleteSurroundingText(EmojiInputConnection emojiInputConnection, Editable editable, int i, int i2, boolean z) {
        int min;
        if (editable != null && i >= 0 && i2 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z) {
                    int max = Math.max(i, 0);
                    int length = editable.length();
                    if (selectionStart >= 0 && length >= selectionStart && max >= 0) {
                        loop0: while (true) {
                            boolean z2 = false;
                            while (true) {
                                if (max == 0) {
                                    break loop0;
                                }
                                selectionStart--;
                                if (selectionStart < 0) {
                                    if (!z2) {
                                        selectionStart = 0;
                                    }
                                } else {
                                    char charAt = editable.charAt(selectionStart);
                                    if (z2) {
                                        break;
                                    }
                                    if (Character.isSurrogate(charAt)) {
                                        if (Character.isHighSurrogate(charAt)) {
                                            break loop0;
                                        }
                                        z2 = true;
                                    } else {
                                        max--;
                                    }
                                }
                            }
                            max--;
                        }
                    }
                    selectionStart = -1;
                    int max2 = Math.max(i2, 0);
                    min = editable.length();
                    if (selectionEnd >= 0 && min >= selectionEnd && max2 >= 0) {
                        loop2: while (true) {
                            boolean z3 = false;
                            while (true) {
                                if (max2 == 0) {
                                    min = selectionEnd;
                                    break loop2;
                                }
                                if (selectionEnd < min) {
                                    char charAt2 = editable.charAt(selectionEnd);
                                    if (z3) {
                                        break;
                                    }
                                    if (!Character.isSurrogate(charAt2)) {
                                        max2--;
                                        selectionEnd++;
                                    } else {
                                        if (Character.isLowSurrogate(charAt2)) {
                                            break loop2;
                                        }
                                        selectionEnd++;
                                        z3 = true;
                                    }
                                }
                            }
                            max2--;
                            selectionEnd++;
                        }
                    }
                    min = -1;
                    if (selectionStart != -1) {
                    }
                } else {
                    selectionStart = Math.max(selectionStart - i, 0);
                    min = Math.min(selectionEnd + i2, editable.length());
                }
                TypefaceEmojiSpan[] typefaceEmojiSpanArr = (TypefaceEmojiSpan[]) editable.getSpans(selectionStart, min, TypefaceEmojiSpan.class);
                if (typefaceEmojiSpanArr != null && typefaceEmojiSpanArr.length > 0) {
                    for (TypefaceEmojiSpan typefaceEmojiSpan : typefaceEmojiSpanArr) {
                        int spanStart = editable.getSpanStart(typefaceEmojiSpan);
                        int spanEnd = editable.getSpanEnd(typefaceEmojiSpan);
                        selectionStart = Math.min(spanStart, selectionStart);
                        min = Math.max(spanEnd, min);
                    }
                    int max3 = Math.max(selectionStart, 0);
                    int min2 = Math.min(min, editable.length());
                    emojiInputConnection.beginBatchEdit();
                    editable.delete(max3, min2);
                    emojiInputConnection.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    public WeakListener create(ViewDataBinding viewDataBinding, int i, ReferenceQueue referenceQueue) {
        switch (this.$r8$classId) {
            case 11:
                return (WeakListener) new ViewDataBinding.WeakPropertyListener(viewDataBinding, i, referenceQueue).mListener;
            default:
                return (WeakListener) new ViewDataBinding.WeakListListener(viewDataBinding, i, referenceQueue).mListener;
        }
    }

    public Signature[] getSigningSignatures(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    public boolean isPrecomputedText(CharSequence charSequence) {
        return false;
    }

    @Override // androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback
    public void onDiagnosticReceived() {
        switch (this.$r8$classId) {
            case 26:
                return;
            default:
                Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
                return;
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
    public boolean onOpenSubMenu(MenuBuilder menuBuilder) {
        return false;
    }

    @Override // androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback
    public void onResultReceived(int i, Object obj) {
        String str;
        switch (this.$r8$classId) {
            case 26:
                return;
            default:
                switch (i) {
                    case 1:
                        str = "RESULT_INSTALL_SUCCESS";
                        break;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        str = "RESULT_ALREADY_INSTALLED";
                        break;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        str = "RESULT_UNSUPPORTED_ART_VERSION";
                        break;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        str = "RESULT_NOT_WRITABLE";
                        break;
                    case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                        str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                        break;
                    case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                        str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                        break;
                    case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                        str = "RESULT_IO_EXCEPTION";
                        break;
                    case 8:
                        str = "RESULT_PARSE_EXCEPTION";
                        break;
                    case 9:
                    default:
                        str = "";
                        break;
                    case 10:
                        str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                        break;
                    case 11:
                        str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                        break;
                }
                if (i != 6 && i != 7 && i != 8) {
                    Log.d("ProfileInstaller", str);
                    return;
                } else {
                    Log.e("ProfileInstaller", str, (Throwable) obj);
                    return;
                }
        }
    }

    public CharSequence provideSummary(Preference preference) {
        CharSequence charSequence;
        switch (this.$r8$classId) {
            case 24:
                EditTextPreference editTextPreference = (EditTextPreference) preference;
                if (TextUtils.isEmpty(editTextPreference.mText)) {
                    return editTextPreference.mContext.getString(R.string.not_set);
                }
                return editTextPreference.mText;
            default:
                ListPreference listPreference = (ListPreference) preference;
                CharSequence[] charSequenceArr = listPreference.mEntries;
                int findIndexOfValue = listPreference.findIndexOfValue(listPreference.mValue);
                if (findIndexOfValue >= 0 && charSequenceArr != null) {
                    charSequence = charSequenceArr[findIndexOfValue];
                } else {
                    charSequence = null;
                }
                if (TextUtils.isEmpty(charSequence)) {
                    return listPreference.mContext.getString(R.string.not_set);
                }
                int findIndexOfValue2 = listPreference.findIndexOfValue(listPreference.mValue);
                if (findIndexOfValue2 < 0 || charSequenceArr == null) {
                    return null;
                }
                return charSequenceArr[findIndexOfValue2];
        }
    }

    public Lock(View view, int i) {
        this.$r8$classId = i;
        switch (i) {
            case 8:
                if (Build.VERSION.SDK_INT >= 30) {
                    new Lock(view, 7);
                    return;
                } else {
                    new Lock(view, 7);
                    return;
                }
            default:
                return;
        }
    }

    @Override // androidx.lifecycle.ViewModelProvider$Factory
    public ViewModel create(Class cls) {
        switch (this.$r8$classId) {
            case 22:
                return new FragmentManagerViewModel(true);
            default:
                return new LoaderManagerImpl$LoaderViewModel();
        }
    }

    private final void onDiagnosticReceived$androidx$profileinstaller$ProfileInstaller$1() {
    }

    private final void onResultReceived$androidx$profileinstaller$ProfileInstaller$1(int i, Object obj) {
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
    public void onCloseMenu(MenuBuilder menuBuilder, boolean z) {
    }
}
