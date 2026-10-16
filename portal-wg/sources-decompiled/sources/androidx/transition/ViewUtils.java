package androidx.transition;

import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.view.ViewCompat;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.transition.ChangeBounds;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class ViewUtils {
    public static final ViewUtilsApi23 IMPL;
    public static final AnonymousClass1 TRANSITION_ALPHA;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: androidx.transition.ViewUtils$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 extends Property {
        public final /* synthetic */ int $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(int i, Class cls, String str) {
            super(cls, str);
            this.$r8$classId = i;
        }

        @Override // android.util.Property
        public final Object get(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    return Float.valueOf(ViewUtils.IMPL.getTransitionAlpha((View) obj));
                case 1:
                    return Float.valueOf(((SwitchCompat) obj).mThumbPosition);
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    return null;
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    return null;
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    return null;
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    return null;
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    return null;
                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                    WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                    return ViewCompat.Api18Impl.getClipBounds((View) obj);
                case 8:
                    return Float.valueOf(((View) obj).getLayoutParams().width);
                case 9:
                    return Float.valueOf(((View) obj).getLayoutParams().height);
                case 10:
                    WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
                    return Float.valueOf(ViewCompat.Api17Impl.getPaddingStart((View) obj));
                default:
                    WeakHashMap weakHashMap3 = ViewCompat.sViewPropertyAnimatorMap;
                    return Float.valueOf(ViewCompat.Api17Impl.getPaddingEnd((View) obj));
            }
        }

        @Override // android.util.Property
        public final void set(Object obj, Object obj2) {
            switch (this.$r8$classId) {
                case 0:
                    float floatValue = ((Float) obj2).floatValue();
                    ViewUtils.IMPL.setTransitionAlpha((View) obj, floatValue);
                    return;
                case 1:
                    SwitchCompat switchCompat = (SwitchCompat) obj;
                    switchCompat.mThumbPosition = ((Float) obj2).floatValue();
                    switchCompat.invalidate();
                    return;
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    ChangeBounds.ViewBounds viewBounds = (ChangeBounds.ViewBounds) obj;
                    PointF pointF = (PointF) obj2;
                    viewBounds.getClass();
                    viewBounds.mLeft = Math.round(pointF.x);
                    int round = Math.round(pointF.y);
                    viewBounds.mTop = round;
                    int i = viewBounds.mTopLeftCalls + 1;
                    viewBounds.mTopLeftCalls = i;
                    if (i == viewBounds.mBottomRightCalls) {
                        ViewUtils.setLeftTopRightBottom(viewBounds.mView, viewBounds.mLeft, round, viewBounds.mRight, viewBounds.mBottom);
                        viewBounds.mTopLeftCalls = 0;
                        viewBounds.mBottomRightCalls = 0;
                        return;
                    }
                    return;
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    ChangeBounds.ViewBounds viewBounds2 = (ChangeBounds.ViewBounds) obj;
                    PointF pointF2 = (PointF) obj2;
                    viewBounds2.getClass();
                    viewBounds2.mRight = Math.round(pointF2.x);
                    int round2 = Math.round(pointF2.y);
                    viewBounds2.mBottom = round2;
                    int i2 = viewBounds2.mBottomRightCalls + 1;
                    viewBounds2.mBottomRightCalls = i2;
                    if (viewBounds2.mTopLeftCalls == i2) {
                        ViewUtils.setLeftTopRightBottom(viewBounds2.mView, viewBounds2.mLeft, viewBounds2.mTop, viewBounds2.mRight, round2);
                        viewBounds2.mTopLeftCalls = 0;
                        viewBounds2.mBottomRightCalls = 0;
                        return;
                    }
                    return;
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    View view = (View) obj;
                    PointF pointF3 = (PointF) obj2;
                    ViewUtils.setLeftTopRightBottom(view, view.getLeft(), view.getTop(), Math.round(pointF3.x), Math.round(pointF3.y));
                    return;
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    View view2 = (View) obj;
                    PointF pointF4 = (PointF) obj2;
                    ViewUtils.setLeftTopRightBottom(view2, Math.round(pointF4.x), Math.round(pointF4.y), view2.getRight(), view2.getBottom());
                    return;
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    View view3 = (View) obj;
                    PointF pointF5 = (PointF) obj2;
                    int round3 = Math.round(pointF5.x);
                    int round4 = Math.round(pointF5.y);
                    ViewUtils.setLeftTopRightBottom(view3, round3, round4, view3.getWidth() + round3, view3.getHeight() + round4);
                    return;
                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                    WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                    ViewCompat.Api18Impl.setClipBounds((View) obj, (Rect) obj2);
                    return;
                case 8:
                    View view4 = (View) obj;
                    view4.getLayoutParams().width = ((Float) obj2).intValue();
                    view4.requestLayout();
                    return;
                case 9:
                    View view5 = (View) obj;
                    view5.getLayoutParams().height = ((Float) obj2).intValue();
                    view5.requestLayout();
                    return;
                case 10:
                    View view6 = (View) obj;
                    int intValue = ((Float) obj2).intValue();
                    int paddingTop = view6.getPaddingTop();
                    WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
                    ViewCompat.Api17Impl.setPaddingRelative(view6, intValue, paddingTop, ViewCompat.Api17Impl.getPaddingEnd(view6), view6.getPaddingBottom());
                    return;
                default:
                    View view7 = (View) obj;
                    WeakHashMap weakHashMap3 = ViewCompat.sViewPropertyAnimatorMap;
                    ViewCompat.Api17Impl.setPaddingRelative(view7, ViewCompat.Api17Impl.getPaddingStart(view7), view7.getPaddingTop(), ((Float) obj2).intValue(), view7.getPaddingBottom());
                    return;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, androidx.transition.ViewUtilsApi23] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, androidx.transition.ViewUtilsApi23] */
    static {
        if (Build.VERSION.SDK_INT >= 29) {
            IMPL = new Object();
        } else {
            IMPL = new Object();
        }
        TRANSITION_ALPHA = new AnonymousClass1(0, Float.class, "translationAlpha");
        new AnonymousClass1(7, Rect.class, "clipBounds");
    }

    public static void setLeftTopRightBottom(View view, int i, int i2, int i3, int i4) {
        IMPL.setLeftTopRightBottom(view, i, i2, i3, i4);
    }
}
