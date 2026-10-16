package androidx.fragment.app;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ObservableBoolean;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.preference.EditTextPreference;
import androidx.preference.ListPreference;
import androidx.preference.MultiSelectListPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import androidx.preference.SeekBarPreference;
import androidx.preference.TwoStatePreference;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem;
import androidx.versionedparcelable.ParcelImpl;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.DateValidatorPointForward;
import com.google.android.material.datepicker.Month;
import com.portal.wg.lite.viewmodel.ConfigProxy;
import com.portal.wg.lite.viewmodel.InterfaceProxy;
import com.portal.wg.lite.viewmodel.PeerProxy;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class FragmentState implements Parcelable {
    public static final Parcelable.Creator CREATOR = new AnonymousClass1(0);
    public final String mClassName;
    public final int mContainerId;
    public final boolean mDetached;
    public final int mFragmentId;
    public final boolean mFromLayout;
    public final boolean mHidden;
    public final int mMaxLifecycleState;
    public final boolean mRemoving;
    public final boolean mRetainInstance;
    public final String mTag;
    public final int mTargetRequestCode;
    public final String mTargetWho;
    public final boolean mUserVisibleHint;
    public final String mWho;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: androidx.fragment.app.FragmentState$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements Parcelable.Creator {
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        /* JADX WARN: Type inference failed for: r0v10, types: [androidx.fragment.app.FragmentManager$LaunchedFragmentInfo, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r0v11, types: [androidx.fragment.app.FragmentManagerState, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r0v19, types: [androidx.recyclerview.widget.LinearLayoutManager$SavedState, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r0v20, types: [androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r0v21, types: [androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r0v23, types: [android.view.View$BaseSavedState, com.google.android.material.checkbox.MaterialCheckBox$SavedState, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r0v5, types: [android.view.View$BaseSavedState, androidx.appcompat.widget.AppCompatSpinner$SavedState, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r0v6, types: [android.view.View$BaseSavedState, androidx.core.widget.NestedScrollView$SavedState, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r0v7, types: [androidx.databinding.ObservableBoolean, java.lang.Object] */
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel inParcel) {
            boolean z;
            boolean z2;
            boolean z3;
            switch (this.$r8$classId) {
                case 0:
                    return new FragmentState(inParcel);
                case 1:
                    return new ActivityResult(inParcel);
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    Intrinsics.checkNotNullParameter(inParcel, "inParcel");
                    Parcelable readParcelable = inParcel.readParcelable(IntentSender.class.getClassLoader());
                    Intrinsics.checkNotNull(readParcelable);
                    return new IntentSenderRequest((IntentSender) readParcelable, (Intent) inParcel.readParcelable(Intent.class.getClassLoader()), inParcel.readInt(), inParcel.readInt());
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    ?? baseSavedState = new View.BaseSavedState(inParcel);
                    if (inParcel.readByte() != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    baseSavedState.mShowDropdown = z;
                    return baseSavedState;
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    ?? baseSavedState2 = new View.BaseSavedState(inParcel);
                    baseSavedState2.scrollPosition = inParcel.readInt();
                    return baseSavedState2;
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    boolean z4 = true;
                    if (inParcel.readInt() != 1) {
                        z4 = false;
                    }
                    ?? obj = new Object();
                    obj.mValue = z4;
                    return obj;
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    return new BackStackRecordState(inParcel);
                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                    return new BackStackState(inParcel);
                case 8:
                    ?? obj2 = new Object();
                    obj2.mWho = inParcel.readString();
                    obj2.mRequestCode = inParcel.readInt();
                    return obj2;
                case 9:
                    ?? obj3 = new Object();
                    obj3.mPrimaryNavActiveWho = null;
                    obj3.mBackStackStateKeys = new ArrayList();
                    obj3.mBackStackStates = new ArrayList();
                    obj3.mActive = inParcel.createStringArrayList();
                    obj3.mAdded = inParcel.createStringArrayList();
                    obj3.mBackStack = (BackStackRecordState[]) inParcel.createTypedArray(BackStackRecordState.CREATOR);
                    obj3.mBackStackIndex = inParcel.readInt();
                    obj3.mPrimaryNavActiveWho = inParcel.readString();
                    obj3.mBackStackStateKeys = inParcel.createStringArrayList();
                    obj3.mBackStackStates = inParcel.createTypedArrayList(BackStackState.CREATOR);
                    obj3.mLaunchedFragments = inParcel.createTypedArrayList(FragmentManager$LaunchedFragmentInfo.CREATOR);
                    return obj3;
                case 10:
                    return new EditTextPreference.SavedState(inParcel);
                case 11:
                    return new ListPreference.SavedState(inParcel);
                case 12:
                    return new MultiSelectListPreference.SavedState(inParcel);
                case 13:
                    return new Preference.BaseSavedState(inParcel);
                case 14:
                    return new PreferenceGroup.SavedState(inParcel);
                case 15:
                    return new SeekBarPreference.SavedState(inParcel);
                case 16:
                    return new TwoStatePreference.SavedState(inParcel);
                case 17:
                    ?? obj4 = new Object();
                    obj4.mAnchorPosition = inParcel.readInt();
                    obj4.mAnchorOffset = inParcel.readInt();
                    boolean z5 = true;
                    if (inParcel.readInt() != 1) {
                        z5 = false;
                    }
                    obj4.mAnchorLayoutFromEnd = z5;
                    return obj4;
                case 18:
                    ?? obj5 = new Object();
                    obj5.mPosition = inParcel.readInt();
                    obj5.mGapDir = inParcel.readInt();
                    boolean z6 = true;
                    if (inParcel.readInt() != 1) {
                        z6 = false;
                    }
                    obj5.mHasUnwantedGapAfter = z6;
                    int readInt = inParcel.readInt();
                    if (readInt > 0) {
                        int[] iArr = new int[readInt];
                        obj5.mGapPerSpan = iArr;
                        inParcel.readIntArray(iArr);
                    }
                    return obj5;
                case 19:
                    ?? obj6 = new Object();
                    obj6.mAnchorPosition = inParcel.readInt();
                    obj6.mVisibleAnchorPosition = inParcel.readInt();
                    int readInt2 = inParcel.readInt();
                    obj6.mSpanOffsetsSize = readInt2;
                    if (readInt2 > 0) {
                        int[] iArr2 = new int[readInt2];
                        obj6.mSpanOffsets = iArr2;
                        inParcel.readIntArray(iArr2);
                    }
                    int readInt3 = inParcel.readInt();
                    obj6.mSpanLookupSize = readInt3;
                    if (readInt3 > 0) {
                        int[] iArr3 = new int[readInt3];
                        obj6.mSpanLookup = iArr3;
                        inParcel.readIntArray(iArr3);
                    }
                    boolean z7 = false;
                    if (inParcel.readInt() == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    obj6.mReverseLayout = z2;
                    if (inParcel.readInt() == 1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    obj6.mAnchorLayoutFromEnd = z3;
                    if (inParcel.readInt() == 1) {
                        z7 = true;
                    }
                    obj6.mLastLayoutRTL = z7;
                    obj6.mFullSpanItems = inParcel.readArrayList(StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem.class.getClassLoader());
                    return obj6;
                case 20:
                    return new ParcelImpl(inParcel);
                case 21:
                    ?? baseSavedState3 = new View.BaseSavedState(inParcel);
                    baseSavedState3.checkedState = ((Integer) inParcel.readValue(MaterialCheckBox.SavedState.class.getClassLoader())).intValue();
                    return baseSavedState3;
                case 22:
                    return new CalendarConstraints((Month) inParcel.readParcelable(Month.class.getClassLoader()), (Month) inParcel.readParcelable(Month.class.getClassLoader()), (DateValidatorPointForward) inParcel.readParcelable(DateValidatorPointForward.class.getClassLoader()), (Month) inParcel.readParcelable(Month.class.getClassLoader()), inParcel.readInt());
                case 23:
                    return new DateValidatorPointForward(inParcel.readLong());
                case 24:
                    return Month.create(inParcel.readInt(), inParcel.readInt());
                case 25:
                    Intrinsics.checkNotNullParameter(inParcel, "parcel");
                    return new ConfigProxy(inParcel);
                case 26:
                    Intrinsics.checkNotNullParameter(inParcel, "parcel");
                    return new InterfaceProxy(inParcel);
                default:
                    Intrinsics.checkNotNullParameter(inParcel, "parcel");
                    return new PeerProxy(inParcel);
            }
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            switch (this.$r8$classId) {
                case 0:
                    return new FragmentState[i];
                case 1:
                    return new ActivityResult[i];
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    return new IntentSenderRequest[i];
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    return new AppCompatSpinner.SavedState[i];
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    return new NestedScrollView.SavedState[i];
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    return new ObservableBoolean[i];
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    return new BackStackRecordState[i];
                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                    return new BackStackState[i];
                case 8:
                    return new FragmentManager$LaunchedFragmentInfo[i];
                case 9:
                    return new FragmentManagerState[i];
                case 10:
                    return new EditTextPreference.SavedState[i];
                case 11:
                    return new ListPreference.SavedState[i];
                case 12:
                    return new MultiSelectListPreference.SavedState[i];
                case 13:
                    return new Preference.BaseSavedState[i];
                case 14:
                    return new PreferenceGroup.SavedState[i];
                case 15:
                    return new SeekBarPreference.SavedState[i];
                case 16:
                    return new TwoStatePreference.SavedState[i];
                case 17:
                    return new LinearLayoutManager.SavedState[i];
                case 18:
                    return new StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem[i];
                case 19:
                    return new StaggeredGridLayoutManager.SavedState[i];
                case 20:
                    return new ParcelImpl[i];
                case 21:
                    return new MaterialCheckBox.SavedState[i];
                case 22:
                    return new CalendarConstraints[i];
                case 23:
                    return new DateValidatorPointForward[i];
                case 24:
                    return new Month[i];
                case 25:
                    return new ConfigProxy[i];
                case 26:
                    return new InterfaceProxy[i];
                default:
                    return new PeerProxy[i];
            }
        }
    }

    public FragmentState(Fragment fragment) {
        this.mClassName = fragment.getClass().getName();
        this.mWho = fragment.mWho;
        this.mFromLayout = fragment.mFromLayout;
        this.mFragmentId = fragment.mFragmentId;
        this.mContainerId = fragment.mContainerId;
        this.mTag = fragment.mTag;
        this.mRetainInstance = fragment.mRetainInstance;
        this.mRemoving = fragment.mRemoving;
        this.mDetached = fragment.mDetached;
        this.mHidden = fragment.mHidden;
        this.mMaxLifecycleState = fragment.mMaxState.ordinal();
        this.mTargetWho = fragment.mTargetWho;
        this.mTargetRequestCode = fragment.mTargetRequestCode;
        this.mUserVisibleHint = fragment.mUserVisibleHint;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.mClassName);
        sb.append(" (");
        sb.append(this.mWho);
        sb.append(")}:");
        if (this.mFromLayout) {
            sb.append(" fromLayout");
        }
        int i = this.mContainerId;
        if (i != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(i));
        }
        String str = this.mTag;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(str);
        }
        if (this.mRetainInstance) {
            sb.append(" retainInstance");
        }
        if (this.mRemoving) {
            sb.append(" removing");
        }
        if (this.mDetached) {
            sb.append(" detached");
        }
        if (this.mHidden) {
            sb.append(" hidden");
        }
        String str2 = this.mTargetWho;
        if (str2 != null) {
            sb.append(" targetWho=");
            sb.append(str2);
            sb.append(" targetRequestCode=");
            sb.append(this.mTargetRequestCode);
        }
        if (this.mUserVisibleHint) {
            sb.append(" userVisibleHint");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mClassName);
        parcel.writeString(this.mWho);
        parcel.writeInt(this.mFromLayout ? 1 : 0);
        parcel.writeInt(this.mFragmentId);
        parcel.writeInt(this.mContainerId);
        parcel.writeString(this.mTag);
        parcel.writeInt(this.mRetainInstance ? 1 : 0);
        parcel.writeInt(this.mRemoving ? 1 : 0);
        parcel.writeInt(this.mDetached ? 1 : 0);
        parcel.writeInt(this.mHidden ? 1 : 0);
        parcel.writeInt(this.mMaxLifecycleState);
        parcel.writeString(this.mTargetWho);
        parcel.writeInt(this.mTargetRequestCode);
        parcel.writeInt(this.mUserVisibleHint ? 1 : 0);
    }

    public FragmentState(Parcel parcel) {
        this.mClassName = parcel.readString();
        this.mWho = parcel.readString();
        this.mFromLayout = parcel.readInt() != 0;
        this.mFragmentId = parcel.readInt();
        this.mContainerId = parcel.readInt();
        this.mTag = parcel.readString();
        this.mRetainInstance = parcel.readInt() != 0;
        this.mRemoving = parcel.readInt() != 0;
        this.mDetached = parcel.readInt() != 0;
        this.mHidden = parcel.readInt() != 0;
        this.mMaxLifecycleState = parcel.readInt();
        this.mTargetWho = parcel.readString();
        this.mTargetRequestCode = parcel.readInt();
        this.mUserVisibleHint = parcel.readInt() != 0;
    }
}
