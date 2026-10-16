package com.google.zxing.oned;

import androidx.datastore.preferences.PreferencesProto$Value;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitArray;
import java.util.EnumMap;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class UPCEANExtension5Support {
    public static final int[] CHECK_DIGIT_ENCODINGS = {24, 20, 18, 17, 12, 6, 3, 10, 9, 5};
    public final int[] decodeMiddleCounters;
    public final StringBuilder decodeRowStringBuffer;

    public UPCEANExtension5Support(int i) {
        switch (i) {
            case 1:
                this.decodeMiddleCounters = new int[4];
                this.decodeRowStringBuffer = new StringBuilder();
                return;
            default:
                this.decodeMiddleCounters = new int[4];
                this.decodeRowStringBuffer = new StringBuilder();
                return;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00b8, code lost:
    
        if (r1.equals("99991") == false) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Result decodeRow(int i, BitArray bitArray, int[] iArr) {
        String str;
        String valueOf;
        String str2;
        EnumMap enumMap;
        StringBuilder sb = this.decodeRowStringBuffer;
        sb.setLength(0);
        int[] iArr2 = this.decodeMiddleCounters;
        iArr2[0] = 0;
        iArr2[1] = 0;
        char c = 2;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int i2 = bitArray.size;
        int i3 = iArr[1];
        int i4 = 0;
        for (int i5 = 0; i5 < 5 && i3 < i2; i5++) {
            int decodeDigit = UPCEANReader.decodeDigit(bitArray, iArr2, i3, UPCEANReader.L_AND_G_PATTERNS);
            sb.append((char) ((decodeDigit % 10) + 48));
            for (int i6 : iArr2) {
                i3 += i6;
            }
            if (decodeDigit >= 10) {
                i4 |= 1 << (4 - i5);
            }
            if (i5 != 4) {
                i3 = bitArray.getNextUnset(bitArray.getNextSet(i3));
            }
        }
        if (sb.length() == 5) {
            for (int i7 = 0; i7 < 10; i7++) {
                if (i4 == CHECK_DIGIT_ENCODINGS[i7]) {
                    String sb2 = sb.toString();
                    int length = sb2.length();
                    int i8 = 0;
                    for (int i9 = length - 2; i9 >= 0; i9 -= 2) {
                        i8 += sb2.charAt(i9) - '0';
                    }
                    int i10 = i8 * 3;
                    for (int i11 = length - 1; i11 >= 0; i11 -= 2) {
                        i10 += sb2.charAt(i11) - '0';
                    }
                    if ((i10 * 3) % 10 == i7) {
                        String sb3 = sb.toString();
                        if (sb3.length() == 5) {
                            char charAt = sb3.charAt(0);
                            if (charAt != '0') {
                                if (charAt != '5') {
                                    str = "";
                                    if (charAt == '9') {
                                        switch (sb3.hashCode()) {
                                            case 54118329:
                                                if (sb3.equals("90000")) {
                                                    c = 0;
                                                    break;
                                                }
                                                c = 65535;
                                                break;
                                            case 54395376:
                                                if (sb3.equals("99990")) {
                                                    c = 1;
                                                    break;
                                                }
                                                c = 65535;
                                                break;
                                            case 54395377:
                                                break;
                                            default:
                                                c = 65535;
                                                break;
                                        }
                                        switch (c) {
                                            case 0:
                                                str2 = null;
                                                break;
                                            case 1:
                                                str2 = "Used";
                                                break;
                                            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                                                str2 = "0.00";
                                                break;
                                        }
                                        if (str2 != null) {
                                            enumMap = new EnumMap(ResultMetadataType.class);
                                            enumMap.put((EnumMap) ResultMetadataType.SUGGESTED_PRICE, (ResultMetadataType) str2);
                                            float f = i;
                                            Result result = new Result(sb3, null, new ResultPoint[]{new ResultPoint((iArr[0] + iArr[1]) / 2.0f, f), new ResultPoint(i3, f)}, BarcodeFormat.UPC_EAN_EXTENSION);
                                            if (enumMap != null) {
                                                result.putAllMetadata(enumMap);
                                            }
                                            return result;
                                        }
                                    }
                                } else {
                                    str = "$";
                                }
                            } else {
                                str = "£";
                            }
                            int parseInt = Integer.parseInt(sb3.substring(1));
                            String valueOf2 = String.valueOf(parseInt / 100);
                            int i12 = parseInt % 100;
                            if (i12 < 10) {
                                valueOf = "0".concat(String.valueOf(i12));
                            } else {
                                valueOf = String.valueOf(i12);
                            }
                            str2 = str + valueOf2 + '.' + valueOf;
                            if (str2 != null) {
                            }
                        }
                        enumMap = null;
                        float f2 = i;
                        Result result2 = new Result(sb3, null, new ResultPoint[]{new ResultPoint((iArr[0] + iArr[1]) / 2.0f, f2), new ResultPoint(i3, f2)}, BarcodeFormat.UPC_EAN_EXTENSION);
                        if (enumMap != null) {
                        }
                        return result2;
                    }
                    throw NotFoundException.INSTANCE;
                }
            }
            throw NotFoundException.INSTANCE;
        }
        throw NotFoundException.INSTANCE;
    }
}
