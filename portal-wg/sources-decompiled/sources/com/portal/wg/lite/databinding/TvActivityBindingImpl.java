package com.portal.wg.lite.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleKt;
import androidx.databinding.BaseObservable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentKt;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.portal.wg.lite.R;
import com.portal.wg.lite.fragment.TunnelListFragment$onViewStateRestored$2;
import kotlin.ResultKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class TvActivityBindingImpl extends TvActivityBinding {
    public static final SparseIntArray sViewsWithIds;
    public long mDirtyFlags;
    public int mOldAndroidLayoutTvFileListItem;
    public int mOldAndroidLayoutTvTunnelListItem;
    public ObservableKeyedArrayList mOldFiles;
    public ObservableKeyedArrayList mOldTunnels;
    public final TextView mboundView4;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.banner_logo, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TvActivityBindingImpl(View view) {
        super(view, (MaterialButton) r0[6], (RecyclerView) r0[3], (TextView) r0[2], (MaterialButton) r0[5], (RecyclerView) r0[1]);
        Object[] mapBindings = ViewDataBinding.mapBindings(view, 8, sViewsWithIds);
        this.mDirtyFlags = -1L;
        ((MaterialButton) this.deleteButton).setTag(null);
        ((RecyclerView) this.filesList).setTag(null);
        this.filesRootLabel.setTag(null);
        ((MaterialButton) this.importButton).setTag(null);
        ((ConstraintLayout) mapBindings[0]).setTag(null);
        TextView textView = (TextView) mapBindings[4];
        this.mboundView4 = textView;
        textView.setTag(null);
        ((RecyclerView) this.tunnelList).setTag(null);
        setRootTag(view);
        synchronized (this) {
            this.mDirtyFlags = 64L;
        }
        requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0174  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void executeBindings() {
        long j;
        Drawable drawable;
        long j2;
        boolean z;
        int i;
        Drawable drawable2;
        boolean z2;
        boolean z3;
        boolean z4;
        long j3;
        int i2;
        long j4;
        long j5;
        int i3;
        long j6;
        long j7;
        long j8;
        long j9;
        boolean z5;
        long j10;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ObservableKeyedArrayList observableKeyedArrayList = (ObservableKeyedArrayList) this.mFiles;
        TunnelListFragment$onViewStateRestored$2 tunnelListFragment$onViewStateRestored$2 = (TunnelListFragment$onViewStateRestored$2) this.mFilesRowConfigurationHandler;
        ObservableBoolean observableBoolean = (ObservableBoolean) this.mIsDeleting;
        ObservableKeyedArrayList observableKeyedArrayList2 = (ObservableKeyedArrayList) this.mTunnels;
        TunnelListFragment$onViewStateRestored$2 tunnelListFragment$onViewStateRestored$22 = (TunnelListFragment$onViewStateRestored$2) this.mTunnelRowConfigurationHandler;
        if ((j & 73) != 0) {
            if ((j & 65) != 0) {
                j |= 8704;
            }
            if ((j & 73) != 0) {
                j |= 32768;
            }
            if ((j & 65) != 0) {
                drawable = BundleKt.getDrawable(((MaterialButton) this.importButton).getContext(), R.drawable.ic_arrow_back);
                j2 = j & 68;
                int i4 = 8;
                if (j2 == 0) {
                    if (observableBoolean != null) {
                        z = observableBoolean.mValue;
                    } else {
                        z = false;
                    }
                    if (j2 != 0) {
                        if (z) {
                            j |= 266240;
                        } else {
                            j |= 133120;
                        }
                    }
                    if (z) {
                        drawable2 = BundleKt.getDrawable(((MaterialButton) this.deleteButton).getContext(), R.drawable.ic_arrow_back);
                    } else {
                        drawable2 = BundleKt.getDrawable(((MaterialButton) this.deleteButton).getContext(), R.drawable.ic_action_delete);
                    }
                    if (z) {
                        i = 8;
                    } else {
                        i = 0;
                    }
                } else {
                    z = false;
                    i = 0;
                    drawable2 = null;
                }
                if ((j & 109) == 0 && (j & 77) != 0) {
                    if (observableKeyedArrayList2 != null) {
                        z2 = observableKeyedArrayList2.isEmpty();
                    } else {
                        z2 = false;
                    }
                    if ((j & 73) != 0) {
                        if (z2) {
                            j |= 4194304;
                        } else {
                            j |= 2097152;
                        }
                    }
                    if ((j & 77) != 0) {
                        if (z2) {
                            j |= 67108864;
                        } else {
                            j |= 33554432;
                        }
                    }
                } else {
                    z2 = false;
                }
                if ((j & 2097152) == 0) {
                    if ((j & 65) != 0) {
                        j |= 8704;
                    }
                    if ((j & 73) != 0) {
                        j |= 32768;
                    }
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((j & 67108864) == 0) {
                    if (observableBoolean != null) {
                        z = observableBoolean.mValue;
                    }
                    if ((j & 68) != 0) {
                        if (z) {
                            j |= 266240;
                        } else {
                            j |= 133120;
                        }
                    }
                    z4 = !z;
                } else {
                    z4 = false;
                }
                j3 = j & 73;
                if (j3 != 0) {
                    if (z2) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (j3 != 0) {
                        if (z5) {
                            j10 = 1048576;
                        } else {
                            j10 = 524288;
                        }
                        j |= j10;
                    }
                    if (z5) {
                        i2 = 8;
                        j4 = j & 77;
                        if (j4 != 0) {
                            if (!z2) {
                                z4 = false;
                            }
                            if (j4 != 0) {
                                if (z4) {
                                    j |= 268435456;
                                } else {
                                    j |= 134217728;
                                }
                            }
                        } else {
                            z4 = false;
                        }
                        if ((j & 134217728) != 0) {
                            if ((j & 65) != 0) {
                                j |= 8704;
                            }
                            if ((j & 73) != 0) {
                                j |= 32768;
                            }
                            z3 = true;
                        }
                        j5 = j & 77;
                        if (j5 != 0) {
                            if (z4) {
                                z3 = true;
                            }
                            if (j5 != 0) {
                                if (z3) {
                                    j9 = 256;
                                } else {
                                    j9 = 128;
                                }
                                j |= j9;
                            }
                            if (z3) {
                                i3 = 8;
                                j6 = j & 73;
                                if (j6 == 0) {
                                    if (j6 != 0) {
                                        j |= 8388608;
                                    }
                                } else {
                                    i4 = 0;
                                }
                                if ((j & 77) != 0) {
                                    ((MaterialButton) this.deleteButton).setVisibility(i3);
                                }
                                if ((j & 68) != 0) {
                                    MaterialButton materialButton = (MaterialButton) this.deleteButton;
                                    if (materialButton.icon != drawable2) {
                                        materialButton.icon = drawable2;
                                        materialButton.updateIcon(true);
                                        materialButton.updateIconPosition(materialButton.getMeasuredWidth(), materialButton.getMeasuredHeight());
                                    }
                                    ((MaterialButton) this.importButton).setVisibility(i);
                                }
                                if ((j & 65) != 0) {
                                    ((RecyclerView) this.filesList).setVisibility(0);
                                    FragmentKt.setText(this.filesRootLabel, null);
                                    this.filesRootLabel.setVisibility(0);
                                    MaterialButton materialButton2 = (MaterialButton) this.importButton;
                                    if (materialButton2.icon != drawable) {
                                        materialButton2.icon = drawable;
                                        materialButton2.updateIcon(true);
                                        materialButton2.updateIconPosition(materialButton2.getMeasuredWidth(), materialButton2.getMeasuredHeight());
                                    }
                                }
                                j7 = 82 & j;
                                if (j7 != 0) {
                                    ResultKt.setItems((RecyclerView) this.filesList, this.mOldFiles, this.mOldAndroidLayoutTvFileListItem, observableKeyedArrayList, R.layout.tv_file_list_item, tunnelListFragment$onViewStateRestored$2);
                                }
                                if ((j & 73) != 0) {
                                    this.mboundView4.setVisibility(i4);
                                    ((RecyclerView) this.tunnelList).setVisibility(i2);
                                }
                                j8 = j & 104;
                                if (j8 != 0) {
                                    ResultKt.setItems((RecyclerView) this.tunnelList, this.mOldTunnels, this.mOldAndroidLayoutTvTunnelListItem, observableKeyedArrayList2, R.layout.tv_tunnel_list_item, tunnelListFragment$onViewStateRestored$22);
                                }
                                if (j7 != 0) {
                                    this.mOldFiles = observableKeyedArrayList;
                                    this.mOldAndroidLayoutTvFileListItem = R.layout.tv_file_list_item;
                                }
                                if (j8 == 0) {
                                    this.mOldTunnels = observableKeyedArrayList2;
                                    this.mOldAndroidLayoutTvTunnelListItem = R.layout.tv_tunnel_list_item;
                                    return;
                                }
                                return;
                            }
                        }
                        i3 = 0;
                        j6 = j & 73;
                        if (j6 == 0) {
                        }
                        if ((j & 77) != 0) {
                        }
                        if ((j & 68) != 0) {
                        }
                        if ((j & 65) != 0) {
                        }
                        j7 = 82 & j;
                        if (j7 != 0) {
                        }
                        if ((j & 73) != 0) {
                        }
                        j8 = j & 104;
                        if (j8 != 0) {
                        }
                        if (j7 != 0) {
                        }
                        if (j8 == 0) {
                        }
                    }
                }
                i2 = 0;
                j4 = j & 77;
                if (j4 != 0) {
                }
                if ((j & 134217728) != 0) {
                }
                j5 = j & 77;
                if (j5 != 0) {
                }
                i3 = 0;
                j6 = j & 73;
                if (j6 == 0) {
                }
                if ((j & 77) != 0) {
                }
                if ((j & 68) != 0) {
                }
                if ((j & 65) != 0) {
                }
                j7 = 82 & j;
                if (j7 != 0) {
                }
                if ((j & 73) != 0) {
                }
                j8 = j & 104;
                if (j8 != 0) {
                }
                if (j7 != 0) {
                }
                if (j8 == 0) {
                }
            }
        }
        drawable = null;
        j2 = j & 68;
        int i42 = 8;
        if (j2 == 0) {
        }
        if ((j & 109) == 0) {
        }
        z2 = false;
        if ((j & 2097152) == 0) {
        }
        if ((j & 67108864) == 0) {
        }
        j3 = j & 73;
        if (j3 != 0) {
        }
        i2 = 0;
        j4 = j & 77;
        if (j4 != 0) {
        }
        if ((j & 134217728) != 0) {
        }
        j5 = j & 77;
        if (j5 != 0) {
        }
        i3 = 0;
        j6 = j & 73;
        if (j6 == 0) {
        }
        if ((j & 77) != 0) {
        }
        if ((j & 68) != 0) {
        }
        if ((j & 65) != 0) {
        }
        j7 = 82 & j;
        if (j7 != 0) {
        }
        if ((j & 73) != 0) {
        }
        j8 = j & 104;
        if (j8 != 0) {
        }
        if (j7 != 0) {
        }
        if (j8 == 0) {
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
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (i2 == 0) {
                            synchronized (this) {
                                this.mDirtyFlags |= 8;
                            }
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                if (i2 == 0) {
                    synchronized (this) {
                        this.mDirtyFlags |= 4;
                    }
                    return true;
                }
                return false;
            }
            if (i2 == 0) {
                synchronized (this) {
                    this.mDirtyFlags |= 2;
                }
                return true;
            }
            return false;
        }
        if (obj == null) {
            if (i2 == 0) {
                synchronized (this) {
                    this.mDirtyFlags |= 1;
                }
                return true;
            }
            return false;
        }
        throw new ClassCastException();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean setVariable(int i, Object obj) {
        if (14 == i) {
            if (obj == null) {
                updateRegistration(0, (BaseObservable) null);
                synchronized (this) {
                    this.mDirtyFlags |= 1;
                }
                notifyPropertyChanged(14);
                requestRebind();
                return true;
            }
            throw new ClassCastException();
        }
        if (13 == i) {
            ObservableKeyedArrayList observableKeyedArrayList = (ObservableKeyedArrayList) obj;
            updateRegistration(1, observableKeyedArrayList);
            this.mFiles = observableKeyedArrayList;
            synchronized (this) {
                this.mDirtyFlags |= 2;
            }
            notifyPropertyChanged(13);
            requestRebind();
            return true;
        }
        if (15 == i) {
            this.mFilesRowConfigurationHandler = (TunnelListFragment$onViewStateRestored$2) obj;
            synchronized (this) {
                this.mDirtyFlags |= 16;
            }
            notifyPropertyChanged(15);
            requestRebind();
            return true;
        }
        if (20 == i) {
            ObservableBoolean observableBoolean = (ObservableBoolean) obj;
            updateRegistration(2, observableBoolean);
            this.mIsDeleting = observableBoolean;
            synchronized (this) {
                this.mDirtyFlags |= 4;
            }
            notifyPropertyChanged(20);
            requestRebind();
            return true;
        }
        if (50 == i) {
            ObservableKeyedArrayList observableKeyedArrayList2 = (ObservableKeyedArrayList) obj;
            updateRegistration(3, observableKeyedArrayList2);
            this.mTunnels = observableKeyedArrayList2;
            synchronized (this) {
                this.mDirtyFlags |= 8;
            }
            notifyPropertyChanged(50);
            requestRebind();
            return true;
        }
        if (49 != i) {
            return false;
        }
        this.mTunnelRowConfigurationHandler = (TunnelListFragment$onViewStateRestored$2) obj;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(49);
        requestRebind();
        return true;
    }
}
