package androidx.customview.view;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.material.stateful.ExtendableSavedState;
import com.google.android.material.textfield.TextInputLayout;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class AbsSavedState implements Parcelable {
    public final Parcelable mSuperState;
    public static final AnonymousClass1 EMPTY_STATE = new AbsSavedState();
    public static final Parcelable.Creator CREATOR = new AnonymousClass2(0);

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: androidx.customview.view.AbsSavedState$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 extends AbsSavedState {
    }

    public AbsSavedState() {
        this.mSuperState = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.mSuperState, i);
    }

    public AbsSavedState(Parcelable parcelable) {
        if (parcelable != null) {
            this.mSuperState = parcelable == EMPTY_STATE ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public AbsSavedState(Parcel parcel, ClassLoader classLoader) {
        Parcelable readParcelable = parcel.readParcelable(classLoader);
        this.mSuperState = readParcelable == null ? EMPTY_STATE : readParcelable;
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: androidx.customview.view.AbsSavedState$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass2 implements Parcelable.ClassLoaderCreator {
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
            switch (this.$r8$classId) {
                case 0:
                    if (parcel.readParcelable(classLoader) == null) {
                        return AbsSavedState.EMPTY_STATE;
                    }
                    throw new IllegalStateException("superState must be null");
                case 1:
                    return new SearchView.SavedState(parcel, classLoader);
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    return new Toolbar.SavedState(parcel, classLoader);
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    return new CoordinatorLayout.SavedState(parcel, classLoader);
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    return new RecyclerView.SavedState(parcel, classLoader);
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    return new BottomSheetBehavior.SavedState(parcel, classLoader);
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    return new MaterialButton.SavedState(parcel, classLoader);
                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                    return new CheckableImageButton.SavedState(parcel, classLoader);
                case 8:
                    return new SideSheetBehavior.SavedState(parcel, classLoader);
                case 9:
                    return new ExtendableSavedState(parcel, classLoader);
                default:
                    return new TextInputLayout.SavedState(parcel, classLoader);
            }
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            switch (this.$r8$classId) {
                case 0:
                    return new AbsSavedState[i];
                case 1:
                    return new SearchView.SavedState[i];
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    return new Toolbar.SavedState[i];
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    return new CoordinatorLayout.SavedState[i];
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    return new RecyclerView.SavedState[i];
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    return new BottomSheetBehavior.SavedState[i];
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    return new MaterialButton.SavedState[i];
                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                    return new CheckableImageButton.SavedState[i];
                case 8:
                    return new SideSheetBehavior.SavedState[i];
                case 9:
                    return new ExtendableSavedState[i];
                default:
                    return new TextInputLayout.SavedState[i];
            }
        }

        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            switch (this.$r8$classId) {
                case 0:
                    if (parcel.readParcelable(null) == null) {
                        return AbsSavedState.EMPTY_STATE;
                    }
                    throw new IllegalStateException("superState must be null");
                case 1:
                    return new SearchView.SavedState(parcel, null);
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    return new Toolbar.SavedState(parcel, null);
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    return new CoordinatorLayout.SavedState(parcel, null);
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    return new RecyclerView.SavedState(parcel, null);
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    return new BottomSheetBehavior.SavedState(parcel, null);
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    return new MaterialButton.SavedState(parcel, null);
                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                    return new CheckableImageButton.SavedState(parcel, null);
                case 8:
                    return new SideSheetBehavior.SavedState(parcel, null);
                case 9:
                    return new ExtendableSavedState(parcel, null);
                default:
                    return new TextInputLayout.SavedState(parcel, null);
            }
        }
    }
}
