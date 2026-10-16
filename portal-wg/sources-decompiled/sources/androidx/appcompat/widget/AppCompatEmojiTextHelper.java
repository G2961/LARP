package androidx.appcompat.widget;

import android.R;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.InputFilter;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.R$styleable;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.graphics.drawable.WrappedDrawable;
import androidx.core.graphics.drawable.WrappedDrawableApi14;
import androidx.core.os.BundleKt;
import androidx.core.view.MenuHostHelper;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.viewsintegration.EmojiInputConnection;
import androidx.emoji2.viewsintegration.EmojiKeyListener;
import androidx.emoji2.viewsintegration.EmojiTextWatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentKt;
import com.portal.wg.lite.crypto.KeyPair;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class AppCompatEmojiTextHelper {
    public static final int[] TINT_ATTRS = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public final /* synthetic */ int $r8$classId = 3;
    public Object mEmojiTextViewHelper;
    public View mView;

    public /* synthetic */ AppCompatEmojiTextHelper() {
    }

    public InputFilter[] getFilters(InputFilter[] inputFilterArr) {
        return ((FragmentKt) ((Fragment.AnonymousClass7) this.mEmojiTextViewHelper).this$0).getFilters(inputFilterArr);
    }

    public KeyListener getKeyListener(KeyListener keyListener) {
        if (!(keyListener instanceof NumberKeyListener)) {
            ((KeyPair) ((Fragment.AnonymousClass7) this.mEmojiTextViewHelper).this$0).getClass();
            if (keyListener instanceof EmojiKeyListener) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            if (keyListener instanceof NumberKeyListener) {
                return keyListener;
            }
            return new EmojiKeyListener(keyListener);
        }
        return keyListener;
    }

    public void loadFromAttributes(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes;
        switch (this.$r8$classId) {
            case 0:
                obtainStyledAttributes = ((TextView) this.mView).getContext().obtainStyledAttributes(attributeSet, R$styleable.AppCompatTextView, i, 0);
                try {
                    boolean z = true;
                    if (obtainStyledAttributes.hasValue(14)) {
                        z = obtainStyledAttributes.getBoolean(14, true);
                    }
                    obtainStyledAttributes.recycle();
                    ((FragmentKt) ((Fragment.AnonymousClass7) this.mEmojiTextViewHelper).this$0).setEnabled(z);
                    return;
                } finally {
                }
            case 1:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.mView;
                MenuHostHelper obtainStyledAttributes2 = MenuHostHelper.obtainStyledAttributes(absSeekBar.getContext(), attributeSet, TINT_ATTRS, i);
                Drawable drawableIfKnown = obtainStyledAttributes2.getDrawableIfKnown(0);
                if (drawableIfKnown != null) {
                    if (drawableIfKnown instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) drawableIfKnown;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i2 = 0; i2 < numberOfFrames; i2++) {
                            Drawable tileify = tileify(animationDrawable.getFrame(i2), true);
                            tileify.setLevel(10000);
                            animationDrawable2.addFrame(tileify, animationDrawable.getDuration(i2));
                        }
                        animationDrawable2.setLevel(10000);
                        drawableIfKnown = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(drawableIfKnown);
                }
                Drawable drawableIfKnown2 = obtainStyledAttributes2.getDrawableIfKnown(1);
                if (drawableIfKnown2 != null) {
                    absSeekBar.setProgressDrawable(tileify(drawableIfKnown2, false));
                }
                obtainStyledAttributes2.recycle();
                return;
            default:
                obtainStyledAttributes = ((EditText) this.mView).getContext().obtainStyledAttributes(attributeSet, R$styleable.AppCompatTextView, i, 0);
                try {
                    boolean z2 = true;
                    if (obtainStyledAttributes.hasValue(14)) {
                        z2 = obtainStyledAttributes.getBoolean(14, true);
                    }
                    obtainStyledAttributes.recycle();
                    EmojiTextWatcher emojiTextWatcher = (EmojiTextWatcher) ((KeyPair) ((Fragment.AnonymousClass7) this.mEmojiTextViewHelper).this$0).publicKey;
                    if (emojiTextWatcher.mEnabled != z2) {
                        if (emojiTextWatcher.mInitCallback != null) {
                            EmojiCompat emojiCompat = EmojiCompat.get();
                            SwitchCompat.EmojiCompatInitCallback emojiCompatInitCallback = emojiTextWatcher.mInitCallback;
                            emojiCompat.getClass();
                            BundleKt.checkNotNull(emojiCompatInitCallback, "initCallback cannot be null");
                            ReentrantReadWriteLock reentrantReadWriteLock = emojiCompat.mInitLock;
                            reentrantReadWriteLock.writeLock().lock();
                            try {
                                emojiCompat.mInitCallbacks.remove(emojiCompatInitCallback);
                            } finally {
                                reentrantReadWriteLock.writeLock().unlock();
                            }
                        }
                        emojiTextWatcher.mEnabled = z2;
                        if (z2) {
                            EmojiTextWatcher.processTextOnEnablingEvent(emojiTextWatcher.mEditText, EmojiCompat.get().getLoadState());
                            return;
                        }
                        return;
                    }
                    return;
                } finally {
                }
        }
    }

    public EmojiInputConnection onCreateInputConnection(InputConnection inputConnection, EditorInfo editorInfo) {
        Fragment.AnonymousClass7 anonymousClass7 = (Fragment.AnonymousClass7) this.mEmojiTextViewHelper;
        if (inputConnection == null) {
            anonymousClass7.getClass();
            inputConnection = null;
        } else {
            KeyPair keyPair = (KeyPair) anonymousClass7.this$0;
            keyPair.getClass();
            if (!(inputConnection instanceof EmojiInputConnection)) {
                inputConnection = new EmojiInputConnection((EditText) keyPair.privateKey, inputConnection, editorInfo);
            }
        }
        return (EmojiInputConnection) inputConnection;
    }

    public void setAllCaps(boolean z) {
        ((FragmentKt) ((Fragment.AnonymousClass7) this.mEmojiTextViewHelper).this$0).setAllCaps(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable tileify(Drawable drawable, boolean z) {
        boolean z2;
        if (drawable instanceof WrappedDrawable) {
            ((WrappedDrawableApi14) ((WrappedDrawable) drawable)).getClass();
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i = 0; i < numberOfLayers; i++) {
                    int id = layerDrawable.getId(i);
                    Drawable drawable2 = layerDrawable.getDrawable(i);
                    if (id != 16908301 && id != 16908303) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    drawableArr[i] = tileify(drawable2, z2);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i2 = 0; i2 < numberOfLayers; i2++) {
                    layerDrawable2.setId(i2, layerDrawable.getId(i2));
                    layerDrawable2.setLayerGravity(i2, layerDrawable.getLayerGravity(i2));
                    layerDrawable2.setLayerWidth(i2, layerDrawable.getLayerWidth(i2));
                    layerDrawable2.setLayerHeight(i2, layerDrawable.getLayerHeight(i2));
                    layerDrawable2.setLayerInsetLeft(i2, layerDrawable.getLayerInsetLeft(i2));
                    layerDrawable2.setLayerInsetRight(i2, layerDrawable.getLayerInsetRight(i2));
                    layerDrawable2.setLayerInsetTop(i2, layerDrawable.getLayerInsetTop(i2));
                    layerDrawable2.setLayerInsetBottom(i2, layerDrawable.getLayerInsetBottom(i2));
                    layerDrawable2.setLayerInsetStart(i2, layerDrawable.getLayerInsetStart(i2));
                    layerDrawable2.setLayerInsetEnd(i2, layerDrawable.getLayerInsetEnd(i2));
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (((Bitmap) this.mEmojiTextViewHelper) == null) {
                    this.mEmojiTextViewHelper = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                if (z) {
                    return new ClipDrawable(shapeDrawable, 3, 1);
                }
                return shapeDrawable;
            }
        }
        return drawable;
    }

    public AppCompatEmojiTextHelper(TextView textView) {
        this.mView = textView;
        this.mEmojiTextViewHelper = new Fragment.AnonymousClass7(textView);
    }

    public AppCompatEmojiTextHelper(AbsSeekBar absSeekBar) {
        this.mView = absSeekBar;
    }

    public AppCompatEmojiTextHelper(EditText editText) {
        this.mView = editText;
        this.mEmojiTextViewHelper = new Fragment.AnonymousClass7(editText);
    }
}
