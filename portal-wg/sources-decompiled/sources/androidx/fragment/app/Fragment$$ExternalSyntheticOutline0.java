package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.core.SolverVariable$Type$EnumUnboxingSharedUtility;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.datastore.preferences.protobuf.CodedOutputStream$OutputStreamEncoder;
import java.util.Optional;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract /* synthetic */ class Fragment$$ExternalSyntheticOutline0 {
    public static final void _applyState(View view, int i) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(view, "view");
        int ordinal = SolverVariable$Type$EnumUnboxingSharedUtility.ordinal(i);
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        if (FragmentManagerImpl.isLoggingEnabled(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                        }
                        view.setVisibility(4);
                        return;
                    }
                    return;
                }
                if (FragmentManagerImpl.isLoggingEnabled(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                }
                view.setVisibility(8);
                return;
            }
            if (FragmentManagerImpl.isLoggingEnabled(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
            }
            view.setVisibility(0);
            return;
        }
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            if (FragmentManagerImpl.isLoggingEnabled(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
            }
            viewGroup.removeView(view);
        }
    }

    public static /* synthetic */ String getName$1(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return "Peer";
                }
                throw null;
            }
            return "Interface";
        }
        return "Config";
    }

    public static int m(int i, int i2, int i3) {
        return CodedOutputStream$OutputStreamEncoder.computeTagSize(i) + i2 + i3;
    }

    public static /* synthetic */ String name(int i) {
        switch (i) {
            case 1:
                return "NONE";
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                return "LEFT";
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                return "TOP";
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                return "RIGHT";
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                return "BOTTOM";
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                return "BASELINE";
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                return "CENTER";
            case 8:
                return "CENTER_X";
            case 9:
                return "CENTER_Y";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String stringValueOf$1(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return "null";
                }
                return "REMOVING";
            }
            return "ADDING";
        }
        return "NONE";
    }

    public static /* synthetic */ String stringValueOf$2(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return "null";
                    }
                    return "INVISIBLE";
                }
                return "GONE";
            }
            return "VISIBLE";
        }
        return "REMOVED";
    }

    public static int m(int i, int i2, int i3, int i4) {
        return CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(i) + i2 + i3 + i4;
    }

    public static int m(Optional optional, int i, int i2) {
        return (optional.hashCode() + i) * i2;
    }

    public static String m(String str, int i) {
        return str + i;
    }

    public static String m(String str, Fragment fragment, String str2) {
        return str + fragment + str2;
    }

    public static String m(String str, String str2) {
        return str + str2;
    }

    public static /* synthetic */ void m(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ void m0m(String str, int i) {
        if (i == 0) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String name = Intrinsics.class.getName();
            int i2 = 0;
            while (!stackTrace[i2].getClassName().equals(name)) {
                i2++;
            }
            while (stackTrace[i2].getClassName().equals(name)) {
                i2++;
            }
            StackTraceElement stackTraceElement = stackTrace[i2];
            NullPointerException nullPointerException = new NullPointerException("Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str);
            Intrinsics.sanitizeStackTrace(nullPointerException, Intrinsics.class.getName());
            throw nullPointerException;
        }
    }
}
