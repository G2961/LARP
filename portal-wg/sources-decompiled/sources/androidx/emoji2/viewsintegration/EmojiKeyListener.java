package androidx.emoji2.viewsintegration;

import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.View;
import androidx.collection.internal.Lock;
import com.portal.wg.lite.crypto.KeyPair;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class EmojiKeyListener implements KeyListener {
    public final Lock mEmojiCompatHandleKeyDownHelper;
    public final KeyListener mKeyListener;

    public EmojiKeyListener(KeyListener keyListener) {
        Lock lock = new Lock(20);
        this.mKeyListener = keyListener;
        this.mEmojiCompatHandleKeyDownHelper = lock;
    }

    @Override // android.text.method.KeyListener
    public final void clearMetaKeyState(View view, Editable editable, int i) {
        this.mKeyListener.clearMetaKeyState(view, editable, i);
    }

    @Override // android.text.method.KeyListener
    public final int getInputType() {
        return this.mKeyListener.getInputType();
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyDown(View view, Editable editable, int i, KeyEvent keyEvent) {
        boolean delete;
        boolean z;
        this.mEmojiCompatHandleKeyDownHelper.getClass();
        if (i != 67) {
            if (i != 112) {
                delete = false;
            } else {
                delete = KeyPair.delete(editable, keyEvent, true);
            }
        } else {
            delete = KeyPair.delete(editable, keyEvent, false);
        }
        if (delete) {
            MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
            z = true;
        } else {
            z = false;
        }
        if (z || this.mKeyListener.onKeyDown(view, editable, i, keyEvent)) {
            return true;
        }
        return false;
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.mKeyListener.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyUp(View view, Editable editable, int i, KeyEvent keyEvent) {
        return this.mKeyListener.onKeyUp(view, editable, i, keyEvent);
    }
}
