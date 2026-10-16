package com.portal.wg.lite.crypto;

import android.animation.Animator;
import android.content.Context;
import android.content.res.XmlResourceParser;
import android.graphics.Rect;
import android.os.Handler;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegateImpl;
import androidx.appcompat.view.ActionMode;
import androidx.cardview.widget.CardView;
import androidx.collection.ArraySetKt;
import androidx.collection.LongSparseArray;
import androidx.collection.SimpleArrayMap;
import androidx.collection.internal.Lock;
import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.app.ActivityRecreator;
import androidx.core.graphics.Insets;
import androidx.core.graphics.PaintCompat;
import androidx.core.provider.CallbackWithHandler$2;
import androidx.core.provider.FontRequest;
import androidx.core.provider.FontRequestWorker;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.emoji2.text.DefaultGlyphChecker;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.EmojiMetadata;
import androidx.emoji2.text.MetadataRepo;
import androidx.emoji2.text.TypefaceEmojiSpan;
import androidx.emoji2.text.flatbuffer.MetadataItem;
import androidx.emoji2.viewsintegration.EmojiEditableFactory;
import androidx.emoji2.viewsintegration.EmojiTextWatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentKt;
import androidx.fragment.app.FragmentManagerImpl;
import androidx.lifecycle.LiveData$1;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceGroupAdapter;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem;
import androidx.recyclerview.widget.ViewInfoStore$InfoRecord;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.internal.ViewUtils;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.client.android.BeepManager;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.detector.WhiteRectangleDetector;
import com.google.zxing.common.reedsolomon.GenericGF;
import com.google.zxing.pdf417.decoder.BoundingBox;
import com.google.zxing.pdf417.decoder.Codeword;
import com.google.zxing.pdf417.decoder.ec.ModulusGF;
import com.google.zxing.qrcode.decoder.Version;
import com.google.zxing.qrcode.detector.AlignmentPattern;
import com.google.zxing.qrcode.detector.AlignmentPatternFinder;
import com.google.zxing.qrcode.detector.FinderPattern;
import com.portal.wg.lite.config.Attribute;
import com.portal.wg.lite.config.BadConfigException;
import com.portal.wg.lite.config.Peer;
import com.portal.wg.lite.config.Peer$$ExternalSyntheticLambda0;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.Optional;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class KeyPair implements ActionMode.Callback, Preference.OnPreferenceClickListener, ExtendedFloatingActionButton.Size, OnApplyWindowInsetsListener {
    public final /* synthetic */ int $r8$classId;
    public Object privateKey;
    public Object publicKey;

    public /* synthetic */ KeyPair(int i, Object obj) {
        this.$r8$classId = i;
        this.publicKey = obj;
    }

    public static boolean delete(Editable editable, KeyEvent keyEvent, boolean z) {
        TypefaceEmojiSpan[] typefaceEmojiSpanArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (typefaceEmojiSpanArr = (TypefaceEmojiSpan[]) editable.getSpans(selectionStart, selectionEnd, TypefaceEmojiSpan.class)) != null && typefaceEmojiSpanArr.length > 0) {
                for (TypefaceEmojiSpan typefaceEmojiSpan : typefaceEmojiSpanArr) {
                    int spanStart = editable.getSpanStart(typefaceEmojiSpan);
                    int spanEnd = editable.getSpanEnd(typefaceEmojiSpan);
                    if ((z && spanStart == selectionStart) || ((!z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static int getSpanGroupIndex(int i, int i2) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            i3++;
            if (i3 == i2) {
                i4++;
                i3 = 0;
            } else if (i3 > i2) {
                i4++;
                i3 = 1;
            }
        }
        if (i3 + 1 > i2) {
            return i4 + 1;
        }
        return i4;
    }

    public static ResultPoint moveAway(ResultPoint resultPoint, float f, float f2) {
        float f3;
        float f4;
        float f5 = resultPoint.x;
        float f6 = resultPoint.y;
        if (f5 < f) {
            f3 = f5 - 1.0f;
        } else {
            f3 = f5 + 1.0f;
        }
        if (f6 < f2) {
            f4 = f6 - 1.0f;
        } else {
            f4 = f6 + 1.0f;
        }
        return new ResultPoint(f3, f4);
    }

    public static ResultPoint shiftPoint(ResultPoint resultPoint, ResultPoint resultPoint2, int i) {
        float f = resultPoint2.x;
        float f2 = resultPoint.x;
        float f3 = i + 1;
        float f4 = resultPoint2.y;
        float f5 = resultPoint.y;
        return new ResultPoint(f2 + ((f - f2) / f3), f5 + ((f4 - f5) / f3));
    }

    public KeyPair add(KeyPair keyPair) {
        ModulusGF modulusGF = (ModulusGF) this.privateKey;
        if (modulusGF.equals((ModulusGF) keyPair.privateKey)) {
            if (isZero()) {
                return keyPair;
            }
            if (keyPair.isZero()) {
                return this;
            }
            int[] iArr = (int[]) this.publicKey;
            int[] iArr2 = (int[]) keyPair.publicKey;
            if (iArr.length <= iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr.length];
            int length = iArr.length - iArr2.length;
            System.arraycopy(iArr, 0, iArr3, 0, length);
            for (int i = length; i < iArr.length; i++) {
                iArr3[i] = modulusGF.add(iArr2[i - length], iArr[i]);
            }
            return new KeyPair(modulusGF, iArr3);
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    public KeyPair addOrSubtract(KeyPair keyPair) {
        GenericGF genericGF = (GenericGF) this.privateKey;
        if (genericGF.equals((GenericGF) keyPair.privateKey)) {
            if (isZero()) {
                return keyPair;
            }
            if (keyPair.isZero()) {
                return this;
            }
            int[] iArr = (int[]) this.publicKey;
            int[] iArr2 = (int[]) keyPair.publicKey;
            if (iArr.length <= iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr.length];
            int length = iArr.length - iArr2.length;
            System.arraycopy(iArr, 0, iArr3, 0, length);
            for (int i = length; i < iArr.length; i++) {
                iArr3[i] = iArr2[i - length] ^ iArr[i];
            }
            return new KeyPair(genericGF, iArr3);
        }
        throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
    }

    public void addToPostLayout(RecyclerView.ViewHolder viewHolder, Version.ECB ecb) {
        SimpleArrayMap simpleArrayMap = (SimpleArrayMap) this.privateKey;
        ViewInfoStore$InfoRecord viewInfoStore$InfoRecord = (ViewInfoStore$InfoRecord) simpleArrayMap.get(viewHolder);
        if (viewInfoStore$InfoRecord == null) {
            viewInfoStore$InfoRecord = ViewInfoStore$InfoRecord.obtain();
            simpleArrayMap.put(viewHolder, viewInfoStore$InfoRecord);
        }
        viewInfoStore$InfoRecord.postInfo = ecb;
        viewInfoStore$InfoRecord.flags |= 8;
    }

    public float calculateModuleSizeOneWay(FinderPattern finderPattern, FinderPattern finderPattern2) {
        int i = (int) finderPattern.x;
        int i2 = (int) finderPattern.y;
        int i3 = (int) finderPattern2.x;
        int i4 = (int) finderPattern2.y;
        float sizeOfBlackWhiteBlackRunBothWays = sizeOfBlackWhiteBlackRunBothWays(i, i2, i3, i4);
        float sizeOfBlackWhiteBlackRunBothWays2 = sizeOfBlackWhiteBlackRunBothWays((int) finderPattern2.x, i4, (int) finderPattern.x, i2);
        if (Float.isNaN(sizeOfBlackWhiteBlackRunBothWays)) {
            return sizeOfBlackWhiteBlackRunBothWays2 / 7.0f;
        }
        if (Float.isNaN(sizeOfBlackWhiteBlackRunBothWays2)) {
            return sizeOfBlackWhiteBlackRunBothWays / 7.0f;
        }
        return (sizeOfBlackWhiteBlackRunBothWays + sizeOfBlackWhiteBlackRunBothWays2) / 14.0f;
    }

    public void dispatchOnFragmentActivityCreated(boolean z) {
        Fragment fragment = ((FragmentManagerImpl) this.publicKey).mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentActivityCreated(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.privateKey).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void dispatchOnFragmentAttached(boolean z) {
        FragmentManagerImpl fragmentManagerImpl = (FragmentManagerImpl) this.publicKey;
        AppCompatActivity appCompatActivity = fragmentManagerImpl.mHost.mContext;
        Fragment fragment = fragmentManagerImpl.mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentAttached(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.privateKey).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void dispatchOnFragmentCreated(boolean z) {
        Fragment fragment = ((FragmentManagerImpl) this.publicKey).mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentCreated(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.privateKey).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void dispatchOnFragmentDestroyed(boolean z) {
        Fragment fragment = ((FragmentManagerImpl) this.publicKey).mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentDestroyed(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.privateKey).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void dispatchOnFragmentDetached(boolean z) {
        Fragment fragment = ((FragmentManagerImpl) this.publicKey).mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentDetached(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.privateKey).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void dispatchOnFragmentPaused(boolean z) {
        Fragment fragment = ((FragmentManagerImpl) this.publicKey).mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentPaused(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.privateKey).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void dispatchOnFragmentPreAttached(boolean z) {
        FragmentManagerImpl fragmentManagerImpl = (FragmentManagerImpl) this.publicKey;
        AppCompatActivity appCompatActivity = fragmentManagerImpl.mHost.mContext;
        Fragment fragment = fragmentManagerImpl.mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentPreAttached(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.privateKey).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void dispatchOnFragmentPreCreated(boolean z) {
        Fragment fragment = ((FragmentManagerImpl) this.publicKey).mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentPreCreated(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.privateKey).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void dispatchOnFragmentResumed(boolean z) {
        Fragment fragment = ((FragmentManagerImpl) this.publicKey).mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentResumed(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.privateKey).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void dispatchOnFragmentSaveInstanceState(boolean z) {
        Fragment fragment = ((FragmentManagerImpl) this.publicKey).mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentSaveInstanceState(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.privateKey).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void dispatchOnFragmentStarted(boolean z) {
        Fragment fragment = ((FragmentManagerImpl) this.publicKey).mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentStarted(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.privateKey).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void dispatchOnFragmentStopped(boolean z) {
        Fragment fragment = ((FragmentManagerImpl) this.publicKey).mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentStopped(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.privateKey).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void dispatchOnFragmentViewCreated(boolean z) {
        Fragment fragment = ((FragmentManagerImpl) this.publicKey).mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentViewCreated(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.privateKey).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void dispatchOnFragmentViewDestroyed(boolean z) {
        Fragment fragment = ((FragmentManagerImpl) this.publicKey).mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentViewDestroyed(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.privateKey).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void ensureSize(int i) {
        int[] iArr = (int[]) this.privateKey;
        if (iArr == null) {
            int[] iArr2 = new int[Math.max(i, 10) + 1];
            this.privateKey = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i >= iArr.length) {
            int length = iArr.length;
            while (length <= i) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.privateKey = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            int[] iArr4 = (int[]) this.privateKey;
            Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
        }
    }

    public int evaluateAt(int i) {
        int i2 = 0;
        int i3 = 1;
        switch (this.$r8$classId) {
            case 21:
                int[] iArr = (int[]) this.publicKey;
                if (i == 0) {
                    return getCoefficient(0);
                }
                if (i == 1) {
                    int length = iArr.length;
                    int i4 = 0;
                    while (i2 < length) {
                        int i5 = iArr[i2];
                        GenericGF genericGF = GenericGF.AZTEC_DATA_12;
                        i4 ^= i5;
                        i2++;
                    }
                    return i4;
                }
                int i6 = iArr[0];
                int length2 = iArr.length;
                while (i3 < length2) {
                    i6 = ((GenericGF) this.privateKey).multiply(i, i6) ^ iArr[i3];
                    i3++;
                }
                return i6;
            default:
                ModulusGF modulusGF = (ModulusGF) this.privateKey;
                int[] iArr2 = (int[]) this.publicKey;
                if (i == 0) {
                    return getCoefficient(0);
                }
                if (i == 1) {
                    int length3 = iArr2.length;
                    int i7 = 0;
                    while (i2 < length3) {
                        i7 = modulusGF.add(i7, iArr2[i2]);
                        i2++;
                    }
                    return i7;
                }
                int i8 = iArr2[0];
                int length4 = iArr2.length;
                while (i3 < length4) {
                    i8 = modulusGF.add(modulusGF.multiply(i, i8), iArr2[i3]);
                    i3++;
                }
                return i8;
        }
    }

    public AlignmentPattern findAlignmentInRegion(float f, int i, int i2, float f2) {
        int i3;
        AlignmentPattern handlePossibleCenter;
        AlignmentPattern handlePossibleCenter2;
        int i4 = (int) (f2 * f);
        int max = Math.max(0, i - i4);
        BitMatrix bitMatrix = (BitMatrix) this.privateKey;
        int min = Math.min(bitMatrix.width - 1, i + i4) - max;
        float f3 = 3.0f * f;
        if (min >= f3) {
            int max2 = Math.max(0, i2 - i4);
            int min2 = Math.min(bitMatrix.height - 1, i2 + i4) - max2;
            if (min2 >= f3) {
                BitMatrix bitMatrix2 = (BitMatrix) this.privateKey;
                AlignmentPatternFinder alignmentPatternFinder = new AlignmentPatternFinder(bitMatrix2, max, max2, min, min2, f, (ResultPointCallback) this.publicKey);
                int i5 = alignmentPatternFinder.width;
                int i6 = alignmentPatternFinder.startX;
                int i7 = i5 + i6;
                int i8 = alignmentPatternFinder.height;
                int i9 = (i8 / 2) + alignmentPatternFinder.startY;
                int[] iArr = new int[3];
                for (int i10 = 0; i10 < i8; i10++) {
                    if ((i10 & 1) == 0) {
                        i3 = (i10 + 1) / 2;
                    } else {
                        i3 = -((i10 + 1) / 2);
                    }
                    int i11 = i3 + i9;
                    iArr[0] = 0;
                    iArr[1] = 0;
                    iArr[2] = 0;
                    int i12 = i6;
                    while (i12 < i7 && !bitMatrix2.get(i12, i11)) {
                        i12++;
                    }
                    int i13 = 0;
                    while (i12 < i7) {
                        if (bitMatrix2.get(i12, i11)) {
                            if (i13 == 1) {
                                iArr[1] = iArr[1] + 1;
                            } else if (i13 == 2) {
                                if (alignmentPatternFinder.foundPatternCross(iArr) && (handlePossibleCenter2 = alignmentPatternFinder.handlePossibleCenter(i11, i12, iArr)) != null) {
                                    return handlePossibleCenter2;
                                }
                                iArr[0] = iArr[2];
                                iArr[1] = 1;
                                iArr[2] = 0;
                                i13 = 1;
                            } else {
                                i13++;
                                iArr[i13] = iArr[i13] + 1;
                            }
                        } else {
                            if (i13 == 1) {
                                i13++;
                            }
                            iArr[i13] = iArr[i13] + 1;
                        }
                        i12++;
                    }
                    if (alignmentPatternFinder.foundPatternCross(iArr) && (handlePossibleCenter = alignmentPatternFinder.handlePossibleCenter(i11, i7, iArr)) != null) {
                        return handlePossibleCenter;
                    }
                }
                ArrayList arrayList = alignmentPatternFinder.possibleCenters;
                if (!arrayList.isEmpty()) {
                    return (AlignmentPattern) arrayList.get(0);
                }
                throw NotFoundException.INSTANCE;
            }
            throw NotFoundException.INSTANCE;
        }
        throw NotFoundException.INSTANCE;
    }

    public View findOneViewWithinBoundFlags(int i, int i2, int i3, int i4) {
        int i5;
        View childAt;
        Codeword codeword = (Codeword) this.publicKey;
        RecyclerView.LayoutManager.AnonymousClass1 anonymousClass1 = (RecyclerView.LayoutManager.AnonymousClass1) this.privateKey;
        int parentStart = anonymousClass1.getParentStart();
        int parentEnd = anonymousClass1.getParentEnd();
        if (i2 > i) {
            i5 = 1;
        } else {
            i5 = -1;
        }
        View view = null;
        while (i != i2) {
            switch (anonymousClass1.$r8$classId) {
                case 0:
                    childAt = anonymousClass1.this$0.getChildAt(i);
                    break;
                default:
                    childAt = anonymousClass1.this$0.getChildAt(i);
                    break;
            }
            int childStart = anonymousClass1.getChildStart(childAt);
            int childEnd = anonymousClass1.getChildEnd(childAt);
            codeword.endX = parentStart;
            codeword.bucket = parentEnd;
            codeword.value = childStart;
            codeword.rowNumber = childEnd;
            if (i3 != 0) {
                codeword.startX = i3;
                if (codeword.boundsMatch()) {
                    return childAt;
                }
            }
            if (i4 != 0) {
                codeword.startX = i4;
                if (codeword.boundsMatch()) {
                    view = childAt;
                }
            }
            i += i5;
        }
        return view;
    }

    public Codeword getCodewordNearby(int i) {
        Codeword codeword;
        Codeword codeword2;
        Codeword[] codewordArr = (Codeword[]) this.publicKey;
        Codeword codeword3 = codewordArr[imageRowToCodewordIndex(i)];
        if (codeword3 != null) {
            return codeword3;
        }
        for (int i2 = 1; i2 < 5; i2++) {
            int imageRowToCodewordIndex = imageRowToCodewordIndex(i) - i2;
            if (imageRowToCodewordIndex >= 0 && (codeword2 = codewordArr[imageRowToCodewordIndex]) != null) {
                return codeword2;
            }
            int imageRowToCodewordIndex2 = imageRowToCodewordIndex(i) + i2;
            if (imageRowToCodewordIndex2 < codewordArr.length && (codeword = codewordArr[imageRowToCodewordIndex2]) != null) {
                return codeword;
            }
        }
        return null;
    }

    public int getCoefficient(int i) {
        switch (this.$r8$classId) {
            case 21:
                return ((int[]) this.publicKey)[(r0.length - 1) - i];
            default:
                return ((int[]) this.publicKey)[(r0.length - 1) - i];
        }
    }

    public int getDegree() {
        int length;
        switch (this.$r8$classId) {
            case 21:
                length = ((int[]) this.publicKey).length;
                break;
            default:
                length = ((int[]) this.publicKey).length;
                break;
        }
        return length - 1;
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
    public int getHeight() {
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ExtendedFloatingActionButton extendedFloatingActionButton = ((ExtendedFloatingActionButton.AnonymousClass1) this.privateKey).this$0;
        ExtendedFloatingActionButton extendedFloatingActionButton2 = (ExtendedFloatingActionButton) this.publicKey;
        int i2 = extendedFloatingActionButton2.originalHeight;
        if (i2 == -1) {
            if (!(extendedFloatingActionButton2.getParent() instanceof View)) {
                return extendedFloatingActionButton.getMeasuredHeight();
            }
            View view = (View) extendedFloatingActionButton2.getParent();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null && layoutParams.height == -2) {
                return extendedFloatingActionButton.getMeasuredHeight();
            }
            int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
            if ((extendedFloatingActionButton2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) extendedFloatingActionButton2.getLayoutParams()) != null) {
                i = marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            } else {
                i = 0;
            }
            return (view.getHeight() - i) - paddingBottom;
        }
        if (i2 != 0 && i2 != -2) {
            return i2;
        }
        return extendedFloatingActionButton.getMeasuredHeight();
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
    public ViewGroup.LayoutParams getLayoutParams() {
        int i = ((ExtendedFloatingActionButton) this.publicKey).originalHeight;
        if (i == 0) {
            i = -2;
        }
        return new ViewGroup.LayoutParams(-1, i);
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
    public int getPaddingEnd() {
        return ((ExtendedFloatingActionButton) this.publicKey).extendedPaddingEnd;
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
    public int getPaddingStart() {
        return ((ExtendedFloatingActionButton) this.publicKey).extendedPaddingStart;
    }

    @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
    public int getWidth() {
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ExtendedFloatingActionButton.AnonymousClass1 anonymousClass1 = (ExtendedFloatingActionButton.AnonymousClass1) this.privateKey;
        ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) this.publicKey;
        if (!(extendedFloatingActionButton.getParent() instanceof View)) {
            return anonymousClass1.getWidth();
        }
        View view = (View) extendedFloatingActionButton.getParent();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null && layoutParams.width == -2) {
            return anonymousClass1.getWidth();
        }
        int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
        if ((extendedFloatingActionButton.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) extendedFloatingActionButton.getLayoutParams()) != null) {
            i = marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
        } else {
            i = 0;
        }
        return (view.getWidth() - i) - paddingRight;
    }

    public boolean hasGlyph(CharSequence charSequence, int i, int i2, EmojiMetadata emojiMetadata) {
        int i3;
        if (emojiMetadata.mHasGlyph == 0) {
            EmojiCompat.GlyphChecker glyphChecker = (EmojiCompat.GlyphChecker) this.publicKey;
            MetadataItem metadataItem = emojiMetadata.getMetadataItem();
            int __offset = metadataItem.__offset(8);
            if (__offset != 0) {
                ((ByteBuffer) metadataItem.bb).getShort(__offset + metadataItem.bb_pos);
            }
            DefaultGlyphChecker defaultGlyphChecker = (DefaultGlyphChecker) glyphChecker;
            defaultGlyphChecker.getClass();
            ThreadLocal threadLocal = DefaultGlyphChecker.sStringBuilder;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = defaultGlyphChecker.mTextPaint;
            String sb2 = sb.toString();
            int i4 = PaintCompat.$r8$clinit;
            if (PaintCompat.Api23Impl.hasGlyph(textPaint, sb2)) {
                i3 = 2;
            } else {
                i3 = 1;
            }
            emojiMetadata.mHasGlyph = i3;
        }
        if (emojiMetadata.mHasGlyph != 2) {
            return false;
        }
        return true;
    }

    public int imageRowToCodewordIndex(int i) {
        return i - ((BoundingBox) this.privateKey).minY;
    }

    public void invalidateSpanIndexCache() {
        ((SparseIntArray) this.privateKey).clear();
    }

    public boolean isValid(ResultPoint resultPoint) {
        float f = resultPoint.x;
        if (f >= 0.0f) {
            BitMatrix bitMatrix = (BitMatrix) this.privateKey;
            if (f < bitMatrix.width) {
                float f2 = resultPoint.y;
                if (f2 > 0.0f && f2 < bitMatrix.height) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public boolean isViewWithinBoundFlags(View view) {
        Codeword codeword = (Codeword) this.publicKey;
        RecyclerView.LayoutManager.AnonymousClass1 anonymousClass1 = (RecyclerView.LayoutManager.AnonymousClass1) this.privateKey;
        int parentStart = anonymousClass1.getParentStart();
        int parentEnd = anonymousClass1.getParentEnd();
        int childStart = anonymousClass1.getChildStart(view);
        int childEnd = anonymousClass1.getChildEnd(view);
        codeword.endX = parentStart;
        codeword.bucket = parentEnd;
        codeword.value = childStart;
        codeword.rowNumber = childEnd;
        codeword.startX = 24579;
        return codeword.boundsMatch();
    }

    public boolean isZero() {
        switch (this.$r8$classId) {
            case 21:
                if (((int[]) this.publicKey)[0] != 0) {
                    return false;
                }
                return true;
            default:
                if (((int[]) this.publicKey)[0] != 0) {
                    return false;
                }
                return true;
        }
    }

    public KeyPair multiply(KeyPair keyPair) {
        ModulusGF modulusGF = (ModulusGF) this.privateKey;
        if (modulusGF.equals((ModulusGF) keyPair.privateKey)) {
            if (!isZero() && !keyPair.isZero()) {
                int[] iArr = (int[]) this.publicKey;
                int length = iArr.length;
                int[] iArr2 = (int[]) keyPair.publicKey;
                int length2 = iArr2.length;
                int[] iArr3 = new int[(length + length2) - 1];
                for (int i = 0; i < length; i++) {
                    int i2 = iArr[i];
                    for (int i3 = 0; i3 < length2; i3++) {
                        int i4 = i + i3;
                        iArr3[i4] = modulusGF.add(iArr3[i4], modulusGF.multiply(i2, iArr2[i3]));
                    }
                }
                return new KeyPair(modulusGF, iArr3);
            }
            return modulusGF.zero;
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    public KeyPair multiply$1(int i) {
        int[] iArr = (int[]) this.publicKey;
        ModulusGF modulusGF = (ModulusGF) this.privateKey;
        if (i == 0) {
            return modulusGF.zero;
        }
        if (i == 1) {
            return this;
        }
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr2[i2] = modulusGF.multiply(iArr[i2], i);
        }
        return new KeyPair(modulusGF, iArr2);
    }

    public void offsetForAddition(int i, int i2) {
        int[] iArr = (int[]) this.privateKey;
        if (iArr != null && i < iArr.length) {
            int i3 = i + i2;
            ensureSize(i3);
            int[] iArr2 = (int[]) this.privateKey;
            System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
            Arrays.fill((int[]) this.privateKey, i, i3, -1);
            ArrayList arrayList = (ArrayList) this.publicKey;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) this.publicKey).get(size);
                    int i4 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.mPosition;
                    if (i4 >= i) {
                        staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.mPosition = i4 + i2;
                    }
                }
            }
        }
    }

    public void offsetForRemoval(int i, int i2) {
        int[] iArr = (int[]) this.privateKey;
        if (iArr != null && i < iArr.length) {
            int i3 = i + i2;
            ensureSize(i3);
            int[] iArr2 = (int[]) this.privateKey;
            System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
            int[] iArr3 = (int[]) this.privateKey;
            Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
            ArrayList arrayList = (ArrayList) this.publicKey;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) this.publicKey).get(size);
                    int i4 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.mPosition;
                    if (i4 >= i) {
                        if (i4 < i3) {
                            ((ArrayList) this.publicKey).remove(size);
                        } else {
                            staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.mPosition = i4 - i2;
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.appcompat.view.ActionMode.Callback
    public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        return ((ActionMode.Callback) this.privateKey).onActionItemClicked(actionMode, menuItem);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
    @Override // androidx.core.view.OnApplyWindowInsetsListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        boolean z;
        boolean z2;
        int i;
        BeepManager beepManager = (BeepManager) this.privateKey;
        ViewUtils.RelativePadding relativePadding = (ViewUtils.RelativePadding) this.publicKey;
        int i2 = relativePadding.start;
        int i3 = relativePadding.end;
        int i4 = relativePadding.bottom;
        WindowInsetsCompat.Impl impl = windowInsetsCompat.mImpl;
        Insets insets = impl.getInsets(7);
        Insets insets2 = impl.getInsets(32);
        BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) beepManager.context;
        int i5 = insets.top;
        int i6 = insets.right;
        int i7 = insets.left;
        bottomSheetBehavior.insetTop = i5;
        boolean isLayoutRtl = ViewUtils.isLayoutRtl(view);
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        boolean z3 = bottomSheetBehavior.paddingBottomSystemWindowInsets;
        if (z3) {
            int systemWindowInsetBottom = windowInsetsCompat.getSystemWindowInsetBottom();
            bottomSheetBehavior.insetBottom = systemWindowInsetBottom;
            paddingBottom = systemWindowInsetBottom + i4;
        }
        if (bottomSheetBehavior.paddingLeftSystemWindowInsets) {
            if (isLayoutRtl) {
                i = i3;
            } else {
                i = i2;
            }
            paddingLeft = i + i7;
        }
        if (bottomSheetBehavior.paddingRightSystemWindowInsets) {
            if (!isLayoutRtl) {
                i2 = i3;
            }
            paddingRight = i2 + i6;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        boolean z4 = true;
        if (bottomSheetBehavior.marginLeftSystemWindowInsets && marginLayoutParams.leftMargin != i7) {
            marginLayoutParams.leftMargin = i7;
            z = true;
        } else {
            z = false;
        }
        if (bottomSheetBehavior.marginRightSystemWindowInsets && marginLayoutParams.rightMargin != i6) {
            marginLayoutParams.rightMargin = i6;
            z = true;
        }
        if (bottomSheetBehavior.marginTopSystemWindowInsets) {
            int i8 = marginLayoutParams.topMargin;
            int i9 = insets.top;
            if (i8 != i9) {
                marginLayoutParams.topMargin = i9;
                if (z4) {
                    view.setLayoutParams(marginLayoutParams);
                }
                view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
                z2 = beepManager.beepEnabled;
                if (z2) {
                    bottomSheetBehavior.gestureInsetBottom = insets2.bottom;
                }
                if (z3 && !z2) {
                    return windowInsetsCompat;
                }
                bottomSheetBehavior.updatePeekHeight();
                return windowInsetsCompat;
            }
        }
        z4 = z;
        if (z4) {
        }
        view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
        z2 = beepManager.beepEnabled;
        if (z2) {
        }
        if (z3) {
        }
        bottomSheetBehavior.updatePeekHeight();
        return windowInsetsCompat;
    }

    @Override // androidx.appcompat.view.ActionMode.Callback
    public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        return ((ActionMode.Callback) this.privateKey).onCreateActionMode(actionMode, menu);
    }

    @Override // androidx.appcompat.view.ActionMode.Callback
    public void onDestroyActionMode(ActionMode actionMode) {
        ((ActionMode.Callback) this.privateKey).onDestroyActionMode(actionMode);
        AppCompatDelegateImpl appCompatDelegateImpl = (AppCompatDelegateImpl) this.publicKey;
        if (appCompatDelegateImpl.mActionModePopup != null) {
            appCompatDelegateImpl.mWindow.getDecorView().removeCallbacks(appCompatDelegateImpl.mShowActionModePopup);
        }
        if (appCompatDelegateImpl.mActionModeView != null) {
            ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = appCompatDelegateImpl.mFadeAnim;
            if (viewPropertyAnimatorCompat != null) {
                viewPropertyAnimatorCompat.cancel();
            }
            ViewPropertyAnimatorCompat animate = ViewCompat.animate(appCompatDelegateImpl.mActionModeView);
            animate.alpha(0.0f);
            appCompatDelegateImpl.mFadeAnim = animate;
            animate.setListener(new AppCompatDelegateImpl.AnonymousClass7(2, this));
        }
        appCompatDelegateImpl.mActionMode = null;
        ViewGroup viewGroup = appCompatDelegateImpl.mSubDecor;
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        ViewCompat.Api20Impl.requestApplyInsets(viewGroup);
        appCompatDelegateImpl.updateBackInvokedCallbackState();
    }

    @Override // androidx.preference.Preference.OnPreferenceClickListener
    public void onPreferenceClick(Preference preference) {
        ((PreferenceGroup) this.privateKey).mInitialExpandedChildrenCount = Integer.MAX_VALUE;
        PreferenceGroupAdapter preferenceGroupAdapter = (PreferenceGroupAdapter) this.publicKey;
        Handler handler = preferenceGroupAdapter.mHandler;
        LiveData$1 liveData$1 = preferenceGroupAdapter.mSyncRunnable;
        handler.removeCallbacks(liveData$1);
        handler.post(liveData$1);
    }

    @Override // androidx.appcompat.view.ActionMode.Callback
    public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        ViewGroup viewGroup = ((AppCompatDelegateImpl) this.publicKey).mSubDecor;
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        ViewCompat.Api20Impl.requestApplyInsets(viewGroup);
        return ((ActionMode.Callback) this.privateKey).onPrepareActionMode(actionMode, menu);
    }

    public void onTypefaceResult(FontRequestWorker.TypefaceResult typefaceResult) {
        Handler handler = (Handler) this.publicKey;
        Fragment.AnonymousClass7 anonymousClass7 = (Fragment.AnonymousClass7) this.privateKey;
        int i = typefaceResult.mResult;
        if (i == 0) {
            handler.post(new ActivityRecreator.AnonymousClass1(anonymousClass7, typefaceResult.mTypeface, 4, false));
        } else {
            handler.post(new CallbackWithHandler$2(i, 0, anonymousClass7));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x0205, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x007e. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:55:0x00c5. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0105 A[Catch: IOException -> 0x008d, XmlPullParserException -> 0x0090, TryCatch #2 {IOException -> 0x008d, XmlPullParserException -> 0x0090, blocks: (B:18:0x005e, B:27:0x0205, B:28:0x0070, B:29:0x007e, B:32:0x0083, B:40:0x0093, B:43:0x00ad, B:46:0x009c, B:50:0x00a5, B:53:0x00bb, B:56:0x00ca, B:58:0x00d2, B:61:0x00dc, B:65:0x0105, B:68:0x010c, B:69:0x0124, B:71:0x00e5, B:73:0x00ed, B:76:0x00fb, B:79:0x0125, B:81:0x012d, B:84:0x013b, B:87:0x0145, B:90:0x0150, B:91:0x0168, B:93:0x0169, B:96:0x0173, B:99:0x017e, B:100:0x0196, B:102:0x0197, B:104:0x019f, B:107:0x01a8, B:110:0x01b2, B:113:0x01bc, B:114:0x01d4, B:116:0x01d5, B:119:0x01df, B:122:0x01e9, B:123:0x0201, B:126:0x0202), top: B:17:0x005e }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void parseConstraintSet(Context context, XmlResourceParser xmlResourceParser) {
        int i;
        int eventType;
        ConstraintSet.Constraint constraint;
        ConstraintSet constraintSet = new ConstraintSet();
        int attributeCount = xmlResourceParser.getAttributeCount();
        for (int i2 = 0; i2 < attributeCount; i2++) {
            String attributeName = xmlResourceParser.getAttributeName(i2);
            String attributeValue = xmlResourceParser.getAttributeValue(i2);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                if (attributeValue.contains("/")) {
                    i = context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName());
                } else {
                    i = -1;
                }
                if (i == -1) {
                    if (attributeValue.length() > 1) {
                        i = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                try {
                    eventType = xmlResourceParser.getEventType();
                    constraint = null;
                } catch (IOException e) {
                    e.printStackTrace();
                } catch (XmlPullParserException e2) {
                    e2.printStackTrace();
                }
                while (eventType != 1) {
                    if (eventType != 0) {
                        if (eventType != 2) {
                            if (eventType == 3) {
                                String lowerCase = xmlResourceParser.getName().toLowerCase(Locale.ROOT);
                                switch (lowerCase.hashCode()) {
                                    case -2075718416:
                                        if (!lowerCase.equals("guideline")) {
                                            break;
                                        }
                                        constraintSet.mConstraints.put(Integer.valueOf(constraint.mViewId), constraint);
                                        constraint = null;
                                        break;
                                    case -190376483:
                                        if (lowerCase.equals("constraint")) {
                                            constraintSet.mConstraints.put(Integer.valueOf(constraint.mViewId), constraint);
                                            constraint = null;
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 426575017:
                                        if (lowerCase.equals("constraintoverride")) {
                                            constraintSet.mConstraints.put(Integer.valueOf(constraint.mViewId), constraint);
                                            constraint = null;
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 2146106725:
                                        if (lowerCase.equals("constraintset")) {
                                            ((SparseArray) this.publicKey).put(i, constraintSet);
                                            return;
                                        }
                                        break;
                                }
                            }
                        } else {
                            String name = xmlResourceParser.getName();
                            switch (name.hashCode()) {
                                case -2025855158:
                                    if (!name.equals("Layout")) {
                                        continue;
                                    } else if (constraint != null) {
                                        constraint.layout.fillFromAttributeList(context, Xml.asAttributeSet(xmlResourceParser));
                                        break;
                                    } else {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                    }
                                case -1984451626:
                                    if (!name.equals("Motion")) {
                                        continue;
                                    } else if (constraint != null) {
                                        constraint.motion.fillFromAttributeList(context, Xml.asAttributeSet(xmlResourceParser));
                                        break;
                                    } else {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                    }
                                case -1962203927:
                                    if (name.equals("ConstraintOverride")) {
                                        constraint = ConstraintSet.fillFromAttributeList(context, Xml.asAttributeSet(xmlResourceParser), true);
                                        break;
                                    } else {
                                        break;
                                    }
                                case -1269513683:
                                    if (!name.equals("PropertySet")) {
                                        continue;
                                    } else if (constraint != null) {
                                        constraint.propertySet.fillFromAttributeList(context, Xml.asAttributeSet(xmlResourceParser));
                                        break;
                                    } else {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                    }
                                case -1238332596:
                                    if (!name.equals("Transform")) {
                                        continue;
                                    } else if (constraint != null) {
                                        constraint.transform.fillFromAttributeList(context, Xml.asAttributeSet(xmlResourceParser));
                                        break;
                                    } else {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                    }
                                case -71750448:
                                    if (name.equals("Guideline")) {
                                        constraint = ConstraintSet.fillFromAttributeList(context, Xml.asAttributeSet(xmlResourceParser), false);
                                        constraint.layout.mIsGuideline = true;
                                        break;
                                    } else {
                                        break;
                                    }
                                case 366511058:
                                    if (!name.equals("CustomMethod")) {
                                        continue;
                                    }
                                    if (constraint == null) {
                                        ConstraintAttribute.parse(context, xmlResourceParser, constraint.mCustomConstraints);
                                        break;
                                    } else {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                    }
                                case 1331510167:
                                    if (name.equals("Barrier")) {
                                        constraint = ConstraintSet.fillFromAttributeList(context, Xml.asAttributeSet(xmlResourceParser), false);
                                        constraint.layout.mHelperType = 1;
                                        break;
                                    } else {
                                        break;
                                    }
                                case 1791837707:
                                    if (!name.equals("CustomAttribute")) {
                                        continue;
                                    } else if (constraint == null) {
                                    }
                                    break;
                                case 1803088381:
                                    if (name.equals("Constraint")) {
                                        constraint = ConstraintSet.fillFromAttributeList(context, Xml.asAttributeSet(xmlResourceParser), false);
                                        break;
                                    } else {
                                        break;
                                    }
                            }
                        }
                    } else {
                        xmlResourceParser.getName();
                    }
                    eventType = xmlResourceParser.next();
                }
                ((SparseArray) this.publicKey).put(i, constraintSet);
                return;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x006f, code lost:
    
        if (r2.equals("presharedkey") == false) goto L7;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0038. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void parsePeer(ArrayList arrayList) {
        FontRequest fontRequest = new FontRequest();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            CharSequence charSequence = (CharSequence) it.next();
            char c = 0;
            Attribute attribute = (Attribute) Attribute.parse(charSequence).orElseThrow(new Peer$$ExternalSyntheticLambda0(0, charSequence));
            String str = attribute.key;
            String str2 = attribute.value;
            String lowerCase = str.toLowerCase(Locale.ENGLISH);
            lowerCase.getClass();
            switch (lowerCase.hashCode()) {
                case -1371213673:
                    break;
                case -1336650364:
                    if (lowerCase.equals("allowedips")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 1446930262:
                    if (lowerCase.equals("publickey")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 1741102485:
                    if (lowerCase.equals("endpoint")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 2043986865:
                    if (lowerCase.equals("persistentkeepalive")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    try {
                        fontRequest.mIdentifier = Optional.of(Key.fromBase64(str2));
                        break;
                    } catch (KeyFormatException e) {
                        throw new BadConfigException(3, 11, e);
                    }
                case 1:
                    fontRequest.parseAllowedIPs(str2);
                    break;
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    try {
                        fontRequest.mCertificates = Key.fromBase64(str2);
                        break;
                    } catch (KeyFormatException e2) {
                        throw new BadConfigException(3, 13, e2);
                    }
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    fontRequest.parseEndpoint(str2);
                    break;
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    fontRequest.parsePersistentKeepalive(str2);
                    break;
                default:
                    throw new BadConfigException(3, 1, BadConfigException.Reason.UNKNOWN_ATTRIBUTE, attribute.key, null);
            }
        }
        if (((Key) fontRequest.mCertificates) != null) {
            ((ArrayList) this.privateKey).add(new Peer(fontRequest));
            return;
        }
        throw new BadConfigException(3, 13, BadConfigException.Reason.MISSING_ATTRIBUTE, null, null);
    }

    public Version.ECB popFromLayoutStep(RecyclerView.ViewHolder viewHolder, int i) {
        ViewInfoStore$InfoRecord viewInfoStore$InfoRecord;
        Version.ECB ecb;
        SimpleArrayMap simpleArrayMap = (SimpleArrayMap) this.privateKey;
        int indexOfKey = simpleArrayMap.indexOfKey(viewHolder);
        if (indexOfKey >= 0 && (viewInfoStore$InfoRecord = (ViewInfoStore$InfoRecord) simpleArrayMap.valueAt(indexOfKey)) != null) {
            int i2 = viewInfoStore$InfoRecord.flags;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                viewInfoStore$InfoRecord.flags = i3;
                if (i == 4) {
                    ecb = viewInfoStore$InfoRecord.preInfo;
                } else if (i == 8) {
                    ecb = viewInfoStore$InfoRecord.postInfo;
                } else {
                    throw new IllegalArgumentException("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    simpleArrayMap.removeAt(indexOfKey);
                    viewInfoStore$InfoRecord.flags = 0;
                    viewInfoStore$InfoRecord.preInfo = null;
                    viewInfoStore$InfoRecord.postInfo = null;
                    ViewInfoStore$InfoRecord.sPool.release(viewInfoStore$InfoRecord);
                }
                return ecb;
            }
        }
        return null;
    }

    public void removeFromDisappearedInLayout(RecyclerView.ViewHolder viewHolder) {
        ViewInfoStore$InfoRecord viewInfoStore$InfoRecord = (ViewInfoStore$InfoRecord) ((SimpleArrayMap) this.privateKey).get(viewHolder);
        if (viewInfoStore$InfoRecord == null) {
            return;
        }
        viewInfoStore$InfoRecord.flags &= -2;
    }

    public void removeViewHolder(RecyclerView.ViewHolder viewHolder) {
        LongSparseArray longSparseArray = (LongSparseArray) this.publicKey;
        int size = longSparseArray.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            if (viewHolder == longSparseArray.valueAt(size)) {
                Object[] objArr = longSparseArray.values;
                Object obj = objArr[size];
                Object obj2 = ArraySetKt.DELETED;
                if (obj != obj2) {
                    objArr[size] = obj2;
                    longSparseArray.garbage = true;
                }
            } else {
                size--;
            }
        }
        ViewInfoStore$InfoRecord viewInfoStore$InfoRecord = (ViewInfoStore$InfoRecord) ((SimpleArrayMap) this.privateKey).remove(viewHolder);
        if (viewInfoStore$InfoRecord != null) {
            viewInfoStore$InfoRecord.flags = 0;
            viewInfoStore$InfoRecord.preInfo = null;
            viewInfoStore$InfoRecord.postInfo = null;
            ViewInfoStore$InfoRecord.sPool.release(viewInfoStore$InfoRecord);
        }
    }

    public void setShadowPadding(int i, int i2, int i3, int i4) {
        CardView cardView = (CardView) this.publicKey;
        cardView.mShadowBounds.set(i, i2, i3, i4);
        Rect rect = cardView.mContentPadding;
        super/*android.view.View*/.setPadding(i + rect.left, i2 + rect.top, i3 + rect.right, i4 + rect.bottom);
    }

    public float sizeOfBlackWhiteBlackRun(int i, int i2, int i3, int i4) {
        boolean z;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        KeyPair keyPair;
        int i14;
        int i15 = 1;
        if (Math.abs(i4 - i2) > Math.abs(i3 - i)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i6 = i;
            i5 = i2;
            i8 = i3;
            i7 = i4;
        } else {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        int abs = Math.abs(i7 - i5);
        int abs2 = Math.abs(i8 - i6);
        int i16 = 2;
        int i17 = (-abs) / 2;
        int i18 = -1;
        if (i5 < i7) {
            i9 = 1;
        } else {
            i9 = -1;
        }
        if (i6 < i8) {
            i18 = 1;
        }
        int i19 = i7 + i9;
        int i20 = i5;
        int i21 = i6;
        int i22 = 0;
        while (true) {
            if (i20 != i19) {
                if (z) {
                    i11 = i21;
                } else {
                    i11 = i20;
                }
                if (z) {
                    i12 = i20;
                } else {
                    i12 = i21;
                }
                boolean z2 = z;
                if (i22 == i15) {
                    i13 = i15;
                    i14 = abs;
                    keyPair = this;
                } else {
                    i13 = 0;
                    keyPair = this;
                    i14 = abs;
                }
                if (i13 == ((BitMatrix) keyPair.privateKey).get(i11, i12)) {
                    if (i22 == 2) {
                        return FragmentKt.distance(i20, i21, i5, i6);
                    }
                    i22++;
                }
                i17 += abs2;
                if (i17 > 0) {
                    if (i21 != i8) {
                        i21 += i18;
                        i17 -= i14;
                    } else {
                        i10 = 2;
                        break;
                    }
                }
                i20 += i9;
                abs = i14;
                z = z2;
                i15 = 1;
                i16 = 2;
            } else {
                i10 = i16;
                break;
            }
        }
        if (i22 == i10) {
            return FragmentKt.distance(i19, i8, i5, i6);
        }
        return Float.NaN;
    }

    public float sizeOfBlackWhiteBlackRunBothWays(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        BitMatrix bitMatrix = (BitMatrix) this.privateKey;
        float sizeOfBlackWhiteBlackRun = sizeOfBlackWhiteBlackRun(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = bitMatrix.width;
            if (i5 >= i7) {
                float f3 = ((i7 - 1) - i) / (i5 - i);
                int i8 = i7 - 1;
                f = f3;
                i5 = i8;
            } else {
                f = 1.0f;
            }
        }
        float f4 = i2;
        int i9 = (int) (f4 - ((i4 - i2) * f));
        if (i9 < 0) {
            f2 = f4 / (i2 - i9);
        } else {
            int i10 = bitMatrix.height;
            if (i9 >= i10) {
                f2 = ((i10 - 1) - i2) / (i9 - i2);
                i6 = i10 - 1;
            } else {
                i6 = i9;
                f2 = 1.0f;
            }
        }
        return (sizeOfBlackWhiteBlackRun(i, i2, (int) (((i5 - i) * f2) + i), i6) + sizeOfBlackWhiteBlackRun) - 1.0f;
    }

    public KeyPair subtract(KeyPair keyPair) {
        if (((ModulusGF) this.privateKey).equals((ModulusGF) keyPair.privateKey)) {
            if (keyPair.isZero()) {
                return this;
            }
            ModulusGF modulusGF = (ModulusGF) keyPair.privateKey;
            int[] iArr = (int[]) keyPair.publicKey;
            int length = iArr.length;
            int[] iArr2 = new int[length];
            for (int i = 0; i < length; i++) {
                int i2 = iArr[i];
                modulusGF.getClass();
                iArr2[i] = (929 - i2) % 929;
            }
            return add(new KeyPair(modulusGF, iArr2));
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    public String toString() {
        switch (this.$r8$classId) {
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                String str = "[ ";
                if (((SolverVariable) this.privateKey) != null) {
                    for (int i = 0; i < 9; i++) {
                        str = str + ((SolverVariable) this.privateKey).goalStrengthVector[i] + " ";
                    }
                }
                return str + "] " + ((SolverVariable) this.privateKey);
            case 8:
                return "Bounds{lower=" + ((Insets) this.privateKey) + " upper=" + ((Insets) this.publicKey) + "}";
            case 21:
                if (isZero()) {
                    return "0";
                }
                StringBuilder sb = new StringBuilder(getDegree() * 8);
                for (int degree = getDegree(); degree >= 0; degree--) {
                    int coefficient = getCoefficient(degree);
                    if (coefficient != 0) {
                        if (coefficient < 0) {
                            if (degree == getDegree()) {
                                sb.append("-");
                            } else {
                                sb.append(" - ");
                            }
                            coefficient = -coefficient;
                        } else if (sb.length() > 0) {
                            sb.append(" + ");
                        }
                        if (degree == 0 || coefficient != 1) {
                            GenericGF genericGF = (GenericGF) this.privateKey;
                            if (coefficient != 0) {
                                int i2 = genericGF.logTable[coefficient];
                                if (i2 == 0) {
                                    sb.append('1');
                                } else if (i2 == 1) {
                                    sb.append('a');
                                } else {
                                    sb.append("a^");
                                    sb.append(i2);
                                }
                            } else {
                                genericGF.getClass();
                                throw new IllegalArgumentException();
                            }
                        }
                        if (degree != 0) {
                            if (degree == 1) {
                                sb.append('x');
                            } else {
                                sb.append("x^");
                                sb.append(degree);
                            }
                        }
                    }
                }
                return sb.toString();
            case 23:
                Formatter formatter = new Formatter();
                try {
                    int i3 = 0;
                    for (Codeword codeword : (Codeword[]) this.publicKey) {
                        if (codeword == null) {
                            formatter.format("%3d:    |   %n", Integer.valueOf(i3));
                            i3++;
                        } else {
                            formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i3), Integer.valueOf(codeword.rowNumber), Integer.valueOf(codeword.value));
                            i3++;
                        }
                    }
                    String formatter2 = formatter.toString();
                    formatter.close();
                    return formatter2;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            formatter.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
            case 24:
                StringBuilder sb2 = new StringBuilder(getDegree() * 8);
                for (int degree2 = getDegree(); degree2 >= 0; degree2--) {
                    int coefficient2 = getCoefficient(degree2);
                    if (coefficient2 != 0) {
                        if (coefficient2 < 0) {
                            sb2.append(" - ");
                            coefficient2 = -coefficient2;
                        } else if (sb2.length() > 0) {
                            sb2.append(" + ");
                        }
                        if (degree2 == 0 || coefficient2 != 1) {
                            sb2.append(coefficient2);
                        }
                        if (degree2 != 0) {
                            if (degree2 == 1) {
                                sb2.append('x');
                            } else {
                                sb2.append("x^");
                                sb2.append(degree2);
                            }
                        }
                    }
                }
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public int transitionsBetween(ResultPoint resultPoint, ResultPoint resultPoint2) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        BitMatrix bitMatrix = (BitMatrix) this.privateKey;
        int i6 = (int) resultPoint.x;
        int i7 = (int) resultPoint.y;
        int i8 = (int) resultPoint2.x;
        int i9 = (int) resultPoint2.y;
        int i10 = 0;
        int i11 = 1;
        if (Math.abs(i9 - i7) > Math.abs(i8 - i6)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i6 = i7;
            i7 = i6;
            i8 = i9;
            i9 = i8;
        }
        int abs = Math.abs(i8 - i6);
        int abs2 = Math.abs(i9 - i7);
        int i12 = (-abs) / 2;
        if (i7 < i9) {
            i = 1;
        } else {
            i = -1;
        }
        if (i6 >= i8) {
            i11 = -1;
        }
        if (z) {
            i2 = i7;
        } else {
            i2 = i6;
        }
        if (z) {
            i3 = i6;
        } else {
            i3 = i7;
        }
        boolean z2 = bitMatrix.get(i2, i3);
        while (i6 != i8) {
            if (z) {
                i4 = i7;
            } else {
                i4 = i6;
            }
            if (z) {
                i5 = i6;
            } else {
                i5 = i7;
            }
            boolean z3 = bitMatrix.get(i4, i5);
            if (z3 != z2) {
                i10++;
                z2 = z3;
            }
            i12 += abs2;
            if (i12 > 0) {
                if (i7 != i9) {
                    i7 += i;
                    i12 -= abs;
                } else {
                    return i10;
                }
            }
            i6 += i11;
        }
        return i10;
    }

    public /* synthetic */ KeyPair(int i, boolean z) {
        this.$r8$classId = i;
    }

    public /* synthetic */ KeyPair(Object obj, int i, Object obj2) {
        this.$r8$classId = i;
        this.publicKey = obj;
        this.privateKey = obj2;
    }

    public /* synthetic */ KeyPair(Object obj, Object obj2, int i, boolean z) {
        this.$r8$classId = i;
        this.privateKey = obj;
        this.publicKey = obj2;
    }

    public KeyPair(ModulusGF modulusGF, int[] iArr) {
        this.$r8$classId = 24;
        if (iArr.length != 0) {
            this.privateKey = modulusGF;
            int length = iArr.length;
            int i = 1;
            if (length > 1 && iArr[0] == 0) {
                while (i < length && iArr[i] == 0) {
                    i++;
                }
                if (i == length) {
                    this.publicKey = new int[]{0};
                    return;
                }
                int i2 = length - i;
                int[] iArr2 = new int[i2];
                this.publicKey = iArr2;
                System.arraycopy(iArr, i, iArr2, 0, i2);
                return;
            }
            this.publicKey = iArr;
            return;
        }
        throw new IllegalArgumentException();
    }

    public KeyPair multiply(int i) {
        int[] iArr = (int[]) this.publicKey;
        GenericGF genericGF = (GenericGF) this.privateKey;
        if (i == 0) {
            return genericGF.zero;
        }
        if (i == 1) {
            return this;
        }
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr2[i2] = genericGF.multiply(iArr[i2], i);
        }
        return new KeyPair(genericGF, iArr2);
    }

    public KeyPair(BoundingBox boundingBox) {
        this.$r8$classId = 23;
        this.privateKey = new BoundingBox(boundingBox);
        this.publicKey = new Codeword[(boundingBox.maxY - boundingBox.minY) + 1];
    }

    public KeyPair(Key key) {
        this.$r8$classId = 0;
        this.privateKey = key;
        byte[] bArr = new byte[32];
        byte[] bArr2 = key.key;
        byte[] copyOf = Arrays.copyOf(bArr2, bArr2.length);
        Curve25519 curve25519 = new Curve25519();
        int[] iArr = curve25519.z_2;
        int[] iArr2 = curve25519.z_3;
        int[] iArr3 = curve25519.x_2;
        int[] iArr4 = curve25519.x_1;
        try {
            Arrays.fill(iArr4, 0);
            iArr4[0] = 9;
            Arrays.fill(iArr3, 0);
            iArr3[0] = 1;
            Arrays.fill(iArr, 0);
            System.arraycopy(iArr4, 0, curve25519.x_3, 0, iArr4.length);
            Arrays.fill(iArr2, 0);
            iArr2[0] = 1;
            curve25519.evalCurve(copyOf);
            curve25519.recip(iArr2, iArr);
            curve25519.mul(iArr3, iArr3, iArr2);
            for (int i = 0; i < 32; i++) {
                int i2 = i * 8;
                int i3 = i2 % 26;
                int i4 = i2 / 26;
                if (i3 <= 18) {
                    bArr[i] = (byte) (iArr3[i4] >> i3);
                } else {
                    bArr[i] = (byte) ((iArr3[i4 + 1] << (26 - i3)) | (iArr3[i4] >> i3));
                }
            }
            curve25519.destroy();
            this.publicKey = new Key(bArr);
        } catch (Throwable th) {
            curve25519.destroy();
            throw th;
        }
    }

    public KeyPair(BitMatrix bitMatrix, int i) {
        this.$r8$classId = i;
        switch (i) {
            case 25:
                this.privateKey = bitMatrix;
                return;
            default:
                this.privateKey = bitMatrix;
                this.publicKey = new WhiteRectangleDetector(bitMatrix);
                return;
        }
    }

    public KeyPair(GenericGF genericGF, int[] iArr) {
        this.$r8$classId = 21;
        if (iArr.length != 0) {
            this.privateKey = genericGF;
            int length = iArr.length;
            int i = 1;
            if (length > 1 && iArr[0] == 0) {
                while (i < length && iArr[i] == 0) {
                    i++;
                }
                if (i == length) {
                    this.publicKey = new int[]{0};
                    return;
                }
                int i2 = length - i;
                int[] iArr2 = new int[i2];
                this.publicKey = iArr2;
                System.arraycopy(iArr, i, iArr2, 0, i2);
                return;
            }
            this.publicKey = iArr;
            return;
        }
        throw new IllegalArgumentException();
    }

    public KeyPair(FragmentManagerImpl fragmentManagerImpl) {
        this.$r8$classId = 12;
        this.privateKey = new CopyOnWriteArrayList();
        this.publicKey = fragmentManagerImpl;
    }

    public KeyPair(MetadataRepo metadataRepo, Lock lock, DefaultGlyphChecker defaultGlyphChecker) {
        this.$r8$classId = 9;
        this.privateKey = metadataRepo;
        this.publicKey = defaultGlyphChecker;
    }

    public KeyPair(RecyclerView.LayoutManager.AnonymousClass1 anonymousClass1) {
        this.$r8$classId = 16;
        this.privateKey = anonymousClass1;
        Codeword codeword = new Codeword();
        codeword.startX = 0;
        this.publicKey = codeword;
    }

    public KeyPair(Animation animation) {
        this.$r8$classId = 11;
        this.privateKey = animation;
        this.publicKey = null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public KeyPair(int i) {
        this(new Key(r0));
        this.$r8$classId = i;
        switch (i) {
            case 14:
                this.privateKey = new SparseIntArray();
                this.publicKey = new SparseIntArray();
                return;
            case 17:
                this.privateKey = new SimpleArrayMap(0);
                this.publicKey = new LongSparseArray();
                return;
            case 28:
                final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(1);
                this.privateKey = linkedBlockingQueue;
                this.publicKey = new FutureTask(new Callable() { // from class: com.portal.wg.lite.backend.GoBackend$GhettoCompletableFuture$$ExternalSyntheticLambda0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return linkedBlockingQueue.peek();
                    }
                });
                return;
            case 29:
                this.privateKey = new ArrayList();
                return;
            default:
                byte[] bArr = new byte[32];
                new SecureRandom().nextBytes(bArr);
                bArr[0] = (byte) (bArr[0] & 248);
                byte b = (byte) (bArr[31] & Byte.MAX_VALUE);
                bArr[31] = b;
                bArr[31] = (byte) (b | 64);
                return;
        }
    }

    public KeyPair(Animator animator) {
        this.$r8$classId = 11;
        this.privateKey = null;
        this.publicKey = animator;
    }

    public KeyPair(ArrayList arrayList, ArrayList arrayList2) {
        this.$r8$classId = 6;
        int size = arrayList.size();
        this.privateKey = new int[size];
        this.publicKey = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.privateKey)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.publicKey)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public KeyPair(int i, int i2) {
        this.$r8$classId = 6;
        this.privateKey = new int[]{i, i2};
        this.publicKey = new float[]{0.0f, 1.0f};
    }

    public KeyPair(int i, int i2, int i3) {
        this.$r8$classId = 6;
        this.privateKey = new int[]{i, i2, i3};
        this.publicKey = new float[]{0.0f, 0.5f, 1.0f};
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [android.text.Editable$Factory, androidx.emoji2.viewsintegration.EmojiEditableFactory] */
    public KeyPair(EditText editText) {
        this.$r8$classId = 10;
        this.privateKey = editText;
        EmojiTextWatcher emojiTextWatcher = new EmojiTextWatcher(editText);
        this.publicKey = emojiTextWatcher;
        editText.addTextChangedListener(emojiTextWatcher);
        if (EmojiEditableFactory.sInstance == null) {
            synchronized (EmojiEditableFactory.INSTANCE_LOCK) {
                try {
                    if (EmojiEditableFactory.sInstance == null) {
                        ?? factory = new Editable.Factory();
                        try {
                            EmojiEditableFactory.sWatcherClass = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, EmojiEditableFactory.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        EmojiEditableFactory.sInstance = factory;
                    }
                } finally {
                }
            }
        }
        editText.setEditableFactory(EmojiEditableFactory.sInstance);
    }
}
