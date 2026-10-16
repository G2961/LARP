package kotlinx.coroutines.flow;

import androidx.databinding.InverseBindingListener;
import androidx.datastore.core.SingleProcessDataStore$data$1;
import com.google.zxing.common.reedsolomon.GenericGF;
import com.google.zxing.pdf417.decoder.ec.ModulusGF;
import com.journeyapps.barcodescanner.DecoderThread;
import com.portal.wg.lite.R;
import com.portal.wg.lite.crypto.KeyPair;
import com.portal.wg.lite.databinding.AppListItemBindingImpl;
import com.portal.wg.lite.model.ApplicationData;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.internal.SafeCollector;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class SafeFlow implements InverseBindingListener, Flow {
    public final /* synthetic */ int $r8$classId;
    public Object block;

    /* JADX WARN: Removed duplicated region for block: B:21:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector flowCollector, Continuation continuation) {
        AbstractFlow$collect$1 abstractFlow$collect$1;
        int i;
        Throwable th;
        SafeCollector safeCollector;
        if (continuation instanceof AbstractFlow$collect$1) {
            abstractFlow$collect$1 = (AbstractFlow$collect$1) continuation;
            int i2 = abstractFlow$collect$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                abstractFlow$collect$1.label = i2 - Integer.MIN_VALUE;
                Object obj = abstractFlow$collect$1.result;
                i = abstractFlow$collect$1.label;
                Unit unit = Unit.INSTANCE;
                if (i == 0) {
                    if (i == 1) {
                        safeCollector = abstractFlow$collect$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                        } catch (Throwable th2) {
                            th = th2;
                            safeCollector.releaseIntercepted();
                            throw th;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    CoroutineContext coroutineContext = abstractFlow$collect$1._context;
                    Intrinsics.checkNotNull(coroutineContext);
                    SafeCollector safeCollector2 = new SafeCollector(flowCollector, coroutineContext);
                    try {
                        abstractFlow$collect$1.L$0 = safeCollector2;
                        abstractFlow$collect$1.label = 1;
                        Object invoke = ((SingleProcessDataStore$data$1) this.block).invoke(safeCollector2, abstractFlow$collect$1);
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (invoke != coroutineSingletons) {
                            invoke = unit;
                        }
                        if (invoke == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        safeCollector = safeCollector2;
                    } catch (Throwable th3) {
                        th = th3;
                        safeCollector = safeCollector2;
                        safeCollector.releaseIntercepted();
                        throw th;
                    }
                }
                safeCollector.releaseIntercepted();
                return unit;
            }
        }
        abstractFlow$collect$1 = new AbstractFlow$collect$1(this, continuation);
        Object obj2 = abstractFlow$collect$1.result;
        i = abstractFlow$collect$1.label;
        Unit unit2 = Unit.INSTANCE;
        if (i == 0) {
        }
        safeCollector.releaseIntercepted();
        return unit2;
    }

    public void decode(int[] iArr, int i) {
        int[] iArr2;
        int[] iArr3;
        int i2;
        KeyPair keyPair;
        int i3;
        KeyPair keyPair2;
        KeyPair keyPair3;
        int i4;
        int i5;
        int i6 = i;
        GenericGF genericGF = (GenericGF) this.block;
        if (iArr.length != 0) {
            int length = iArr.length;
            int i7 = 0;
            int i8 = 1;
            if (length > 1 && iArr[0] == 0) {
                int i9 = 1;
                while (i9 < length && iArr[i9] == 0) {
                    i9++;
                }
                if (i9 == length) {
                    iArr2 = new int[]{0};
                } else {
                    int i10 = length - i9;
                    int[] iArr4 = new int[i10];
                    System.arraycopy(iArr, i9, iArr4, 0, i10);
                    iArr2 = iArr4;
                }
            } else {
                iArr2 = iArr;
            }
            int[] iArr5 = new int[i6];
            boolean z = true;
            for (int i11 = 0; i11 < i6; i11++) {
                int i12 = genericGF.expTable[genericGF.generatorBase + i11];
                if (i12 == 0) {
                    i5 = iArr2[iArr2.length - 1];
                } else {
                    if (i12 == 1) {
                        i4 = 0;
                        for (int i13 : iArr2) {
                            GenericGF genericGF2 = GenericGF.AZTEC_DATA_12;
                            i4 ^= i13;
                        }
                    } else {
                        i4 = iArr2[0];
                        int length2 = iArr2.length;
                        for (int i14 = 1; i14 < length2; i14++) {
                            i4 = genericGF.multiply(i12, i4) ^ iArr2[i14];
                        }
                    }
                    i5 = i4;
                }
                iArr5[(i6 - 1) - i11] = i5;
                if (i5 != 0) {
                    z = false;
                }
            }
            if (!z) {
                KeyPair keyPair4 = new KeyPair(genericGF, iArr5);
                genericGF.getClass();
                KeyPair keyPair5 = genericGF.zero;
                if (i6 >= 0) {
                    int[] iArr6 = new int[i6 + 1];
                    iArr6[0] = 1;
                    KeyPair keyPair6 = new KeyPair(genericGF, iArr6);
                    if (keyPair6.getDegree() >= keyPair4.getDegree()) {
                        keyPair6 = keyPair4;
                        keyPair4 = keyPair6;
                    }
                    KeyPair keyPair7 = keyPair4;
                    KeyPair keyPair8 = keyPair6;
                    KeyPair keyPair9 = genericGF.one;
                    KeyPair keyPair10 = keyPair5;
                    while (keyPair8.getDegree() >= i6 / 2) {
                        if (!keyPair8.isZero()) {
                            int inverse = genericGF.inverse(keyPair8.getCoefficient(keyPair8.getDegree()));
                            KeyPair keyPair11 = keyPair5;
                            while (keyPair7.getDegree() >= keyPair8.getDegree() && !keyPair7.isZero()) {
                                int degree = keyPair7.getDegree() - keyPair8.getDegree();
                                int multiply = genericGF.multiply(keyPair7.getCoefficient(keyPair7.getDegree()), inverse);
                                if (degree >= 0) {
                                    if (multiply == 0) {
                                        i3 = i8;
                                        keyPair2 = keyPair5;
                                    } else {
                                        int[] iArr7 = new int[degree + 1];
                                        iArr7[i7] = multiply;
                                        i3 = i8;
                                        keyPair2 = new KeyPair(genericGF, iArr7);
                                    }
                                    keyPair11 = keyPair11.addOrSubtract(keyPair2);
                                    int[] iArr8 = (int[]) keyPair8.publicKey;
                                    GenericGF genericGF3 = (GenericGF) keyPair8.privateKey;
                                    if (degree >= 0) {
                                        if (multiply == 0) {
                                            keyPair3 = genericGF3.zero;
                                        } else {
                                            int length3 = iArr8.length;
                                            int[] iArr9 = new int[degree + length3];
                                            int i15 = 0;
                                            while (i15 < length3) {
                                                int i16 = i15;
                                                iArr9[i16] = genericGF3.multiply(iArr8[i16], multiply);
                                                i15 = i16 + 1;
                                            }
                                            keyPair3 = new KeyPair(genericGF3, iArr9);
                                        }
                                        keyPair7 = keyPair7.addOrSubtract(keyPair3);
                                        i8 = i3;
                                        i7 = 0;
                                    } else {
                                        throw new IllegalArgumentException();
                                    }
                                } else {
                                    throw new IllegalArgumentException();
                                }
                            }
                            int i17 = i8;
                            GenericGF genericGF4 = (GenericGF) keyPair11.privateKey;
                            if (genericGF4.equals((GenericGF) keyPair9.privateKey)) {
                                if (!keyPair11.isZero() && !keyPair9.isZero()) {
                                    int[] iArr10 = (int[]) keyPair11.publicKey;
                                    int length4 = iArr10.length;
                                    int[] iArr11 = (int[]) keyPair9.publicKey;
                                    int length5 = iArr11.length;
                                    int[] iArr12 = new int[(length4 + length5) - 1];
                                    for (int i18 = 0; i18 < length4; i18++) {
                                        int i19 = iArr10[i18];
                                        int i20 = 0;
                                        while (i20 < length5) {
                                            int i21 = i18 + i20;
                                            int i22 = i20;
                                            iArr12[i21] = iArr12[i21] ^ genericGF4.multiply(i19, iArr11[i22]);
                                            i20 = i22 + 1;
                                        }
                                    }
                                    keyPair = new KeyPair(genericGF4, iArr12);
                                } else {
                                    keyPair = genericGF4.zero;
                                }
                                KeyPair addOrSubtract = keyPair.addOrSubtract(keyPair10);
                                if (keyPair7.getDegree() < keyPair8.getDegree()) {
                                    KeyPair keyPair12 = keyPair7;
                                    keyPair7 = keyPair8;
                                    keyPair8 = keyPair12;
                                    i6 = i;
                                    keyPair10 = keyPair9;
                                    i8 = i17;
                                    i7 = 0;
                                    keyPair9 = addOrSubtract;
                                } else {
                                    throw new IllegalStateException("Division algorithm failed to reduce polynomial?");
                                }
                            } else {
                                throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
                            }
                        } else {
                            throw new Exception("r_{i-1} was zero");
                        }
                    }
                    int i23 = i7;
                    int i24 = i8;
                    int coefficient = keyPair9.getCoefficient(i23);
                    if (coefficient != 0) {
                        int inverse2 = genericGF.inverse(coefficient);
                        KeyPair[] keyPairArr = {keyPair9.multiply(inverse2), keyPair8.multiply(inverse2)};
                        KeyPair keyPair13 = keyPairArr[i23];
                        KeyPair keyPair14 = keyPairArr[i24];
                        int degree2 = keyPair13.getDegree();
                        if (degree2 == i24) {
                            iArr3 = new int[]{keyPair13.getCoefficient(i24)};
                        } else {
                            int[] iArr13 = new int[degree2];
                            int i25 = i23;
                            for (int i26 = 1; i26 < genericGF.size && i25 < degree2; i26++) {
                                if (keyPair13.evaluateAt(i26) == 0) {
                                    iArr13[i25] = genericGF.inverse(i26);
                                    i25++;
                                }
                            }
                            if (i25 == degree2) {
                                iArr3 = iArr13;
                            } else {
                                throw new Exception("Error locator degree does not match number of roots");
                            }
                        }
                        int length6 = iArr3.length;
                        int[] iArr14 = new int[length6];
                        for (int i27 = i23; i27 < length6; i27++) {
                            int inverse3 = genericGF.inverse(iArr3[i27]);
                            int i28 = 1;
                            for (int i29 = i23; i29 < length6; i29++) {
                                if (i27 != i29) {
                                    int multiply2 = genericGF.multiply(iArr3[i29], inverse3);
                                    if ((multiply2 & 1) == 0) {
                                        i2 = multiply2 | 1;
                                    } else {
                                        i2 = multiply2 & (-2);
                                    }
                                    i28 = genericGF.multiply(i28, i2);
                                }
                            }
                            int multiply3 = genericGF.multiply(keyPair14.evaluateAt(inverse3), genericGF.inverse(i28));
                            iArr14[i27] = multiply3;
                            if (genericGF.generatorBase != 0) {
                                iArr14[i27] = genericGF.multiply(multiply3, inverse3);
                            }
                        }
                        for (int i30 = i23; i30 < iArr3.length; i30++) {
                            int length7 = iArr.length - 1;
                            int i31 = iArr3[i30];
                            if (i31 != 0) {
                                int i32 = length7 - genericGF.logTable[i31];
                                if (i32 >= 0) {
                                    iArr[i32] = iArr[i32] ^ iArr14[i30];
                                } else {
                                    throw new Exception("Bad error location");
                                }
                            } else {
                                throw new IllegalArgumentException();
                            }
                        }
                        return;
                    }
                    throw new Exception("sigmaTilde(0) was zero");
                }
                throw new IllegalArgumentException();
            }
            return;
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.databinding.InverseBindingListener
    public void onChange() {
        AppListItemBindingImpl appListItemBindingImpl = (AppListItemBindingImpl) this.block;
        boolean isChecked = appListItemBindingImpl.selectedCheckbox.isChecked();
        ApplicationData applicationData = appListItemBindingImpl.mItem;
        if (applicationData != null) {
            applicationData.isSelected = isChecked;
            applicationData.notifyPropertyChanged(38);
        }
    }

    public void onPreviewError() {
        synchronized (((DecoderThread) this.block).LOCK) {
            try {
                DecoderThread decoderThread = (DecoderThread) this.block;
                if (decoderThread.running) {
                    decoderThread.handler.obtainMessage(R.id.zxing_preview_failed).sendToTarget();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        switch (this.$r8$classId) {
            case 12:
                return "<" + ((String) this.block) + '>';
            default:
                return super.toString();
        }
    }

    public /* synthetic */ SafeFlow(int i, Object obj) {
        this.$r8$classId = i;
        this.block = obj;
    }

    public SafeFlow() {
        this.$r8$classId = 4;
        this.block = ModulusGF.PDF417_GF;
    }
}
