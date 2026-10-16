package com.google.zxing.oned;

import androidx.datastore.preferences.PreferencesProto$Value;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.common.BitArray;
import java.util.Map;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class UPCEReader extends UPCEANReader {
    public static final int[] FIRST_DIGIT_ENCODINGS = {0, 11, 13, 14, 19, 25, 28, 21, 22, 26};
    public static final int[] MIDDLE_END_PATTERN = {1, 1, 1, 1, 1, 1};
    public static final int[][] NUMSYS_AND_CHECK_DIGIT_PATTERNS = {new int[]{56, 52, 50, 49, 44, 38, 35, 42, 41, 37}, new int[]{7, 11, 13, 14, 19, 25, 28, 21, 22, 26}};
    public final /* synthetic */ int $r8$classId;
    public final Object decodeMiddleCounters;

    public UPCEReader(int i) {
        this.$r8$classId = i;
        switch (i) {
            case 1:
                this.decodeMiddleCounters = new int[4];
                return;
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                this.decodeMiddleCounters = new int[4];
                return;
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                this.decodeMiddleCounters = new UPCEReader(1);
                return;
            default:
                this.decodeMiddleCounters = new int[4];
                return;
        }
    }

    public static Result maybeReturnResult(Result result) {
        String str = result.text;
        if (str.charAt(0) == '0') {
            Result result2 = new Result(str.substring(1), null, result.resultPoints, BarcodeFormat.UPC_A);
            Map map = result.resultMetadata;
            if (map != null) {
                result2.putAllMetadata(map);
            }
            return result2;
        }
        throw FormatException.getFormatInstance();
    }

    @Override // com.google.zxing.oned.UPCEANReader
    public boolean checkChecksum(String str) {
        switch (this.$r8$classId) {
            case 0:
                char[] cArr = new char[6];
                str.getChars(1, 7, cArr, 0);
                StringBuilder sb = new StringBuilder(12);
                sb.append(str.charAt(0));
                char c = cArr[5];
                switch (c) {
                    case '0':
                    case '1':
                    case '2':
                        sb.append(cArr, 0, 2);
                        sb.append(c);
                        sb.append("0000");
                        sb.append(cArr, 2, 3);
                        break;
                    case '3':
                        sb.append(cArr, 0, 3);
                        sb.append("00000");
                        sb.append(cArr, 3, 2);
                        break;
                    case '4':
                        sb.append(cArr, 0, 4);
                        sb.append("00000");
                        sb.append(cArr[4]);
                        break;
                    default:
                        sb.append(cArr, 0, 5);
                        sb.append("0000");
                        sb.append(c);
                        break;
                }
                if (str.length() >= 8) {
                    sb.append(str.charAt(7));
                }
                return super.checkChecksum(sb.toString());
            default:
                return super.checkChecksum(str);
        }
    }

    @Override // com.google.zxing.oned.OneDReader, com.google.zxing.Reader
    public Result decode(BinaryBitmap binaryBitmap, Map map) {
        switch (this.$r8$classId) {
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                return maybeReturnResult(((UPCEReader) this.decodeMiddleCounters).decode(binaryBitmap, map));
            default:
                return super.decode(binaryBitmap, map);
        }
    }

    @Override // com.google.zxing.oned.UPCEANReader
    public int[] decodeEnd(BitArray bitArray, int i) {
        switch (this.$r8$classId) {
            case 0:
                return UPCEANReader.findGuardPattern(bitArray, i, true, MIDDLE_END_PATTERN, new int[6]);
            default:
                return super.decodeEnd(bitArray, i);
        }
    }

    @Override // com.google.zxing.oned.UPCEANReader
    public final int decodeMiddle(BitArray bitArray, int[] iArr, StringBuilder sb) {
        int[][] iArr2;
        switch (this.$r8$classId) {
            case 0:
                int[] iArr3 = (int[]) this.decodeMiddleCounters;
                iArr3[0] = 0;
                iArr3[1] = 0;
                iArr3[2] = 0;
                iArr3[3] = 0;
                int i = bitArray.size;
                int i2 = iArr[1];
                int i3 = 0;
                for (int i4 = 0; i4 < 6 && i2 < i; i4++) {
                    int decodeDigit = UPCEANReader.decodeDigit(bitArray, iArr3, i2, UPCEANReader.L_AND_G_PATTERNS);
                    sb.append((char) ((decodeDigit % 10) + 48));
                    for (int i5 : iArr3) {
                        i2 += i5;
                    }
                    if (decodeDigit >= 10) {
                        i3 |= 1 << (5 - i4);
                    }
                }
                for (int i6 = 0; i6 <= 1; i6++) {
                    for (int i7 = 0; i7 < 10; i7++) {
                        if (i3 == NUMSYS_AND_CHECK_DIGIT_PATTERNS[i6][i7]) {
                            sb.insert(0, (char) (i6 + 48));
                            sb.append((char) (i7 + 48));
                            return i2;
                        }
                    }
                }
                throw NotFoundException.INSTANCE;
            case 1:
                int[] iArr4 = (int[]) this.decodeMiddleCounters;
                iArr4[0] = 0;
                iArr4[1] = 0;
                iArr4[2] = 0;
                iArr4[3] = 0;
                int i8 = bitArray.size;
                int i9 = iArr[1];
                int i10 = 0;
                for (int i11 = 0; i11 < 6 && i9 < i8; i11++) {
                    int decodeDigit2 = UPCEANReader.decodeDigit(bitArray, iArr4, i9, UPCEANReader.L_AND_G_PATTERNS);
                    sb.append((char) ((decodeDigit2 % 10) + 48));
                    for (int i12 : iArr4) {
                        i9 += i12;
                    }
                    if (decodeDigit2 >= 10) {
                        i10 |= 1 << (5 - i11);
                    }
                }
                for (int i13 = 0; i13 < 10; i13++) {
                    if (i10 == FIRST_DIGIT_ENCODINGS[i13]) {
                        sb.insert(0, (char) (i13 + 48));
                        int i14 = UPCEANReader.findGuardPattern(bitArray, i9, true, UPCEANReader.MIDDLE_PATTERN, new int[5])[1];
                        for (int i15 = 0; i15 < 6 && i14 < i8; i15++) {
                            sb.append((char) (UPCEANReader.decodeDigit(bitArray, iArr4, i14, UPCEANReader.L_PATTERNS) + 48));
                            for (int i16 : iArr4) {
                                i14 += i16;
                            }
                        }
                        return i14;
                    }
                }
                throw NotFoundException.INSTANCE;
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                int[] iArr5 = (int[]) this.decodeMiddleCounters;
                iArr5[0] = 0;
                iArr5[1] = 0;
                iArr5[2] = 0;
                iArr5[3] = 0;
                int i17 = bitArray.size;
                int i18 = iArr[1];
                int i19 = 0;
                while (true) {
                    iArr2 = UPCEANReader.L_PATTERNS;
                    if (i19 < 4 && i18 < i17) {
                        sb.append((char) (UPCEANReader.decodeDigit(bitArray, iArr5, i18, iArr2) + 48));
                        for (int i20 : iArr5) {
                            i18 += i20;
                        }
                        i19++;
                    }
                }
                int i21 = UPCEANReader.findGuardPattern(bitArray, i18, true, UPCEANReader.MIDDLE_PATTERN, new int[5])[1];
                for (int i22 = 0; i22 < 4 && i21 < i17; i22++) {
                    sb.append((char) (UPCEANReader.decodeDigit(bitArray, iArr5, i21, iArr2) + 48));
                    for (int i23 : iArr5) {
                        i21 += i23;
                    }
                }
                return i21;
            default:
                return ((UPCEReader) this.decodeMiddleCounters).decodeMiddle(bitArray, iArr, sb);
        }
    }

    @Override // com.google.zxing.oned.UPCEANReader
    public Result decodeRow(int i, BitArray bitArray, int[] iArr, Map map) {
        switch (this.$r8$classId) {
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                return maybeReturnResult(((UPCEReader) this.decodeMiddleCounters).decodeRow(i, bitArray, iArr, map));
            default:
                return super.decodeRow(i, bitArray, iArr, map);
        }
    }

    @Override // com.google.zxing.oned.UPCEANReader
    public final BarcodeFormat getBarcodeFormat() {
        switch (this.$r8$classId) {
            case 0:
                return BarcodeFormat.UPC_E;
            case 1:
                return BarcodeFormat.EAN_13;
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                return BarcodeFormat.EAN_8;
            default:
                return BarcodeFormat.UPC_A;
        }
    }

    @Override // com.google.zxing.oned.UPCEANReader, com.google.zxing.oned.OneDReader
    public Result decodeRow(int i, BitArray bitArray, Map map) {
        switch (this.$r8$classId) {
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                return maybeReturnResult(((UPCEReader) this.decodeMiddleCounters).decodeRow(i, bitArray, map));
            default:
                return super.decodeRow(i, bitArray, map);
        }
    }
}
