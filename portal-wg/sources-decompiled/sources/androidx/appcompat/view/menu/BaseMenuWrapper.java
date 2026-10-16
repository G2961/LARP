package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.IntentFilter;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.AppCompatDelegateImpl;
import androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager$1;
import androidx.collection.SimpleArrayMap;
import androidx.core.internal.view.SupportMenuItem;
import androidx.core.os.CancellationSignal;
import androidx.core.view.MenuHostHelper;
import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import androidx.fragment.app.SpecialEffectsController$FragmentStateManagerOperation;
import com.google.zxing.common.BitArray;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class BaseMenuWrapper {
    public Object mContext;
    public Object mMenuItems;

    public BaseMenuWrapper(Context context) {
        this.mContext = context;
    }

    public void cleanup() {
        AppCompatDelegateImpl$AutoNightModeManager$1 appCompatDelegateImpl$AutoNightModeManager$1 = (AppCompatDelegateImpl$AutoNightModeManager$1) this.mContext;
        if (appCompatDelegateImpl$AutoNightModeManager$1 != null) {
            try {
                ((AppCompatDelegateImpl) this.mMenuItems).mContext.unregisterReceiver(appCompatDelegateImpl$AutoNightModeManager$1);
            } catch (IllegalArgumentException unused) {
            }
            this.mContext = null;
        }
    }

    public void completeSpecialEffect() {
        SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = (SpecialEffectsController$FragmentStateManagerOperation) this.mContext;
        CancellationSignal cancellationSignal = (CancellationSignal) this.mMenuItems;
        LinkedHashSet linkedHashSet = specialEffectsController$FragmentStateManagerOperation.specialEffectsSignals;
        if (linkedHashSet.remove(cancellationSignal) && linkedHashSet.isEmpty()) {
            specialEffectsController$FragmentStateManagerOperation.complete();
        }
    }

    public abstract IntentFilter createIntentFilterForBroadcastReceiver();

    public abstract int getApplyableNightMode();

    public MenuItem getMenuItemWrapper(MenuItem menuItem) {
        if (menuItem instanceof SupportMenuItem) {
            SupportMenuItem supportMenuItem = (SupportMenuItem) menuItem;
            if (((SimpleArrayMap) this.mMenuItems) == null) {
                this.mMenuItems = new SimpleArrayMap(0);
            }
            MenuItem menuItem2 = (MenuItem) ((SimpleArrayMap) this.mMenuItems).get(supportMenuItem);
            if (menuItem2 == null) {
                MenuItemWrapperICS menuItemWrapperICS = new MenuItemWrapperICS((Context) this.mContext, supportMenuItem);
                ((SimpleArrayMap) this.mMenuItems).put(supportMenuItem, menuItemWrapperICS);
                return menuItemWrapperICS;
            }
            return menuItem2;
        }
        return menuItem;
    }

    public boolean isVisibilityUnchanged() {
        SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = (SpecialEffectsController$FragmentStateManagerOperation) this.mContext;
        View view = specialEffectsController$FragmentStateManagerOperation.fragment.mView;
        Intrinsics.checkNotNullExpressionValue(view, "operation.fragment.mView");
        int i = 4;
        if (view.getAlpha() != 0.0f || view.getVisibility() != 0) {
            int visibility = view.getVisibility();
            if (visibility != 0) {
                if (visibility != 4) {
                    if (visibility == 8) {
                        i = 3;
                    } else {
                        throw new IllegalArgumentException(Fragment$$ExternalSyntheticOutline0.m("Unknown visibility ", visibility));
                    }
                }
            } else {
                i = 2;
            }
        }
        int i2 = specialEffectsController$FragmentStateManagerOperation.finalState;
        if (i != i2) {
            if (i == 2 || i2 == 2) {
                return false;
            }
            return true;
        }
        return true;
    }

    public abstract void onChange();

    public abstract String parseInformation();

    public void setup() {
        cleanup();
        IntentFilter createIntentFilterForBroadcastReceiver = createIntentFilterForBroadcastReceiver();
        if (createIntentFilterForBroadcastReceiver.countActions() == 0) {
            return;
        }
        if (((AppCompatDelegateImpl$AutoNightModeManager$1) this.mContext) == null) {
            this.mContext = new AppCompatDelegateImpl$AutoNightModeManager$1(0, this);
        }
        ((AppCompatDelegateImpl) this.mMenuItems).mContext.registerReceiver((AppCompatDelegateImpl$AutoNightModeManager$1) this.mContext, createIntentFilterForBroadcastReceiver);
    }

    public BaseMenuWrapper(BitArray bitArray) {
        this.mContext = bitArray;
        this.mMenuItems = new MenuHostHelper(bitArray);
    }

    public BaseMenuWrapper(SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation, CancellationSignal cancellationSignal) {
        this.mContext = specialEffectsController$FragmentStateManagerOperation;
        this.mMenuItems = cancellationSignal;
    }

    public BaseMenuWrapper(AppCompatDelegateImpl appCompatDelegateImpl) {
        this.mMenuItems = appCompatDelegateImpl;
    }
}
