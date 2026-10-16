package androidx.emoji2.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.style.ReplacementSpan;
import androidx.core.os.BundleKt;
import androidx.emoji2.text.flatbuffer.MetadataItem;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class TypefaceEmojiSpan extends ReplacementSpan {
    public final EmojiMetadata mMetadata;
    public final Paint.FontMetricsInt mTmpFontMetrics = new Paint.FontMetricsInt();
    public float mRatio = 1.0f;

    public TypefaceEmojiSpan(EmojiMetadata emojiMetadata) {
        BundleKt.checkNotNull(emojiMetadata, "metadata cannot be null");
        this.mMetadata = emojiMetadata;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        EmojiCompat.get().getClass();
        EmojiMetadata emojiMetadata = this.mMetadata;
        MetadataRepo metadataRepo = emojiMetadata.mMetadataRepo;
        Typeface typeface = (Typeface) metadataRepo.mTypeface;
        Typeface typeface2 = paint.getTypeface();
        paint.setTypeface(typeface);
        canvas.drawText((char[]) metadataRepo.mEmojiCharArray, emojiMetadata.mIndex * 2, 2, f, i4, paint);
        paint.setTypeface(typeface2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        short s;
        Paint.FontMetricsInt fontMetricsInt2 = this.mTmpFontMetrics;
        paint.getFontMetricsInt(fontMetricsInt2);
        float abs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        EmojiMetadata emojiMetadata = this.mMetadata;
        MetadataItem metadataItem = emojiMetadata.getMetadataItem();
        int __offset = metadataItem.__offset(14);
        short s2 = 0;
        if (__offset != 0) {
            s = ((ByteBuffer) metadataItem.bb).getShort(__offset + metadataItem.bb_pos);
        } else {
            s = 0;
        }
        this.mRatio = abs / s;
        MetadataItem metadataItem2 = emojiMetadata.getMetadataItem();
        int __offset2 = metadataItem2.__offset(14);
        if (__offset2 != 0) {
            ((ByteBuffer) metadataItem2.bb).getShort(__offset2 + metadataItem2.bb_pos);
        }
        MetadataItem metadataItem3 = emojiMetadata.getMetadataItem();
        int __offset3 = metadataItem3.__offset(12);
        if (__offset3 != 0) {
            s2 = ((ByteBuffer) metadataItem3.bb).getShort(__offset3 + metadataItem3.bb_pos);
        }
        short s3 = (short) (s2 * this.mRatio);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s3;
    }
}
