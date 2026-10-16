package com.google.android.material.internal;

import android.text.TextPaint;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipDrawable;
import com.google.android.material.resources.TextAppearance;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class TextDrawableHelper {
    public final WeakReference delegate;
    public TextAppearance textAppearance;
    public float textWidth;
    public final TextPaint textPaint = new TextPaint(1);
    public final Chip.AnonymousClass1 fontCallback = new Chip.AnonymousClass1(1, this);
    public boolean textSizeDirty = true;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public interface TextDrawableDelegate {
        int[] getState();
    }

    public TextDrawableHelper(ChipDrawable chipDrawable) {
        this.delegate = new WeakReference(null);
        this.delegate = new WeakReference(chipDrawable);
    }

    public final float getTextWidth(String str) {
        float measureText;
        if (!this.textSizeDirty) {
            return this.textWidth;
        }
        TextPaint textPaint = this.textPaint;
        if (str == null) {
            measureText = 0.0f;
        } else {
            measureText = textPaint.measureText((CharSequence) str, 0, str.length());
        }
        this.textWidth = measureText;
        if (str != null) {
            Math.abs(textPaint.getFontMetrics().ascent);
        }
        this.textSizeDirty = false;
        return this.textWidth;
    }
}
