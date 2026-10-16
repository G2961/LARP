package com.portal.wg.lite.widget;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.appcompat.app.WindowDecorActionBar;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.fragment.app.Fragment;
import com.google.android.material.card.MaterialCardViewHelper;
import com.google.android.material.textfield.DropdownMenuEndIconDelegate;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final /* synthetic */ class SlashDrawable$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ SlashDrawable$$ExternalSyntheticLambda0(int i, Object obj) {
        this.$r8$classId = i;
        this.f$0 = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                SlashDrawable slashDrawable = (SlashDrawable) this.f$0;
                Intrinsics.checkNotNullParameter(valueAnimator, "<unused var>");
                slashDrawable.invalidateSelf();
                return;
            case 1:
                ((View) ((WindowDecorActionBar) ((Fragment.AnonymousClass7) this.f$0).this$0).mContainerView.getParent()).invalidate();
                return;
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                MaterialCardViewHelper materialCardViewHelper = (MaterialCardViewHelper) this.f$0;
                materialCardViewHelper.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                materialCardViewHelper.checkedIcon.setAlpha((int) (255.0f * floatValue));
                materialCardViewHelper.checkedAnimationProgress = floatValue;
                return;
            default:
                DropdownMenuEndIconDelegate dropdownMenuEndIconDelegate = (DropdownMenuEndIconDelegate) this.f$0;
                dropdownMenuEndIconDelegate.getClass();
                dropdownMenuEndIconDelegate.endIconView.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }

    public /* synthetic */ SlashDrawable$$ExternalSyntheticLambda0(Fragment.AnonymousClass7 anonymousClass7, View view) {
        this.$r8$classId = 1;
        this.f$0 = anonymousClass7;
    }
}
