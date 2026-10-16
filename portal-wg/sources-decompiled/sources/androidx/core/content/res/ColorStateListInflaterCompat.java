package androidx.core.content.res;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.core.R$styleable;
import androidx.core.os.BundleKt;
import com.portal.wg.lite.R;
import java.lang.reflect.Array;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class ColorStateListInflaterCompat {
    public static final ThreadLocal sTempTypedValue = new ThreadLocal();

    public static ColorStateList createFromXml(Resources resources, XmlResourceParser xmlResourceParser, Resources.Theme theme) {
        int next;
        AttributeSet asAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return createFromXmlInner(resources, xmlResourceParser, asAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0136  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.content.res.Resources] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v23, types: [java.lang.Object[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v5, types: [android.content.res.TypedArray] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ColorStateList createFromXmlInner(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth;
        int color;
        float f;
        float f2;
        int attributeCount;
        int i;
        char c;
        int[] iArr;
        int i2;
        int intFromLStar;
        float f3;
        int i3;
        float cbrt;
        int i4;
        TypedValue typedValue;
        ?? r0 = resources;
        AttributeSet attributeSet2 = attributeSet;
        Resources.Theme theme2 = theme;
        String name = xmlPullParser.getName();
        if (name.equals("selector")) {
            boolean z = 1;
            int depth2 = xmlPullParser.getDepth() + 1;
            int[][] iArr2 = new int[20];
            int[] iArr3 = new int[20];
            int i5 = 0;
            int i6 = 0;
            while (true) {
                int next = xmlPullParser.next();
                if (next == z || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                    break;
                }
                if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                    int[] iArr4 = R$styleable.ColorStateListItem;
                    ?? obtainAttributes = theme2 == null ? r0.obtainAttributes(attributeSet2, iArr4) : theme2.obtainStyledAttributes(attributeSet2, iArr4, i5, i5);
                    int resourceId = obtainAttributes.getResourceId(i5, -1);
                    if (resourceId != -1) {
                        ThreadLocal threadLocal = sTempTypedValue;
                        TypedValue typedValue2 = (TypedValue) threadLocal.get();
                        if (typedValue2 == null) {
                            typedValue = new TypedValue();
                            threadLocal.set(typedValue);
                        } else {
                            typedValue = typedValue2;
                        }
                        r0.getValue(resourceId, typedValue, z);
                        int i7 = typedValue.type;
                        if (i7 < 28 || i7 > 31) {
                            try {
                                color = createFromXml(r0, r0.getXml(resourceId), theme2).getDefaultColor();
                            } catch (Exception unused) {
                                color = obtainAttributes.getColor(i5, -65281);
                            }
                            if (!obtainAttributes.hasValue(z)) {
                                f = obtainAttributes.getFloat(z, 1.0f);
                            } else {
                                f = obtainAttributes.hasValue(3) ? obtainAttributes.getFloat(3, 1.0f) : 1.0f;
                            }
                            char c2 = z;
                            if (Build.VERSION.SDK_INT < 31 && obtainAttributes.hasValue(2)) {
                                f2 = obtainAttributes.getFloat(2, -1.0f);
                            } else {
                                f2 = obtainAttributes.getFloat(4, -1.0f);
                            }
                            obtainAttributes.recycle();
                            attributeCount = attributeSet2.getAttributeCount();
                            int[] iArr5 = new int[attributeCount];
                            i = i5;
                            int i8 = i;
                            while (i < attributeCount) {
                                int attributeNameResource = attributeSet2.getAttributeNameResource(i);
                                if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != R.attr.alpha && attributeNameResource != R.attr.lStar) {
                                    int i9 = i8 + 1;
                                    if (!attributeSet2.getAttributeBooleanValue(i, false)) {
                                        attributeNameResource = -attributeNameResource;
                                    }
                                    iArr5[i8] = attributeNameResource;
                                    i8 = i9;
                                }
                                i++;
                            }
                            int[] trimStateSet = StateSet.trimStateSet(iArr5, i8);
                            float f4 = 100.0f;
                            c = (f2 >= 0.0f || f2 > 100.0f) ? (char) 0 : c2;
                            if (f == 1.0f || c != 0) {
                                int clamp = BundleKt.clamp((int) ((Color.alpha(color) * f) + 0.5f), 0, 255);
                                if (c == 0) {
                                    CamColor fromColor = CamColor.fromColor(color);
                                    float f5 = fromColor.mHue;
                                    float f6 = fromColor.mChroma;
                                    ViewingConditions viewingConditions = ViewingConditions.DEFAULT;
                                    if (f6 >= 1.0d && Math.round(f2) > 0.0d && Math.round(f2) < 100.0d) {
                                        float min = f5 < 0.0f ? 0.0f : Math.min(360.0f, f5);
                                        float f7 = 0.0f;
                                        float f8 = f6;
                                        char c3 = c2;
                                        CamColor camColor = null;
                                        while (true) {
                                            if (Math.abs(f7 - f6) >= 0.4f) {
                                                float f9 = 1000.0f;
                                                float f10 = f4;
                                                float f11 = 0.0f;
                                                float f12 = 1000.0f;
                                                CamColor camColor2 = null;
                                                while (true) {
                                                    if (Math.abs(f11 - f10) <= 0.01f) {
                                                        iArr = trimStateSet;
                                                        i2 = depth2;
                                                        f3 = f4;
                                                        break;
                                                    }
                                                    f3 = f4;
                                                    float f13 = ((f10 - f11) / 2.0f) + f11;
                                                    iArr = trimStateSet;
                                                    int viewed = CamColor.fromJch(f13, f8, min).viewed(ViewingConditions.DEFAULT);
                                                    float linearized = CamUtils.linearized(Color.red(viewed));
                                                    float linearized2 = CamUtils.linearized(Color.green(viewed));
                                                    float linearized3 = CamUtils.linearized(Color.blue(viewed));
                                                    float[] fArr = CamUtils.SRGB_TO_XYZ[c2];
                                                    float f14 = ((linearized3 * fArr[2]) + ((linearized2 * fArr[c2]) + (linearized * fArr[0]))) / f3;
                                                    if (f14 <= 0.008856452f) {
                                                        cbrt = f14 * 903.2963f;
                                                        i3 = viewed;
                                                    } else {
                                                        i3 = viewed;
                                                        cbrt = (((float) Math.cbrt(f14)) * 116.0f) - 16.0f;
                                                    }
                                                    float abs = Math.abs(f2 - cbrt);
                                                    if (abs < 0.2f) {
                                                        CamColor fromColor2 = CamColor.fromColor(i3);
                                                        CamColor fromJch = CamColor.fromJch(fromColor2.mJ, fromColor2.mChroma, min);
                                                        float f15 = fromColor2.mJstar - fromJch.mJstar;
                                                        float f16 = fromColor2.mAstar - fromJch.mAstar;
                                                        float f17 = fromColor2.mBstar - fromJch.mBstar;
                                                        i2 = depth2;
                                                        float pow = (float) (Math.pow(Math.sqrt((f17 * f17) + (f16 * f16) + (f15 * f15)), 0.63d) * 1.41d);
                                                        if (pow <= 1.0f) {
                                                            f12 = pow;
                                                            f9 = abs;
                                                            camColor2 = fromColor2;
                                                        }
                                                    } else {
                                                        i2 = depth2;
                                                    }
                                                    if (f9 == 0.0f && f12 == 0.0f) {
                                                        break;
                                                    }
                                                    if (cbrt < f2) {
                                                        f11 = f13;
                                                    } else {
                                                        f10 = f13;
                                                    }
                                                    f4 = f3;
                                                    trimStateSet = iArr;
                                                    depth2 = i2;
                                                }
                                                CamColor camColor3 = camColor2;
                                                if (c3 == 0) {
                                                    if (camColor3 == null) {
                                                        f6 = f8;
                                                    } else {
                                                        camColor = camColor3;
                                                        f7 = f8;
                                                    }
                                                    f8 = ((f6 - f7) / 2.0f) + f7;
                                                    f4 = f3;
                                                    trimStateSet = iArr;
                                                    depth2 = i2;
                                                } else {
                                                    if (camColor3 != null) {
                                                        intFromLStar = camColor3.viewed(viewingConditions);
                                                        break;
                                                    }
                                                    f8 = ((f6 - f7) / 2.0f) + f7;
                                                    f4 = f3;
                                                    trimStateSet = iArr;
                                                    depth2 = i2;
                                                    c3 = 0;
                                                }
                                            } else {
                                                iArr = trimStateSet;
                                                i2 = depth2;
                                                if (camColor == null) {
                                                    intFromLStar = CamUtils.intFromLStar(f2);
                                                } else {
                                                    intFromLStar = camColor.viewed(viewingConditions);
                                                }
                                            }
                                        }
                                    } else {
                                        iArr = trimStateSet;
                                        i2 = depth2;
                                        intFromLStar = CamUtils.intFromLStar(f2);
                                    }
                                    color = intFromLStar;
                                } else {
                                    iArr = trimStateSet;
                                    i2 = depth2;
                                }
                                color = (16777215 & color) | (clamp << 24);
                            } else {
                                iArr = trimStateSet;
                                i2 = depth2;
                            }
                            i4 = i6 + 1;
                            if (i4 > iArr3.length) {
                                int[] iArr6 = new int[i6 <= 4 ? 8 : i6 * 2];
                                System.arraycopy(iArr3, 0, iArr6, 0, i6);
                                iArr3 = iArr6;
                            }
                            iArr3[i6] = color;
                            if (i4 > iArr2.length) {
                                ?? r1 = (Object[]) Array.newInstance(iArr2.getClass().getComponentType(), i6 > 4 ? i6 * 2 : 8);
                                System.arraycopy(iArr2, 0, r1, 0, i6);
                                iArr2 = r1;
                            }
                            iArr2[i6] = iArr;
                            iArr2 = iArr2;
                            attributeSet2 = attributeSet;
                            theme2 = theme;
                            i6 = i4;
                            z = c2;
                            depth2 = i2;
                            i5 = 0;
                            r0 = resources;
                        }
                    }
                    color = obtainAttributes.getColor(i5, -65281);
                    if (!obtainAttributes.hasValue(z)) {
                    }
                    char c22 = z;
                    if (Build.VERSION.SDK_INT < 31) {
                    }
                    f2 = obtainAttributes.getFloat(4, -1.0f);
                    obtainAttributes.recycle();
                    attributeCount = attributeSet2.getAttributeCount();
                    int[] iArr52 = new int[attributeCount];
                    i = i5;
                    int i82 = i;
                    while (i < attributeCount) {
                    }
                    int[] trimStateSet2 = StateSet.trimStateSet(iArr52, i82);
                    float f42 = 100.0f;
                    if (f2 >= 0.0f) {
                    }
                    if (f == 1.0f) {
                    }
                    int clamp2 = BundleKt.clamp((int) ((Color.alpha(color) * f) + 0.5f), 0, 255);
                    if (c == 0) {
                    }
                    color = (16777215 & color) | (clamp2 << 24);
                    i4 = i6 + 1;
                    if (i4 > iArr3.length) {
                    }
                    iArr3[i6] = color;
                    if (i4 > iArr2.length) {
                    }
                    iArr2[i6] = iArr;
                    iArr2 = iArr2;
                    attributeSet2 = attributeSet;
                    theme2 = theme;
                    i6 = i4;
                    z = c22;
                    depth2 = i2;
                    i5 = 0;
                    r0 = resources;
                } else {
                    r0 = resources;
                    attributeSet2 = attributeSet;
                    theme2 = theme;
                    z = z;
                    depth2 = depth2;
                    i5 = 0;
                }
            }
            int[] iArr7 = new int[i6];
            int[][] iArr8 = new int[i6];
            System.arraycopy(iArr3, 0, iArr7, 0, i6);
            System.arraycopy(iArr2, 0, iArr8, 0, i6);
            return new ColorStateList(iArr8, iArr7);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid color state list tag " + name);
    }
}
