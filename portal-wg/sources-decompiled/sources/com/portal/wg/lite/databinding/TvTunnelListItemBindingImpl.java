package com.portal.wg.lite.databinding;

import android.view.View;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentKt;
import com.google.android.material.textview.MaterialTextView;
import com.portal.wg.lite.backend.Tunnel;
import com.portal.wg.lite.model.ObservableTunnel;
import com.portal.wg.lite.widget.TvCardView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class TvTunnelListItemBindingImpl extends ViewDataBinding {
    public long mDirtyFlags;
    public ObservableBoolean mIsDeleting;
    public ObservableBoolean mIsFocused;
    public ObservableTunnel mItem;
    public final TvCardView mboundView0;
    public final MaterialTextView tunnelDelete;
    public final MaterialTextView tunnelName;
    public final MaterialTextView tunnelTransfer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TvTunnelListItemBindingImpl(View view) {
        super(null, view, 3);
        Object[] mapBindings = ViewDataBinding.mapBindings(view, 4, null);
        MaterialTextView materialTextView = (MaterialTextView) mapBindings[3];
        MaterialTextView materialTextView2 = (MaterialTextView) mapBindings[1];
        MaterialTextView materialTextView3 = (MaterialTextView) mapBindings[2];
        this.tunnelDelete = materialTextView;
        this.tunnelName = materialTextView2;
        this.tunnelTransfer = materialTextView3;
        this.mDirtyFlags = -1L;
        TvCardView tvCardView = (TvCardView) mapBindings[0];
        this.mboundView0 = tvCardView;
        tvCardView.setTag(null);
        this.tunnelDelete.setTag(null);
        this.tunnelName.setTag(null);
        this.tunnelTransfer.setTag(null);
        setRootTag(view);
        synchronized (this) {
            this.mDirtyFlags = 64L;
        }
        requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x007a  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void executeBindings() {
        long j;
        boolean z;
        long j2;
        boolean z2;
        int i;
        boolean z3;
        long j3;
        long j4;
        long j5;
        long j6;
        String str;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ObservableTunnel observableTunnel = this.mItem;
        ObservableBoolean observableBoolean = this.mIsFocused;
        ObservableBoolean observableBoolean2 = this.mIsDeleting;
        String str2 = null;
        Tunnel.State state = null;
        int i2 = 0;
        if ((113 & j) != 0) {
            if ((j & 97) != 0 && observableTunnel != null) {
                str = observableTunnel.name;
            } else {
                str = null;
            }
            if ((j & 81) != 0) {
                if (observableTunnel != null) {
                    state = observableTunnel.state;
                }
                if (state == Tunnel.State.UP) {
                    z = true;
                } else {
                    z = false;
                }
                str2 = str;
                j2 = j & 70;
                if (j2 == 0) {
                    if (observableBoolean2 != null) {
                        z2 = observableBoolean2.mValue;
                    } else {
                        z2 = false;
                    }
                    if (j2 != 0) {
                        if (z2) {
                            j |= 256;
                        } else {
                            j |= 128;
                        }
                    }
                    if ((j & 68) != 0) {
                        if (z2) {
                            j6 = 1024;
                        } else {
                            j6 = 512;
                        }
                        j |= j6;
                    }
                    if ((j & 68) != 0 && z2) {
                        i = 8;
                    } else {
                        i = 0;
                    }
                } else {
                    z2 = false;
                    i = 0;
                }
                if ((j & 256) == 0 && observableBoolean != null) {
                    z3 = observableBoolean.mValue;
                } else {
                    z3 = false;
                }
                j3 = j & 70;
                if (j3 != 0) {
                    if (!z2) {
                        z3 = false;
                    }
                    if (j3 != 0) {
                        if (z3) {
                            j5 = 4096;
                        } else {
                            j5 = 2048;
                        }
                        j |= j5;
                    }
                    if (!z3) {
                        i2 = 8;
                    }
                }
                if ((j & 68) == 0) {
                    TvCardView card = this.mboundView0;
                    j4 = 0;
                    Intrinsics.checkNotNullParameter(card, "card");
                    card.isDeleting = z2;
                    card.refreshDrawableState();
                    this.tunnelTransfer.setVisibility(i);
                } else {
                    j4 = 0;
                }
                if ((j & 81) != j4) {
                    TvCardView card2 = this.mboundView0;
                    Intrinsics.checkNotNullParameter(card2, "card");
                    card2.isUp = z;
                    card2.refreshDrawableState();
                }
                if ((j & 70) != j4) {
                    this.tunnelDelete.setVisibility(i2);
                }
                if ((j & 97) == j4) {
                    FragmentKt.setText(this.tunnelName, str2);
                    return;
                }
                return;
            }
            str2 = str;
        }
        z = false;
        j2 = j & 70;
        if (j2 == 0) {
        }
        if ((j & 256) == 0) {
        }
        z3 = false;
        j3 = j & 70;
        if (j3 != 0) {
        }
        if ((j & 68) == 0) {
        }
        if ((j & 81) != j4) {
        }
        if ((j & 70) != j4) {
        }
        if ((j & 97) == j4) {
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
                if (i == 2) {
                    if (i2 == 0) {
                        synchronized (this) {
                            this.mDirtyFlags |= 4;
                        }
                        return true;
                    }
                    return false;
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
        if (i2 == 0) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i2 == 44) {
            synchronized (this) {
                this.mDirtyFlags |= 16;
            }
            return true;
        }
        if (i2 == 30) {
            synchronized (this) {
                this.mDirtyFlags |= 32;
            }
            return true;
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean setVariable(int i, Object obj) {
        if (22 == i) {
            ObservableTunnel observableTunnel = (ObservableTunnel) obj;
            updateRegistration(0, observableTunnel);
            this.mItem = observableTunnel;
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            notifyPropertyChanged(22);
            requestRebind();
            return true;
        }
        if (21 == i) {
            ObservableBoolean observableBoolean = (ObservableBoolean) obj;
            updateRegistration(1, observableBoolean);
            this.mIsFocused = observableBoolean;
            synchronized (this) {
                this.mDirtyFlags |= 2;
            }
            notifyPropertyChanged(21);
            requestRebind();
            return true;
        }
        if (20 == i) {
            ObservableBoolean observableBoolean2 = (ObservableBoolean) obj;
            updateRegistration(2, observableBoolean2);
            this.mIsDeleting = observableBoolean2;
            synchronized (this) {
                this.mDirtyFlags |= 4;
            }
            notifyPropertyChanged(20);
            requestRebind();
            return true;
        }
        if (26 != i) {
            return false;
        }
        return true;
    }
}
