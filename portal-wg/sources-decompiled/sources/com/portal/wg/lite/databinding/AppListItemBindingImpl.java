package com.portal.wg.lite.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentKt;
import androidx.preference.Preference;
import androidx.preference.SwitchPreference;
import com.portal.wg.lite.generated.callback.OnClickListener$Listener;
import com.portal.wg.lite.model.ApplicationData;
import kotlinx.coroutines.flow.SafeFlow;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class AppListItemBindingImpl extends ViewDataBinding implements OnClickListener$Listener {
    public final ImageView appIcon;
    public final TextView appName;
    public final Preference.AnonymousClass1 mCallback1;
    public long mDirtyFlags;
    public ApplicationData mItem;
    public String mKey;
    public final LinearLayout mboundView0;
    public final CheckBox selectedCheckbox;
    public final SafeFlow selectedCheckboxandroidCheckedAttrChanged;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppListItemBindingImpl(View view) {
        super(null, view, 2);
        Object[] mapBindings = ViewDataBinding.mapBindings(view, 4, null);
        ImageView imageView = (ImageView) mapBindings[1];
        TextView textView = (TextView) mapBindings[2];
        CheckBox checkBox = (CheckBox) mapBindings[3];
        this.appIcon = imageView;
        this.appName = textView;
        this.selectedCheckbox = checkBox;
        this.selectedCheckboxandroidCheckedAttrChanged = new SafeFlow(8, this);
        this.mDirtyFlags = -1L;
        this.appIcon.setTag(null);
        this.appName.setTag(null);
        LinearLayout linearLayout = (LinearLayout) mapBindings[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        this.selectedCheckbox.setTag(null);
        setRootTag(view);
        this.mCallback1 = new Preference.AnonymousClass1(this);
        synchronized (this) {
            this.mDirtyFlags = 16L;
        }
        requestRebind();
    }

    @Override // com.portal.wg.lite.generated.callback.OnClickListener$Listener
    public final void _internalCallbackOnClick() {
        ApplicationData applicationData = this.mItem;
        if (applicationData != null) {
            applicationData.isSelected = !applicationData.isSelected;
            applicationData.notifyPropertyChanged(38);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void executeBindings() {
        long j;
        Drawable drawable;
        long j2;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ApplicationData applicationData = this.mItem;
        String str = this.mKey;
        long j3 = 25 & j;
        boolean z = false;
        if (j3 != 0) {
            if (applicationData != null) {
                z = applicationData.isSelected;
            }
            if ((j & 17) != 0 && applicationData != null) {
                drawable = applicationData.icon;
                j2 = 20 & j;
                if ((17 & j) != 0) {
                    this.appIcon.setImageDrawable(drawable);
                }
                if (j2 != 0) {
                    FragmentKt.setText(this.appName, str);
                }
                if ((j & 16) != 0) {
                    this.mboundView0.setOnClickListener(this.mCallback1);
                    CheckBox checkBox = this.selectedCheckbox;
                    SafeFlow safeFlow = this.selectedCheckboxandroidCheckedAttrChanged;
                    if (safeFlow == null) {
                        checkBox.setOnCheckedChangeListener(null);
                    } else {
                        checkBox.setOnCheckedChangeListener(new SwitchPreference.Listener(1, safeFlow));
                    }
                }
                if (j3 == 0) {
                    CheckBox checkBox2 = this.selectedCheckbox;
                    if (checkBox2.isChecked() != z) {
                        checkBox2.setChecked(z);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        drawable = null;
        j2 = 20 & j;
        if ((17 & j) != 0) {
        }
        if (j2 != 0) {
        }
        if ((j & 16) != 0) {
        }
        if (j3 == 0) {
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.mDirtyFlags != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean onFieldChange(int i, int i2, Object obj) {
        if (i != 0) {
            if (i == 1) {
                if (i2 == 0) {
                    synchronized (this) {
                        this.mDirtyFlags |= 2;
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        if (i2 == 0) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i2 == 38) {
            synchronized (this) {
                this.mDirtyFlags |= 8;
            }
            return true;
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean setVariable(int i, Object obj) {
        if (22 == i) {
            ApplicationData applicationData = (ApplicationData) obj;
            updateRegistration(0, applicationData);
            this.mItem = applicationData;
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            notifyPropertyChanged(22);
            requestRebind();
            return true;
        }
        if (5 == i) {
            return true;
        }
        if (26 != i) {
            return false;
        }
        this.mKey = (String) obj;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(26);
        requestRebind();
        return true;
    }
}
