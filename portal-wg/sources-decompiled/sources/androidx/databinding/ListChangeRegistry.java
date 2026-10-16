package androidx.databinding;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.BundleKt;
import androidx.core.util.Pools$SynchronizedPool;
import androidx.databinding.ViewDataBinding;
import androidx.datastore.preferences.PreferencesProto$Value;
import com.portal.wg.lite.databinding.ItemChangeListener;
import com.portal.wg.lite.fragment.BaseFragment;
import com.portal.wg.lite.model.ObservableTunnel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ListChangeRegistry extends CallbackRegistry {
    public static final Pools$SynchronizedPool sListChanges = new Pools$SynchronizedPool(10);
    public static final AnonymousClass1 NOTIFIER_CALLBACK = new AnonymousClass1(0);

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: androidx.databinding.ListChangeRegistry$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 extends BundleKt {
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // androidx.core.os.BundleKt
        public final void onNotifyCallback(int i, Object obj, Object obj2, Object obj3) {
            switch (this.$r8$classId) {
                case 0:
                    ViewDataBinding.WeakListListener weakListListener = (ViewDataBinding.WeakListListener) obj;
                    ObservableList sender = (ObservableList) obj2;
                    ListChanges listChanges = (ListChanges) obj3;
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    weakListListener.onChanged(sender);
                                    return;
                                }
                                int i2 = listChanges.start;
                                int i3 = listChanges.count;
                                switch (weakListListener.$r8$classId) {
                                    case 0:
                                        weakListListener.onChanged(sender);
                                        return;
                                    case 1:
                                        Intrinsics.checkNotNullParameter(sender, "sender");
                                        ItemChangeListener itemChangeListener = (ItemChangeListener) weakListListener.mListener.get();
                                        if (itemChangeListener != null) {
                                            itemChangeListener.container.removeViews(i2, i3);
                                            return;
                                        } else {
                                            ((ObservableArrayList) sender).removeOnListChangedCallback(weakListListener);
                                            return;
                                        }
                                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                                        Intrinsics.checkNotNullParameter(sender, "sender");
                                        weakListListener.onChanged(sender);
                                        return;
                                    default:
                                        Intrinsics.checkNotNullParameter(sender, "sender");
                                        weakListListener.onChanged(sender);
                                        return;
                                }
                            }
                            int i4 = listChanges.start;
                            int i5 = listChanges.count;
                            switch (weakListListener.$r8$classId) {
                                case 0:
                                    weakListListener.onChanged(sender);
                                    return;
                                case 1:
                                    Intrinsics.checkNotNullParameter(sender, "sender");
                                    ItemChangeListener itemChangeListener2 = (ItemChangeListener) weakListListener.mListener.get();
                                    if (itemChangeListener2 != null) {
                                        ViewGroup viewGroup = itemChangeListener2.container;
                                        View[] viewArr = new View[i5];
                                        for (int i6 = 0; i6 < i5; i6++) {
                                            viewArr[i6] = viewGroup.getChildAt(i4 + i6);
                                        }
                                        viewGroup.removeViews(i4, i5);
                                        for (int i7 = 0; i7 < i5; i7++) {
                                            viewGroup.addView(viewArr[i7], i7);
                                        }
                                        return;
                                    }
                                    ((ObservableArrayList) sender).removeOnListChangedCallback(weakListListener);
                                    return;
                                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                                    Intrinsics.checkNotNullParameter(sender, "sender");
                                    weakListListener.onChanged(sender);
                                    return;
                                default:
                                    Intrinsics.checkNotNullParameter(sender, "sender");
                                    return;
                            }
                        }
                        int i8 = listChanges.start;
                        int i9 = listChanges.count;
                        switch (weakListListener.$r8$classId) {
                            case 0:
                                weakListListener.onChanged(sender);
                                return;
                            case 1:
                                Intrinsics.checkNotNullParameter(sender, "sender");
                                ItemChangeListener itemChangeListener3 = (ItemChangeListener) weakListListener.mListener.get();
                                if (itemChangeListener3 != null) {
                                    int i10 = i9 + i8;
                                    while (i8 < i10) {
                                        itemChangeListener3.container.addView(ItemChangeListener.access$getView(itemChangeListener3, i8, null));
                                        i8++;
                                    }
                                    return;
                                }
                                ((ObservableArrayList) sender).removeOnListChangedCallback(weakListListener);
                                return;
                            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                                Intrinsics.checkNotNullParameter(sender, "sender");
                                weakListListener.onChanged(sender);
                                return;
                            default:
                                Intrinsics.checkNotNullParameter(sender, "sender");
                                weakListListener.onChanged(sender);
                                return;
                        }
                    }
                    int i11 = listChanges.start;
                    int i12 = listChanges.count;
                    switch (weakListListener.$r8$classId) {
                        case 0:
                            weakListListener.onChanged(sender);
                            return;
                        case 1:
                            Intrinsics.checkNotNullParameter(sender, "sender");
                            ItemChangeListener itemChangeListener4 = (ItemChangeListener) weakListListener.mListener.get();
                            if (itemChangeListener4 != null) {
                                ViewGroup viewGroup2 = itemChangeListener4.container;
                                int i13 = i12 + i11;
                                while (i11 < i13) {
                                    View childAt = viewGroup2.getChildAt(i11);
                                    viewGroup2.removeViewAt(i11);
                                    viewGroup2.addView(ItemChangeListener.access$getView(itemChangeListener4, i11, childAt));
                                    i11++;
                                }
                                return;
                            }
                            ((ObservableArrayList) sender).removeOnListChangedCallback(weakListListener);
                            return;
                        case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                            Intrinsics.checkNotNullParameter(sender, "sender");
                            weakListListener.onChanged(sender);
                            return;
                        default:
                            Intrinsics.checkNotNullParameter(sender, "sender");
                            return;
                    }
                case 1:
                    ((Observable$OnPropertyChangedCallback) obj).onPropertyChanged(i, (BaseObservable) obj2);
                    return;
                default:
                    BaseFragment listener = (BaseFragment) obj;
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    listener.onSelectedTunnelChanged((ObservableTunnel) obj2, (ObservableTunnel) obj3);
                    return;
            }
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class ListChanges {
        public int count;
        public int start;
    }

    public ListChangeRegistry() {
        super(NOTIFIER_CALLBACK);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ListChanges acquire(int i, int i2) {
        ListChanges listChanges = (ListChanges) sListChanges.acquire();
        ListChanges listChanges2 = listChanges;
        if (listChanges == null) {
            listChanges2 = new Object();
        }
        listChanges2.start = i;
        listChanges2.count = i2;
        return listChanges2;
    }

    public final synchronized void notifyCallbacks(ObservableArrayList observableArrayList, int i, ListChanges listChanges) {
        super.notifyCallbacks((Object) observableArrayList, i, (Object) listChanges);
        sListChanges.release(listChanges);
    }

    @Override // androidx.databinding.CallbackRegistry
    public final /* bridge */ /* synthetic */ void notifyCallbacks(Object obj, int i, Object obj2) {
        throw null;
    }
}
