package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.hardware.Camera;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import androidx.collection.internal.Lock;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import androidx.core.graphics.PathParser$PathDataNode;
import androidx.core.graphics.drawable.DrawableCompat$Api21Impl;
import androidx.core.os.BundleKt;
import androidx.core.provider.FontRequest;
import androidx.core.view.MenuHostHelper;
import androidx.core.view.ViewCompat;
import androidx.core.view.animation.PathInterpolatorCompat$Api21Impl;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.adapters.ListenerUtil;
import androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$1;
import androidx.datastore.core.DataStore;
import androidx.datastore.core.SingleProcessDataStore$readAndInit$api$1;
import androidx.datastore.preferences.core.Preferences$Key;
import androidx.datastore.preferences.core.PreferencesKt$edit$2;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.FontRequestEmojiCompatConfig;
import androidx.emoji2.text.MetadataRepo;
import androidx.emoji2.text.flatbuffer.MetadataList;
import androidx.emoji2.text.flatbuffer.Table;
import androidx.lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.elevation.ElevationOverlayProvider;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapePath;
import com.google.android.material.textfield.TextInputLayout;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.PerspectiveTransform;
import com.journeyapps.barcodescanner.Size;
import com.portal.wg.lite.R;
import com.portal.wg.lite.model.TunnelManager$create$2;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class FragmentKt {
    public static Field sViewFlagsField;
    public static boolean sViewFlagsFieldFetched;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0083 -> B:13:0x0066). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0086 -> B:13:0x0066). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$runMigrations(List list, SingleProcessDataStore$readAndInit$api$1 singleProcessDataStore$readAndInit$api$1, ContinuationImpl continuationImpl) {
        DataMigrationInitializer$Companion$runMigrations$1 dataMigrationInitializer$Companion$runMigrations$1;
        int i;
        List list2;
        Iterator it;
        Ref$ObjectRef ref$ObjectRef;
        Throwable th;
        if (continuationImpl instanceof DataMigrationInitializer$Companion$runMigrations$1) {
            DataMigrationInitializer$Companion$runMigrations$1 dataMigrationInitializer$Companion$runMigrations$12 = (DataMigrationInitializer$Companion$runMigrations$1) continuationImpl;
            int i2 = dataMigrationInitializer$Companion$runMigrations$12.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dataMigrationInitializer$Companion$runMigrations$12.label = i2 - Integer.MIN_VALUE;
                dataMigrationInitializer$Companion$runMigrations$1 = dataMigrationInitializer$Companion$runMigrations$12;
                Object obj = dataMigrationInitializer$Companion$runMigrations$1.result;
                i = dataMigrationInitializer$Companion$runMigrations$1.label;
                Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (i == 0) {
                    if (i != 1) {
                        if (i == 2) {
                            it = dataMigrationInitializer$Companion$runMigrations$1.L$1;
                            ref$ObjectRef = (Ref$ObjectRef) dataMigrationInitializer$Companion$runMigrations$1.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                ref$ObjectRef = ref$ObjectRef;
                            } catch (Throwable th2) {
                                Object obj3 = ref$ObjectRef.element;
                                if (obj3 == null) {
                                    ref$ObjectRef.element = th2;
                                    ref$ObjectRef = ref$ObjectRef;
                                } else {
                                    ResultKt.addSuppressed((Throwable) obj3, th2);
                                    ref$ObjectRef = ref$ObjectRef;
                                }
                            }
                            while (it.hasNext()) {
                                Function1 function1 = (Function1) it.next();
                                dataMigrationInitializer$Companion$runMigrations$1.L$0 = ref$ObjectRef;
                                dataMigrationInitializer$Companion$runMigrations$1.L$1 = it;
                                dataMigrationInitializer$Companion$runMigrations$1.label = 2;
                                if (function1.invoke(dataMigrationInitializer$Companion$runMigrations$1) == obj2) {
                                    return obj2;
                                }
                            }
                            th = (Throwable) ref$ObjectRef.element;
                            if (th == null) {
                                return Unit.INSTANCE;
                            }
                            throw th;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list2 = (List) dataMigrationInitializer$Companion$runMigrations$1.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    ArrayList arrayList = new ArrayList();
                    TunnelManager$create$2 tunnelManager$create$2 = new TunnelManager$create$2(list, arrayList, (Continuation) null, 1);
                    dataMigrationInitializer$Companion$runMigrations$1.L$0 = arrayList;
                    dataMigrationInitializer$Companion$runMigrations$1.label = 1;
                    if (singleProcessDataStore$readAndInit$api$1.updateData(tunnelManager$create$2, dataMigrationInitializer$Companion$runMigrations$1) != obj2) {
                        list2 = arrayList;
                    } else {
                        return obj2;
                    }
                }
                Object obj4 = new Object();
                it = list2.iterator();
                ref$ObjectRef = obj4;
                while (it.hasNext()) {
                }
                th = (Throwable) ref$ObjectRef.element;
                if (th == null) {
                }
            }
        }
        dataMigrationInitializer$Companion$runMigrations$1 = new ContinuationImpl(continuationImpl);
        Object obj5 = dataMigrationInitializer$Companion$runMigrations$1.result;
        i = dataMigrationInitializer$Companion$runMigrations$1.label;
        Object obj22 = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i == 0) {
        }
        Object obj42 = new Object();
        it = list2.iterator();
        ref$ObjectRef = obj42;
        while (it.hasNext()) {
        }
        th = (Throwable) ref$ObjectRef.element;
        if (th == null) {
        }
    }

    public static void applyIconTint(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = drawable.mutate();
            if (colorStateList != null && colorStateList.isStateful()) {
                int[] drawableState = textInputLayout.getDrawableState();
                int[] drawableState2 = checkableImageButton.getDrawableState();
                int length = drawableState.length;
                int[] copyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
                System.arraycopy(drawableState2, 0, copyOf, length, drawableState2.length);
                DrawableCompat$Api21Impl.setTintList(drawable, ColorStateList.valueOf(colorStateList.getColorForState(copyOf, colorStateList.getDefaultColor())));
            } else {
                DrawableCompat$Api21Impl.setTintList(drawable, colorStateList);
            }
            if (mode != null) {
                DrawableCompat$Api21Impl.setTintMode(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public static final Preferences$Key booleanKey(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new Preferences$Key(name);
    }

    public static int combins(int i, int i2) {
        int i3 = i - i2;
        if (i3 > i2) {
            i3 = i2;
            i2 = i3;
        }
        int i4 = 1;
        int i5 = 1;
        while (i > i2) {
            i4 *= i;
            if (i5 <= i3) {
                i4 /= i5;
                i5++;
            }
            i--;
        }
        while (i5 <= i3) {
            i4 /= i5;
            i5++;
        }
        return i4;
    }

    public static int computeScrollExtent(RecyclerView.State state, EmojiCompat.Config config, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z) {
        if (layoutManager.getChildCount() != 0 && state.getItemCount() != 0 && view != null && view2 != null) {
            if (!z) {
                return Math.abs(RecyclerView.LayoutManager.getPosition(view) - RecyclerView.LayoutManager.getPosition(view2)) + 1;
            }
            return Math.min(config.getTotalSpace(), config.getDecoratedEnd(view2) - config.getDecoratedStart(view));
        }
        return 0;
    }

    public static int computeScrollOffset(RecyclerView.State state, EmojiCompat.Config config, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z, boolean z2) {
        int max;
        if (layoutManager.getChildCount() == 0 || state.getItemCount() == 0 || view == null || view2 == null) {
            return 0;
        }
        int min = Math.min(RecyclerView.LayoutManager.getPosition(view), RecyclerView.LayoutManager.getPosition(view2));
        int max2 = Math.max(RecyclerView.LayoutManager.getPosition(view), RecyclerView.LayoutManager.getPosition(view2));
        if (z2) {
            max = Math.max(0, (state.getItemCount() - max2) - 1);
        } else {
            max = Math.max(0, min);
        }
        if (!z) {
            return max;
        }
        return Math.round((max * (Math.abs(config.getDecoratedEnd(view2) - config.getDecoratedStart(view)) / (Math.abs(RecyclerView.LayoutManager.getPosition(view) - RecyclerView.LayoutManager.getPosition(view2)) + 1))) + (config.getStartAfterPadding() - config.getDecoratedStart(view)));
    }

    public static int computeScrollRange(RecyclerView.State state, EmojiCompat.Config config, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z) {
        if (layoutManager.getChildCount() != 0 && state.getItemCount() != 0 && view != null && view2 != null) {
            if (!z) {
                return state.getItemCount();
            }
            return (int) (((config.getDecoratedEnd(view2) - config.getDecoratedStart(view)) / (Math.abs(RecyclerView.LayoutManager.getPosition(view) - RecyclerView.LayoutManager.getPosition(view2)) + 1)) * state.getItemCount());
        }
        return 0;
    }

    public static ImageView.ScaleType convertScaleType(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 5) {
                            if (i != 6) {
                                return ImageView.ScaleType.CENTER;
                            }
                            return ImageView.ScaleType.CENTER_INSIDE;
                        }
                        return ImageView.ScaleType.CENTER_CROP;
                    }
                    return ImageView.ScaleType.FIT_END;
                }
                return ImageView.ScaleType.FIT_CENTER;
            }
            return ImageView.ScaleType.FIT_START;
        }
        return ImageView.ScaleType.FIT_XY;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.emoji2.text.EmojiCompat$Config, androidx.emoji2.text.FontRequestEmojiCompatConfig] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static FontRequestEmojiCompatConfig create(Context context) {
        Lock lock;
        ProviderInfo providerInfo;
        FontRequest fontRequest;
        ApplicationInfo applicationInfo;
        if (Build.VERSION.SDK_INT >= 28) {
            lock = new Lock(14);
        } else {
            lock = new Lock(14);
        }
        PackageManager packageManager = context.getPackageManager();
        BundleKt.checkNotNull(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (it.hasNext()) {
                providerInfo = it.next().providerInfo;
                if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                    break;
                }
            } else {
                providerInfo = null;
                break;
            }
        }
        if (providerInfo != null) {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signingSignatures = lock.getSigningSignatures(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signingSignatures) {
                    arrayList.add(signature.toByteArray());
                }
                fontRequest = new FontRequest(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException e) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e);
            }
            if (fontRequest != null) {
                return null;
            }
            return new EmojiCompat.Config(new FontRequestEmojiCompatConfig.FontRequestMetadataLoader(context, fontRequest));
        }
        fontRequest = null;
        if (fontRequest != null) {
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.fragment.app.FragmentKt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [androidx.fragment.app.FragmentKt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3, types: [androidx.fragment.app.FragmentKt, java.lang.Object] */
    public static FragmentKt createCornerTreatment(int i) {
        if (i != 0) {
            if (i != 1) {
                return new Object();
            }
            return new Object();
        }
        return new Object();
    }

    public static float distance(float f, float f2, float f3, float f4) {
        double d = f - f3;
        double d2 = f2 - f4;
        return (float) Math.sqrt((d2 * d2) + (d * d));
    }

    public static final Object edit(DataStore dataStore, Function2 function2, Continuation continuation) {
        return dataStore.updateData(new PreferencesKt$edit$2(function2, null, 0), continuation);
    }

    public static int getCameraId(int i) {
        boolean z;
        int numberOfCameras = Camera.getNumberOfCameras();
        if (numberOfCameras == 0) {
            Log.w("com.google.zxing.client.android.camera.open.OpenCameraInterface", "No cameras!");
            return -1;
        }
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            i = 0;
            while (i < numberOfCameras) {
                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                Camera.getCameraInfo(i, cameraInfo);
                if (cameraInfo.facing == 0) {
                    break;
                }
                i++;
            }
        }
        if (i < numberOfCameras) {
            return i;
        }
        if (z) {
            return -1;
        }
        return 0;
    }

    public static int getColor(View view, int i) {
        Context context = view.getContext();
        TypedValue resolveTypedValueOrThrow = resolveTypedValueOrThrow(view.getContext(), i, view.getClass().getCanonicalName());
        int i2 = resolveTypedValueOrThrow.resourceId;
        if (i2 != 0) {
            return ContextCompat.Api23Impl.getColor(context, i2);
        }
        return resolveTypedValueOrThrow.data;
    }

    public static ColorStateList getColorStateList(Context context, TypedArray typedArray, int i) {
        int resourceId;
        ColorStateList colorStateList;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateList = ContextCompat.getColorStateList(context, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateList;
    }

    public static Drawable getDrawable(Context context, TypedArray typedArray, int i) {
        int resourceId;
        Drawable drawable;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0 && (drawable = BundleKt.getDrawable(context, resourceId)) != null) {
            return drawable;
        }
        return typedArray.getDrawable(i);
    }

    public static float getLegacyControlPoint(String[] strArr, int i) {
        float parseFloat = Float.parseFloat(strArr[i]);
        if (parseFloat >= 0.0f && parseFloat <= 1.0f) {
            return parseFloat;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + parseFloat);
    }

    public static int getRSSvalue(int[] iArr, int i, boolean z) {
        boolean z2;
        int[] iArr2 = iArr;
        int i2 = 0;
        for (int i3 : iArr2) {
            i2 += i3;
        }
        int length = iArr2.length;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int i7 = length - 1;
            if (i4 < i7) {
                int i8 = 1 << i4;
                i6 |= i8;
                int i9 = 1;
                while (i9 < iArr2[i4]) {
                    int i10 = i2 - i9;
                    int i11 = length - i4;
                    int i12 = i11 - 2;
                    int combins = combins(i10 - 1, i12);
                    if (z && i6 == 0) {
                        int i13 = i11 - 1;
                        if (i10 - i13 >= i13) {
                            combins -= combins(i10 - i11, i12);
                        }
                    }
                    boolean z3 = true;
                    if (i11 - 1 > 1) {
                        int i14 = i10 - i12;
                        int i15 = 0;
                        while (i14 > i) {
                            i15 += combins((i10 - i14) - 1, i11 - 3);
                            i14--;
                            z3 = z3;
                        }
                        z2 = z3;
                        combins -= (i7 - i4) * i15;
                    } else {
                        z2 = true;
                        if (i10 > i) {
                            combins--;
                        }
                    }
                    i5 += combins;
                    i9++;
                    i6 &= ~i8;
                    iArr2 = iArr;
                }
                i2 -= i9;
                i4++;
                iArr2 = iArr;
            } else {
                return i5;
            }
        }
    }

    public static String getTextString(TextView textView) {
        return textView.getText().toString();
    }

    public static boolean isColorLight(int i) {
        double pow;
        double pow2;
        double pow3;
        if (i != 0) {
            ThreadLocal threadLocal = ColorUtils.TEMP_ARRAY;
            double[] dArr = (double[]) threadLocal.get();
            if (dArr == null) {
                dArr = new double[3];
                threadLocal.set(dArr);
            }
            int red = Color.red(i);
            int green = Color.green(i);
            int blue = Color.blue(i);
            if (dArr.length == 3) {
                double d = red / 255.0d;
                if (d < 0.04045d) {
                    pow = d / 12.92d;
                } else {
                    pow = Math.pow((d + 0.055d) / 1.055d, 2.4d);
                }
                double d2 = green / 255.0d;
                if (d2 < 0.04045d) {
                    pow2 = d2 / 12.92d;
                } else {
                    pow2 = Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
                }
                double d3 = blue / 255.0d;
                if (d3 < 0.04045d) {
                    pow3 = d3 / 12.92d;
                } else {
                    pow3 = Math.pow((d3 + 0.055d) / 1.055d, 2.4d);
                }
                dArr[0] = ((0.1805d * pow3) + (0.3576d * pow2) + (0.4124d * pow)) * 100.0d;
                double d4 = ((0.0722d * pow3) + (0.7152d * pow2) + (0.2126d * pow)) * 100.0d;
                dArr[1] = d4;
                dArr[2] = ((pow3 * 0.9505d) + (pow2 * 0.1192d) + (pow * 0.0193d)) * 100.0d;
                if (d4 / 100.0d <= 0.5d) {
                    return false;
                }
                return true;
            }
            throw new IllegalArgumentException("outXyz must have a length of 3.");
        }
        return false;
    }

    public static boolean isFontScaleAtLeast1_3(Context context) {
        if (context.getResources().getConfiguration().fontScale >= 1.3f) {
            return true;
        }
        return false;
    }

    public static boolean isLegacyEasingType(String str, String str2) {
        if (str.startsWith(str2.concat("(")) && str.endsWith(")")) {
            return true;
        }
        return false;
    }

    public static int layer(int i, int i2, float f) {
        return ColorUtils.compositeColors(ColorUtils.setAlphaComponent(i2, Math.round(Color.alpha(i2) * f)), i);
    }

    public static void playTogether(AnimatorSet animatorSet, ArrayList arrayList) {
        int size = arrayList.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            Animator animator = (Animator) arrayList.get(i);
            j = Math.max(j, animator.getDuration() + animator.getStartDelay());
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 0);
        ofInt.setDuration(j);
        arrayList.add(0, ofInt);
        animatorSet.playTogether(arrayList);
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [androidx.emoji2.text.flatbuffer.MetadataList, androidx.emoji2.text.flatbuffer.Table] */
    public static MetadataList read(MappedByteBuffer mappedByteBuffer) {
        long j;
        ByteBuffer duplicate = mappedByteBuffer.duplicate();
        duplicate.order(ByteOrder.BIG_ENDIAN);
        duplicate.position(duplicate.position() + 4);
        int i = duplicate.getShort() & 65535;
        if (i <= 100) {
            duplicate.position(duplicate.position() + 6);
            int i2 = 0;
            while (true) {
                if (i2 < i) {
                    int i3 = duplicate.getInt();
                    duplicate.position(duplicate.position() + 4);
                    j = duplicate.getInt() & 4294967295L;
                    duplicate.position(duplicate.position() + 4);
                    if (1835365473 == i3) {
                        break;
                    }
                    i2++;
                } else {
                    j = -1;
                    break;
                }
            }
            if (j != -1) {
                duplicate.position(duplicate.position() + ((int) (j - duplicate.position())));
                duplicate.position(duplicate.position() + 12);
                long j2 = duplicate.getInt() & 4294967295L;
                for (int i4 = 0; i4 < j2; i4++) {
                    int i5 = duplicate.getInt();
                    long j3 = duplicate.getInt() & 4294967295L;
                    duplicate.getInt();
                    if (1164798569 == i5 || 1701669481 == i5) {
                        duplicate.position((int) (j3 + j));
                        ?? table = new Table();
                        duplicate.order(ByteOrder.LITTLE_ENDIAN);
                        int position = duplicate.position() + duplicate.getInt(duplicate.position());
                        table.bb = duplicate;
                        table.bb_pos = position;
                        int i6 = position - duplicate.getInt(position);
                        table.vtable_start = i6;
                        table.vtable_size = ((ByteBuffer) table.bb).getShort(i6);
                        return table;
                    }
                }
            }
            throw new IOException("Cannot read metadata.");
        }
        throw new IOException("Cannot read metadata.");
    }

    public static void refreshIconDrawableState(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() != null && colorStateList != null && colorStateList.isStateful()) {
            int[] drawableState = textInputLayout.getDrawableState();
            int[] drawableState2 = checkableImageButton.getDrawableState();
            int length = drawableState.length;
            int[] copyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
            System.arraycopy(drawableState2, 0, copyOf, length, drawableState2.length);
            int colorForState = colorStateList.getColorForState(copyOf, colorStateList.getDefaultColor());
            Drawable mutate = drawable.mutate();
            DrawableCompat$Api21Impl.setTintList(mutate, ColorStateList.valueOf(colorForState));
            checkableImageButton.setImageDrawable(mutate);
        }
    }

    public static TypedValue resolve(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static boolean resolveBoolean(Context context, int i, boolean z) {
        TypedValue resolve = resolve(context, i);
        if (resolve != null && resolve.type == 18) {
            if (resolve.data != 0) {
                return true;
            }
            return false;
        }
        return z;
    }

    public static int resolveThemeDuration(Context context, int i, int i2) {
        TypedValue resolve = resolve(context, i);
        if (resolve != null && resolve.type == 16) {
            return resolve.data;
        }
        return i2;
    }

    public static TimeInterpolator resolveThemeInterpolator(Context context, int i, TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type == 3) {
            String valueOf = String.valueOf(typedValue.string);
            if (!isLegacyEasingType(valueOf, "cubic-bezier") && !isLegacyEasingType(valueOf, "path")) {
                return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
            }
            if (isLegacyEasingType(valueOf, "cubic-bezier")) {
                String[] split = valueOf.substring(13, valueOf.length() - 1).split(",");
                if (split.length == 4) {
                    return PathInterpolatorCompat$Api21Impl.createPathInterpolator(getLegacyControlPoint(split, 0), getLegacyControlPoint(split, 1), getLegacyControlPoint(split, 2), getLegacyControlPoint(split, 3));
                }
                throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + split.length);
            }
            if (isLegacyEasingType(valueOf, "path")) {
                String substring = valueOf.substring(5, valueOf.length() - 1);
                Path path = new Path();
                PathParser$PathDataNode[] createNodesFromPathData = BundleKt.createNodesFromPathData(substring);
                if (createNodesFromPathData != null) {
                    try {
                        PathParser$PathDataNode.nodesToPath(createNodesFromPathData, path);
                    } catch (RuntimeException e) {
                        throw new RuntimeException("Error in parsing " + substring, e);
                    }
                } else {
                    path = null;
                }
                return PathInterpolatorCompat$Api21Impl.createPathInterpolator(path);
            }
            throw new IllegalArgumentException("Invalid motion easing type: ".concat(valueOf));
        }
        throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
    }

    public static TypedValue resolveTypedValueOrThrow(Context context, int i, String str) {
        TypedValue resolve = resolve(context, i);
        if (resolve != null) {
            return resolve;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i)));
    }

    public static int round(float f) {
        float f2;
        if (f < 0.0f) {
            f2 = -0.5f;
        } else {
            f2 = 0.5f;
        }
        return (int) (f + f2);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static BitMatrix sampleGrid(BitMatrix bitMatrix, int i, int i2, PerspectiveTransform perspectiveTransform) {
        int i3 = i2;
        PerspectiveTransform perspectiveTransform2 = perspectiveTransform;
        if (i > 0 && i3 > 0) {
            BitMatrix bitMatrix2 = new BitMatrix(i, i3);
            int i4 = i * 2;
            float[] fArr = new float[i4];
            int i5 = 0;
            while (i5 < i3) {
                float f = i5 + 0.5f;
                for (int i6 = 0; i6 < i4; i6 += 2) {
                    fArr[i6] = (i6 / 2) + 0.5f;
                    fArr[i6 + 1] = f;
                }
                float f2 = perspectiveTransform2.a11;
                float f3 = perspectiveTransform2.a12;
                float f4 = perspectiveTransform2.a13;
                float f5 = perspectiveTransform2.a21;
                float f6 = perspectiveTransform2.a22;
                float f7 = perspectiveTransform2.a23;
                float f8 = perspectiveTransform2.a31;
                float f9 = perspectiveTransform2.a32;
                float f10 = perspectiveTransform2.a33;
                int i7 = i4 - 1;
                for (int i8 = 0; i8 < i7; i8 += 2) {
                    float f11 = fArr[i8];
                    int i9 = i8 + 1;
                    float f12 = fArr[i9];
                    float f13 = (f7 * f12) + (f4 * f11) + f10;
                    fArr[i8] = (((f5 * f12) + (f2 * f11)) + f8) / f13;
                    fArr[i9] = (((f12 * f6) + (f11 * f3)) + f9) / f13;
                }
                int i10 = bitMatrix.width;
                int i11 = bitMatrix.height;
                boolean z = true;
                for (int i12 = 0; i12 < i7 && z; i12 += 2) {
                    int i13 = (int) fArr[i12];
                    int i14 = i12 + 1;
                    int i15 = (int) fArr[i14];
                    if (i13 >= -1 && i13 <= i10 && i15 >= -1 && i15 <= i11) {
                        if (i13 == -1) {
                            fArr[i12] = 0.0f;
                        } else if (i13 == i10) {
                            fArr[i12] = i10 - 1;
                        } else {
                            z = false;
                            if (i15 != -1) {
                                fArr[i14] = 0.0f;
                            } else if (i15 == i11) {
                                fArr[i14] = i11 - 1;
                            }
                            z = true;
                        }
                        z = true;
                        if (i15 != -1) {
                        }
                        z = true;
                    } else {
                        throw NotFoundException.INSTANCE;
                    }
                }
                boolean z2 = true;
                for (int i16 = i4 - 2; i16 >= 0 && z2; i16 -= 2) {
                    int i17 = (int) fArr[i16];
                    int i18 = i16 + 1;
                    int i19 = (int) fArr[i18];
                    if (i17 >= -1 && i17 <= i10 && i19 >= -1 && i19 <= i11) {
                        if (i17 == -1) {
                            fArr[i16] = 0.0f;
                        } else if (i17 == i10) {
                            fArr[i16] = i10 - 1;
                        } else {
                            z2 = false;
                            if (i19 != -1) {
                                fArr[i18] = 0.0f;
                            } else if (i19 == i11) {
                                fArr[i18] = i11 - 1;
                            }
                            z2 = true;
                        }
                        z2 = true;
                        if (i19 != -1) {
                        }
                        z2 = true;
                    } else {
                        throw NotFoundException.INSTANCE;
                    }
                }
                for (int i20 = 0; i20 < i4; i20 += 2) {
                    try {
                        if (bitMatrix.get((int) fArr[i20], (int) fArr[i20 + 1])) {
                            bitMatrix2.set(i20 / 2, i5);
                        }
                    } catch (ArrayIndexOutOfBoundsException unused) {
                        throw NotFoundException.INSTANCE;
                    }
                }
                i5++;
                i3 = i2;
                perspectiveTransform2 = perspectiveTransform;
            }
            return bitMatrix2;
        }
        throw NotFoundException.INSTANCE;
    }

    public static final void setFragmentResult(Fragment fragment, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        FragmentManagerImpl parentFragmentManager = fragment.getParentFragmentManager();
        FragmentManager$LifecycleAwareResultListener fragmentManager$LifecycleAwareResultListener = (FragmentManager$LifecycleAwareResultListener) parentFragmentManager.mResultListeners.get(str);
        if (fragmentManager$LifecycleAwareResultListener != null && fragmentManager$LifecycleAwareResultListener.mLifecycle.state.compareTo(Lifecycle$State.STARTED) >= 0) {
            fragmentManager$LifecycleAwareResultListener.onFragmentResult(str, bundle);
        } else {
            parentFragmentManager.mResults.put(str, bundle);
        }
        if (FragmentManagerImpl.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "Setting fragment result with key " + str + " and result " + bundle);
        }
    }

    public static void setIconClickable(CheckableImageButton checkableImageButton) {
        int i;
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        boolean hasOnClickListeners = ViewCompat.Api15Impl.hasOnClickListeners(checkableImageButton);
        checkableImageButton.setFocusable(hasOnClickListeners);
        checkableImageButton.setClickable(hasOnClickListeners);
        checkableImageButton.pressable = hasOnClickListeners;
        checkableImageButton.setLongClickable(false);
        if (hasOnClickListeners) {
            i = 1;
        } else {
            i = 2;
        }
        ViewCompat.Api16Impl.setImportantForAccessibility(checkableImageButton, i);
    }

    public static void setParentAbsoluteElevation(View view, MaterialShapeDrawable materialShapeDrawable) {
        ElevationOverlayProvider elevationOverlayProvider = materialShapeDrawable.drawableState.elevationOverlayProvider;
        if (elevationOverlayProvider != null && elevationOverlayProvider.elevationOverlayEnabled) {
            float f = 0.0f;
            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                f += ViewCompat.Api21Impl.getElevation((View) parent);
            }
            MaterialShapeDrawable.MaterialShapeDrawableState materialShapeDrawableState = materialShapeDrawable.drawableState;
            if (materialShapeDrawableState.parentAbsoluteElevation != f) {
                materialShapeDrawableState.parentAbsoluteElevation = f;
                materialShapeDrawable.updateZ();
            }
        }
    }

    public static void setText(TextView textView, CharSequence charSequence) {
        boolean z;
        CharSequence text = textView.getText();
        if (charSequence != text) {
            if (charSequence != null || text.length() != 0) {
                if (charSequence instanceof Spanned) {
                    if (charSequence.equals(text)) {
                        return;
                    }
                } else {
                    boolean z2 = true;
                    if (charSequence == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (text != null) {
                        z2 = false;
                    }
                    if (z == z2) {
                        if (charSequence != null) {
                            int length = charSequence.length();
                            if (length == text.length()) {
                                for (int i = 0; i < length; i++) {
                                    if (charSequence.charAt(i) == text.charAt(i)) {
                                    }
                                }
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                }
                textView.setText(charSequence);
            }
        }
    }

    public static void setTextWatcher(TextView textView, InverseBindingListener inverseBindingListener) {
        TextWatcher anonymousClass10;
        if (inverseBindingListener == null) {
            anonymousClass10 = null;
        } else {
            anonymousClass10 = new SearchView.AnonymousClass10(1, inverseBindingListener);
        }
        int i = ListenerUtil.$r8$clinit;
        Object tag = textView.getTag(R.id.textWatcher);
        textView.setTag(R.id.textWatcher, anonymousClass10);
        TextWatcher textWatcher = (TextWatcher) tag;
        if (textWatcher != null) {
            textView.removeTextChangedListener(textWatcher);
        }
        if (anonymousClass10 != null) {
            textView.addTextChangedListener(anonymousClass10);
        }
    }

    public static final Preferences$Key stringKey(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new Preferences$Key(name);
    }

    public static int sum(int[] iArr) {
        int i = 0;
        for (int i2 : iArr) {
            i += i2;
        }
        return i;
    }

    public static int toActivityTransitResId(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(android.R.style.Animation.Activity, new int[]{i});
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    public static void validateMainThread() {
        if (Looper.getMainLooper() == Looper.myLooper()) {
        } else {
            throw new IllegalStateException("Must be called from the main thread.");
        }
    }

    public abstract int calculateInnerMargin(ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract float calculateSlideOffset(int i);

    public abstract int getCoplanarSiblingAdjacentMargin(ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract void getCornerPath(ShapePath shapePath, float f, float f2);

    public abstract int getExpandedOffset();

    public abstract InputFilter[] getFilters(InputFilter[] inputFilterArr);

    public abstract int getHiddenOffset();

    public abstract int getMaxViewPositionHorizontal();

    public abstract int getMinViewPositionHorizontal();

    public abstract int getOuterEdge(View view);

    public abstract int getParentInnerEdge(CoordinatorLayout coordinatorLayout);

    public abstract float getScore(Size size, Size size2);

    public abstract int getSheetEdge();

    public abstract boolean isEnabled();

    public abstract boolean isExpandingOutwards(float f);

    public abstract boolean isReleasedCloseToInnerEdge(View view);

    public abstract boolean isSwipeSignificant(float f, float f2);

    public abstract void onFailed(Throwable th);

    public abstract View onFindViewById(int i);

    public abstract void onFontRetrievalFailed(int i);

    public abstract void onFontRetrieved(Typeface typeface, boolean z);

    public abstract boolean onHasView();

    public abstract void onLoaded(MetadataRepo metadataRepo);

    public abstract Rect scalePreview(Size size, Size size2);

    public abstract void setAllCaps(boolean z);

    public abstract void setEnabled(boolean z);

    public void setTransitionVisibility(View view, int i) {
        if (!sViewFlagsFieldFetched) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                sViewFlagsField = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsBase", "fetchViewFlagsField: ");
            }
            sViewFlagsFieldFetched = true;
        }
        Field field = sViewFlagsField;
        if (field != null) {
            try {
                sViewFlagsField.setInt(view, i | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public abstract boolean shouldHide(View view, float f);

    public abstract void updateCoplanarSiblingAdjacentMargin(ViewGroup.MarginLayoutParams marginLayoutParams, int i);

    public abstract void updateCoplanarSiblingLayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2);

    public abstract TransformationMethod wrapTransformationMethod(TransformationMethod transformationMethod);

    public static float distance(int i, int i2, int i3, int i4) {
        double d = i - i3;
        double d2 = i2 - i4;
        return (float) Math.sqrt((d2 * d2) + (d * d));
    }

    public static ColorStateList getColorStateList(Context context, MenuHostHelper menuHostHelper, int i) {
        int resourceId;
        ColorStateList colorStateList;
        TypedArray typedArray = (TypedArray) menuHostHelper.mMenuProviders;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateList = ContextCompat.getColorStateList(context, resourceId)) == null) ? menuHostHelper.getColorStateList(i) : colorStateList;
    }

    public static int getColor(Context context, int i, int i2) {
        Integer num;
        int i3;
        TypedValue resolve = resolve(context, i);
        if (resolve != null) {
            int i4 = resolve.resourceId;
            if (i4 != 0) {
                i3 = ContextCompat.Api23Impl.getColor(context, i4);
            } else {
                i3 = resolve.data;
            }
            num = Integer.valueOf(i3);
        } else {
            num = null;
        }
        return num != null ? num.intValue() : i2;
    }
}
