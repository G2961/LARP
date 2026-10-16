package com.portal.wg.lite.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.material.card.MaterialCardView;
import com.portal.wg.lite.R;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class TvCardView extends MaterialCardView {
    public boolean isDeleting;
    public boolean isUp;
    public static final int[] STATE_IS_UP = {R.attr.state_isUp};
    public static final int[] STATE_IS_DELETING = {R.attr.state_isDeleting};

    public TvCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.google.android.material.card.MaterialCardView, android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i) {
        boolean z = this.isUp;
        if (!z && !this.isDeleting) {
            int[] onCreateDrawableState = super.onCreateDrawableState(i);
            Intrinsics.checkNotNullExpressionValue(onCreateDrawableState, "onCreateDrawableState(...)");
            return onCreateDrawableState;
        }
        int[] onCreateDrawableState2 = super.onCreateDrawableState(i + (z ? 1 : 0) + (this.isDeleting ? 1 : 0));
        if (this.isUp) {
            View.mergeDrawableStates(onCreateDrawableState2, STATE_IS_UP);
        }
        if (this.isDeleting) {
            View.mergeDrawableStates(onCreateDrawableState2, STATE_IS_DELETING);
        }
        Intrinsics.checkNotNull(onCreateDrawableState2);
        return onCreateDrawableState2;
    }
}
