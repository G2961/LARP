package androidx.preference;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.view.ActionMode;
import androidx.core.os.BundleKt;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LiveData$1;
import androidx.recyclerview.widget.RecyclerView;
import com.portal.wg.lite.R;
import com.portal.wg.lite.crypto.KeyPair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class PreferenceGroupAdapter extends ActionMode {
    public final PreferenceGroup mPreferenceGroup;
    public final ArrayList mPreferenceResourceDescriptors;
    public ArrayList mPreferences;
    public ArrayList mVisiblePreferences;
    public final LiveData$1 mSyncRunnable = new LiveData$1(15, this);
    public final Handler mHandler = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class PreferenceResourceDescriptor {
        public final String mClassName;
        public final int mLayoutResId;
        public final int mWidgetLayoutResId;

        public PreferenceResourceDescriptor(Preference preference) {
            this.mClassName = preference.getClass().getName();
            this.mLayoutResId = preference.mLayoutResId;
            this.mWidgetLayoutResId = preference.mWidgetLayoutResId;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof PreferenceResourceDescriptor)) {
                return false;
            }
            PreferenceResourceDescriptor preferenceResourceDescriptor = (PreferenceResourceDescriptor) obj;
            if (this.mLayoutResId != preferenceResourceDescriptor.mLayoutResId || this.mWidgetLayoutResId != preferenceResourceDescriptor.mWidgetLayoutResId || !TextUtils.equals(this.mClassName, preferenceResourceDescriptor.mClassName)) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return this.mClassName.hashCode() + ((((527 + this.mLayoutResId) * 31) + this.mWidgetLayoutResId) * 31);
        }
    }

    public PreferenceGroupAdapter(PreferenceGroup preferenceGroup) {
        this.mPreferenceGroup = preferenceGroup;
        preferenceGroup.mListener = this;
        this.mPreferences = new ArrayList();
        this.mVisiblePreferences = new ArrayList();
        this.mPreferenceResourceDescriptors = new ArrayList();
        if (preferenceGroup instanceof PreferenceScreen) {
            setHasStableIds(((PreferenceScreen) preferenceGroup).mShouldUseGeneratedIds);
        } else {
            setHasStableIds(true);
        }
        updatePreferences();
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [androidx.preference.ExpandButton, java.lang.Object, androidx.preference.Preference] */
    public final ArrayList createVisiblePreferencesList(PreferenceGroup preferenceGroup) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = preferenceGroup.mPreferences.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Preference preference = preferenceGroup.getPreference(i2);
            if (preference.mVisible) {
                int i3 = preferenceGroup.mInitialExpandedChildrenCount;
                if (i3 != Integer.MAX_VALUE && i >= i3) {
                    arrayList2.add(preference);
                } else {
                    arrayList.add(preference);
                }
                if (!(preference instanceof PreferenceGroup)) {
                    i++;
                } else {
                    PreferenceGroup preferenceGroup2 = (PreferenceGroup) preference;
                    if (preferenceGroup2 instanceof PreferenceScreen) {
                        continue;
                    } else {
                        if (preferenceGroup.mInitialExpandedChildrenCount != Integer.MAX_VALUE && preferenceGroup2.mInitialExpandedChildrenCount != Integer.MAX_VALUE) {
                            throw new IllegalStateException("Nesting an expandable group inside of another expandable group is not supported!");
                        }
                        Iterator it = createVisiblePreferencesList(preferenceGroup2).iterator();
                        while (it.hasNext()) {
                            Preference preference2 = (Preference) it.next();
                            int i4 = preferenceGroup.mInitialExpandedChildrenCount;
                            if (i4 != Integer.MAX_VALUE && i >= i4) {
                                arrayList2.add(preference2);
                            } else {
                                arrayList.add(preference2);
                            }
                            i++;
                        }
                    }
                }
            }
        }
        int i5 = preferenceGroup.mInitialExpandedChildrenCount;
        if (i5 != Integer.MAX_VALUE && i > i5) {
            Context context = preferenceGroup.mContext;
            long j = preferenceGroup.mId;
            CharSequence charSequence = null;
            ?? preference3 = new Preference(context, null);
            preference3.mLayoutResId = R.layout.expand_button;
            Context context2 = preference3.mContext;
            Drawable drawable = BundleKt.getDrawable(context2, R.drawable.ic_arrow_down_24dp);
            if (preference3.mIcon != drawable) {
                preference3.mIcon = drawable;
                preference3.mIconResId = 0;
                preference3.notifyChanged();
            }
            preference3.mIconResId = R.drawable.ic_arrow_down_24dp;
            String string = context2.getString(R.string.expand_button_title);
            if (!TextUtils.equals(string, preference3.mTitle)) {
                preference3.mTitle = string;
                preference3.notifyChanged();
            }
            if (999 != preference3.mOrder) {
                preference3.mOrder = 999;
                PreferenceGroupAdapter preferenceGroupAdapter = preference3.mListener;
                if (preferenceGroupAdapter != null) {
                    Handler handler = preferenceGroupAdapter.mHandler;
                    LiveData$1 liveData$1 = preferenceGroupAdapter.mSyncRunnable;
                    handler.removeCallbacks(liveData$1);
                    handler.post(liveData$1);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Preference preference4 = (Preference) it2.next();
                CharSequence title = preference4.getTitle();
                boolean z = preference4 instanceof PreferenceGroup;
                if (z && !TextUtils.isEmpty(title)) {
                    arrayList3.add((PreferenceGroup) preference4);
                }
                if (arrayList3.contains(preference4.mParentGroup)) {
                    if (z) {
                        arrayList3.add((PreferenceGroup) preference4);
                    }
                } else if (!TextUtils.isEmpty(title)) {
                    if (charSequence == null) {
                        charSequence = title;
                    } else {
                        charSequence = context2.getString(R.string.summary_collapsed_preference_list, charSequence, title);
                    }
                }
            }
            preference3.setSummary(charSequence);
            preference3.mId = j + 1000000;
            preference3.mOnClickListener = new KeyPair(this, 13, preferenceGroup);
            arrayList.add(preference3);
        }
        return arrayList;
    }

    public final void flattenPreferenceGroup(ArrayList arrayList, PreferenceGroup preferenceGroup) {
        synchronized (preferenceGroup) {
            Collections.sort(preferenceGroup.mPreferences);
        }
        int size = preferenceGroup.mPreferences.size();
        for (int i = 0; i < size; i++) {
            Preference preference = preferenceGroup.getPreference(i);
            arrayList.add(preference);
            PreferenceResourceDescriptor preferenceResourceDescriptor = new PreferenceResourceDescriptor(preference);
            if (!this.mPreferenceResourceDescriptors.contains(preferenceResourceDescriptor)) {
                this.mPreferenceResourceDescriptors.add(preferenceResourceDescriptor);
            }
            if (preference instanceof PreferenceGroup) {
                PreferenceGroup preferenceGroup2 = (PreferenceGroup) preference;
                if (!(preferenceGroup2 instanceof PreferenceScreen)) {
                    flattenPreferenceGroup(arrayList, preferenceGroup2);
                }
            }
            preference.mListener = this;
        }
    }

    public final Preference getItem(int i) {
        if (i >= 0 && i < this.mVisiblePreferences.size()) {
            return (Preference) this.mVisiblePreferences.get(i);
        }
        return null;
    }

    @Override // androidx.appcompat.view.ActionMode
    public final int getItemCount() {
        return this.mVisiblePreferences.size();
    }

    @Override // androidx.appcompat.view.ActionMode
    public final long getItemId(int i) {
        if (!this.mTitleOptionalHint) {
            return -1L;
        }
        return getItem(i).getId();
    }

    @Override // androidx.appcompat.view.ActionMode
    public final int getItemViewType(int i) {
        PreferenceResourceDescriptor preferenceResourceDescriptor = new PreferenceResourceDescriptor(getItem(i));
        ArrayList arrayList = this.mPreferenceResourceDescriptors;
        int indexOf = arrayList.indexOf(preferenceResourceDescriptor);
        if (indexOf != -1) {
            return indexOf;
        }
        int size = arrayList.size();
        arrayList.add(preferenceResourceDescriptor);
        return size;
    }

    @Override // androidx.appcompat.view.ActionMode
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        PreferenceViewHolder preferenceViewHolder = (PreferenceViewHolder) viewHolder;
        Preference item = getItem(i);
        ColorStateList colorStateList = preferenceViewHolder.mTitleTextColors;
        View view = preferenceViewHolder.itemView;
        Drawable background = view.getBackground();
        Drawable drawable = preferenceViewHolder.mBackground;
        if (background != drawable) {
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            ViewCompat.Api16Impl.setBackground(view, drawable);
        }
        TextView textView = (TextView) preferenceViewHolder.findViewById(android.R.id.title);
        if (textView != null && colorStateList != null && !textView.getTextColors().equals(colorStateList)) {
            textView.setTextColor(colorStateList);
        }
        item.onBindViewHolder(preferenceViewHolder);
    }

    @Override // androidx.appcompat.view.ActionMode
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        PreferenceResourceDescriptor preferenceResourceDescriptor = (PreferenceResourceDescriptor) this.mPreferenceResourceDescriptors.get(i);
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        TypedArray obtainStyledAttributes = viewGroup.getContext().obtainStyledAttributes((AttributeSet) null, R$styleable.BackgroundStyle);
        Drawable drawable = obtainStyledAttributes.getDrawable(0);
        if (drawable == null) {
            drawable = BundleKt.getDrawable(viewGroup.getContext(), android.R.drawable.list_selector_background);
        }
        obtainStyledAttributes.recycle();
        View inflate = from.inflate(preferenceResourceDescriptor.mLayoutResId, viewGroup, false);
        if (inflate.getBackground() == null) {
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            ViewCompat.Api16Impl.setBackground(inflate, drawable);
        }
        ViewGroup viewGroup2 = (ViewGroup) inflate.findViewById(android.R.id.widget_frame);
        if (viewGroup2 != null) {
            int i2 = preferenceResourceDescriptor.mWidgetLayoutResId;
            if (i2 != 0) {
                from.inflate(i2, viewGroup2);
            } else {
                viewGroup2.setVisibility(8);
            }
        }
        return new PreferenceViewHolder(inflate);
    }

    public final void updatePreferences() {
        Iterator it = this.mPreferences.iterator();
        while (it.hasNext()) {
            ((Preference) it.next()).mListener = null;
        }
        ArrayList arrayList = new ArrayList(this.mPreferences.size());
        this.mPreferences = arrayList;
        PreferenceGroup preferenceGroup = this.mPreferenceGroup;
        flattenPreferenceGroup(arrayList, preferenceGroup);
        this.mVisiblePreferences = createVisiblePreferencesList(preferenceGroup);
        ((RecyclerView.AdapterDataObservable) this.mTag).notifyChanged();
        Iterator it2 = this.mPreferences.iterator();
        while (it2.hasNext()) {
            ((Preference) it2.next()).getClass();
        }
    }
}
