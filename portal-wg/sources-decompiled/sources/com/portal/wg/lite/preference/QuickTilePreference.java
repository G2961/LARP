package com.portal.wg.lite.preference;

import android.app.StatusBarManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.util.AttributeSet;
import androidx.preference.Preference;
import com.portal.wg.lite.QuickTileService;
import com.portal.wg.lite.R;
import com.portal.wg.lite.config.Peer$$ExternalSyntheticLambda1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class QuickTilePreference extends Preference {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickTilePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.preference.Preference
    public final CharSequence getSummary() {
        String string = this.mContext.getString(R.string.quick_settings_tile_add_summary);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // androidx.preference.Preference
    public final CharSequence getTitle() {
        String string = this.mContext.getString(R.string.quick_settings_tile_add_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // androidx.preference.Preference
    public final void onClick() {
        Context context = this.mContext;
        ((StatusBarManager) context.getSystemService(StatusBarManager.class)).requestAddTileService(new ComponentName(context, (Class<?>) QuickTileService.class), context.getString(R.string.quick_settings_tile_action), Icon.createWithResource(context, R.drawable.ic_tile), context.getMainExecutor(), new Peer$$ExternalSyntheticLambda1(this, 13));
    }
}
