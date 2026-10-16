package com.google.android.material.resources;

import android.graphics.Typeface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentKt;
import com.google.android.material.internal.CollapsingTextHelper;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class CancelableFontCallback extends FragmentKt {
    public final Fragment.AnonymousClass7 applyFont;
    public boolean cancelled;
    public final Typeface fallbackFont;

    public CancelableFontCallback(Fragment.AnonymousClass7 anonymousClass7, Typeface typeface) {
        this.fallbackFont = typeface;
        this.applyFont = anonymousClass7;
    }

    @Override // androidx.fragment.app.FragmentKt
    public final void onFontRetrievalFailed(int i) {
        if (!this.cancelled) {
            CollapsingTextHelper collapsingTextHelper = (CollapsingTextHelper) this.applyFont.this$0;
            if (collapsingTextHelper.setCollapsedTypefaceInternal(this.fallbackFont)) {
                collapsingTextHelper.recalculate(false);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentKt
    public final void onFontRetrieved(Typeface typeface, boolean z) {
        if (!this.cancelled) {
            CollapsingTextHelper collapsingTextHelper = (CollapsingTextHelper) this.applyFont.this$0;
            if (collapsingTextHelper.setCollapsedTypefaceInternal(typeface)) {
                collapsingTextHelper.recalculate(false);
            }
        }
    }
}
