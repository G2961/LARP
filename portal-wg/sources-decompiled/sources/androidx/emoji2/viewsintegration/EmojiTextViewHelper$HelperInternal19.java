package androidx.emoji2.viewsintegration;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import androidx.fragment.app.FragmentKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class EmojiTextViewHelper$HelperInternal19 extends FragmentKt {
    public final EmojiInputFilter mEmojiInputFilter;
    public boolean mEnabled = true;
    public final TextView mTextView;

    public EmojiTextViewHelper$HelperInternal19(TextView textView) {
        this.mTextView = textView;
        this.mEmojiInputFilter = new EmojiInputFilter(textView);
    }

    @Override // androidx.fragment.app.FragmentKt
    public final InputFilter[] getFilters(InputFilter[] inputFilterArr) {
        if (!this.mEnabled) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof EmojiInputFilter) {
                    sparseArray.put(i, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (sparseArray.indexOfKey(i3) < 0) {
                    inputFilterArr2[i2] = inputFilterArr[i3];
                    i2++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i4 = 0;
        while (true) {
            EmojiInputFilter emojiInputFilter = this.mEmojiInputFilter;
            if (i4 < length2) {
                if (inputFilterArr[i4] == emojiInputFilter) {
                    return inputFilterArr;
                }
                i4++;
            } else {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = emojiInputFilter;
                return inputFilterArr3;
            }
        }
    }

    @Override // androidx.fragment.app.FragmentKt
    public final boolean isEnabled() {
        return this.mEnabled;
    }

    @Override // androidx.fragment.app.FragmentKt
    public final void setAllCaps(boolean z) {
        if (z) {
            TextView textView = this.mTextView;
            textView.setTransformationMethod(wrapTransformationMethod(textView.getTransformationMethod()));
        }
    }

    @Override // androidx.fragment.app.FragmentKt
    public final void setEnabled(boolean z) {
        this.mEnabled = z;
        TextView textView = this.mTextView;
        textView.setTransformationMethod(wrapTransformationMethod(textView.getTransformationMethod()));
        textView.setFilters(getFilters(textView.getFilters()));
    }

    @Override // androidx.fragment.app.FragmentKt
    public final TransformationMethod wrapTransformationMethod(TransformationMethod transformationMethod) {
        if (this.mEnabled) {
            if (transformationMethod instanceof EmojiTransformationMethod) {
                return transformationMethod;
            }
            if (transformationMethod instanceof PasswordTransformationMethod) {
                return transformationMethod;
            }
            return new EmojiTransformationMethod(transformationMethod);
        }
        if (transformationMethod instanceof EmojiTransformationMethod) {
            return ((EmojiTransformationMethod) transformationMethod).mTransformationMethod;
        }
        return transformationMethod;
    }
}
