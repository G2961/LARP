package androidx.appcompat.widget;

import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.DrawableCompat$Api21Impl;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class AppCompatCheckedTextViewHelper {
    public final boolean mHasCheckMarkTint = false;
    public final boolean mHasCheckMarkTintMode = false;
    public boolean mSkipNextApply;
    public final AppCompatCheckedTextView mView;

    public AppCompatCheckedTextViewHelper(AppCompatCheckedTextView appCompatCheckedTextView) {
        this.mView = appCompatCheckedTextView;
    }

    public final void applyCheckMarkTint() {
        AppCompatCheckedTextView appCompatCheckedTextView = this.mView;
        Drawable checkMarkDrawable = appCompatCheckedTextView.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.mHasCheckMarkTint || this.mHasCheckMarkTintMode) {
                Drawable mutate = checkMarkDrawable.mutate();
                if (this.mHasCheckMarkTint) {
                    DrawableCompat$Api21Impl.setTintList(mutate, null);
                }
                if (this.mHasCheckMarkTintMode) {
                    DrawableCompat$Api21Impl.setTintMode(mutate, null);
                }
                if (mutate.isStateful()) {
                    mutate.setState(appCompatCheckedTextView.getDrawableState());
                }
                appCompatCheckedTextView.setCheckMarkDrawable(mutate);
            }
        }
    }
}
