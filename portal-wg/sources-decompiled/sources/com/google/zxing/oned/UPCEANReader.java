package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.BitArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class UPCEANReader extends OneDReader {
    public static final int[][] L_AND_G_PATTERNS;
    public static final int[][] L_PATTERNS;
    public static final int[] START_END_PATTERN = {1, 1, 1};
    public static final int[] MIDDLE_PATTERN = {1, 1, 1, 1, 1};
    public final StringBuilder decodeRowStringBuffer = new StringBuilder(20);
    public final UPCEANExtensionSupport extensionReader = new UPCEANExtensionSupport(0);
    public final UPCEANExtensionSupport eanManSupport = new UPCEANExtensionSupport(1);

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        L_PATTERNS = iArr;
        int[][] iArr2 = new int[20];
        L_AND_G_PATTERNS = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i = 10; i < 20; i++) {
            int[] iArr3 = L_PATTERNS[i - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i2 = 0; i2 < iArr3.length; i2++) {
                iArr4[i2] = iArr3[(iArr3.length - i2) - 1];
            }
            L_AND_G_PATTERNS[i] = iArr4;
        }
    }

    public static int decodeDigit(BitArray bitArray, int[] iArr, int i, int[][] iArr2) {
        OneDReader.recordPattern(i, bitArray, iArr);
        int length = iArr2.length;
        float f = 0.48f;
        int i2 = -1;
        for (int i3 = 0; i3 < length; i3++) {
            float patternMatchVariance = OneDReader.patternMatchVariance(iArr, iArr2[i3], 0.7f);
            if (patternMatchVariance < f) {
                i2 = i3;
                f = patternMatchVariance;
            }
        }
        if (i2 >= 0) {
            return i2;
        }
        throw NotFoundException.INSTANCE;
    }

    public static int[] findGuardPattern(BitArray bitArray, int i, boolean z, int[] iArr, int[] iArr2) {
        int nextSet;
        int i2 = bitArray.size;
        if (z) {
            nextSet = bitArray.getNextUnset(i);
        } else {
            nextSet = bitArray.getNextSet(i);
        }
        int length = iArr.length;
        boolean z2 = z;
        int i3 = 0;
        int i4 = nextSet;
        while (nextSet < i2) {
            if (bitArray.get(nextSet) != z2) {
                iArr2[i3] = iArr2[i3] + 1;
            } else {
                if (i3 == length - 1) {
                    if (OneDReader.patternMatchVariance(iArr2, iArr, 0.7f) < 0.48f) {
                        return new int[]{i4, nextSet};
                    }
                    i4 += iArr2[0] + iArr2[1];
                    int i5 = i3 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i5);
                    iArr2[i5] = 0;
                    iArr2[i3] = 0;
                    i3--;
                } else {
                    i3++;
                }
                iArr2[i3] = 1;
                z2 = !z2;
            }
            nextSet++;
        }
        throw NotFoundException.INSTANCE;
    }

    public static int[] findStartGuardPattern(BitArray bitArray) {
        int[] iArr = new int[3];
        int[] iArr2 = null;
        boolean z = false;
        int i = 0;
        while (!z) {
            Arrays.fill(iArr, 0, 3, 0);
            iArr2 = findGuardPattern(bitArray, i, false, START_END_PATTERN, iArr);
            int i2 = iArr2[0];
            int i3 = iArr2[1];
            int i4 = i2 - (i3 - i2);
            if (i4 >= 0) {
                z = bitArray.isRange(i4, i2);
            }
            i = i3;
        }
        return iArr2;
    }

    public boolean checkChecksum(String str) {
        int length = str.length();
        if (length != 0) {
            int i = length - 1;
            int digit = Character.digit(str.charAt(i), 10);
            CharSequence subSequence = str.subSequence(0, i);
            int length2 = subSequence.length();
            int i2 = 0;
            for (int i3 = length2 - 1; i3 >= 0; i3 -= 2) {
                int charAt = subSequence.charAt(i3) - '0';
                if (charAt >= 0 && charAt <= 9) {
                    i2 += charAt;
                } else {
                    throw FormatException.getFormatInstance();
                }
            }
            int i4 = i2 * 3;
            for (int i5 = length2 - 2; i5 >= 0; i5 -= 2) {
                int charAt2 = subSequence.charAt(i5) - '0';
                if (charAt2 >= 0 && charAt2 <= 9) {
                    i4 += charAt2;
                } else {
                    throw FormatException.getFormatInstance();
                }
            }
            if ((1000 - i4) % 10 == digit) {
                return true;
            }
        }
        return false;
    }

    public int[] decodeEnd(BitArray bitArray, int i) {
        return findGuardPattern(bitArray, i, false, START_END_PATTERN, new int[3]);
    }

    public abstract int decodeMiddle(BitArray bitArray, int[] iArr, StringBuilder sb);

    @Override // com.google.zxing.oned.OneDReader
    public Result decodeRow(int i, BitArray bitArray, Map map) {
        return decodeRow(i, bitArray, findStartGuardPattern(bitArray), map);
    }

    public abstract BarcodeFormat getBarcodeFormat();

    public Result decodeRow(int i, BitArray bitArray, int[] iArr, Map map) {
        int i2;
        String str = null;
        ResultPointCallback resultPointCallback = map == null ? null : (ResultPointCallback) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        if (resultPointCallback != null) {
            resultPointCallback.foundPossibleResultPoint(new ResultPoint((iArr[0] + iArr[1]) / 2.0f, i));
        }
        StringBuilder sb = this.decodeRowStringBuffer;
        sb.setLength(0);
        int decodeMiddle = decodeMiddle(bitArray, iArr, sb);
        if (resultPointCallback != null) {
            resultPointCallback.foundPossibleResultPoint(new ResultPoint(decodeMiddle, i));
        }
        int[] decodeEnd = decodeEnd(bitArray, decodeMiddle);
        if (resultPointCallback != null) {
            resultPointCallback.foundPossibleResultPoint(new ResultPoint((decodeEnd[0] + decodeEnd[1]) / 2.0f, i));
        }
        int i3 = decodeEnd[1];
        int i4 = (i3 - decodeEnd[0]) + i3;
        if (i4 < bitArray.size && bitArray.isRange(i3, i4)) {
            String sb2 = sb.toString();
            if (sb2.length() >= 8) {
                if (checkChecksum(sb2)) {
                    BarcodeFormat barcodeFormat = getBarcodeFormat();
                    float f = i;
                    Result result = new Result(sb2, null, new ResultPoint[]{new ResultPoint((iArr[1] + iArr[0]) / 2.0f, f), new ResultPoint((decodeEnd[1] + decodeEnd[0]) / 2.0f, f)}, barcodeFormat);
                    try {
                        Result decodeRow = this.extensionReader.decodeRow(i, decodeEnd[1], bitArray);
                        result.putMetadata(ResultMetadataType.UPC_EAN_EXTENSION, decodeRow.text);
                        result.putAllMetadata(decodeRow.resultMetadata);
                        ResultPoint[] resultPointArr = decodeRow.resultPoints;
                        ResultPoint[] resultPointArr2 = result.resultPoints;
                        if (resultPointArr2 == null) {
                            result.resultPoints = resultPointArr;
                        } else if (resultPointArr != null && resultPointArr.length > 0) {
                            ResultPoint[] resultPointArr3 = new ResultPoint[resultPointArr2.length + resultPointArr.length];
                            System.arraycopy(resultPointArr2, 0, resultPointArr3, 0, resultPointArr2.length);
                            System.arraycopy(resultPointArr, 0, resultPointArr3, resultPointArr2.length, resultPointArr.length);
                            result.resultPoints = resultPointArr3;
                        }
                        i2 = decodeRow.text.length();
                    } catch (ReaderException unused) {
                        i2 = 0;
                    }
                    int[] iArr2 = map == null ? null : (int[]) map.get(DecodeHintType.ALLOWED_EAN_EXTENSIONS);
                    if (iArr2 != null) {
                        for (int i5 : iArr2) {
                            if (i2 != i5) {
                            }
                        }
                        throw NotFoundException.INSTANCE;
                    }
                    if (barcodeFormat == BarcodeFormat.EAN_13 || barcodeFormat == BarcodeFormat.UPC_A) {
                        UPCEANExtensionSupport uPCEANExtensionSupport = this.eanManSupport;
                        synchronized (uPCEANExtensionSupport) {
                            if (((ArrayList) uPCEANExtensionSupport.twoSupport).isEmpty()) {
                                uPCEANExtensionSupport.add(new int[]{0, 19}, "US/CA");
                                uPCEANExtensionSupport.add(new int[]{30, 39}, "US");
                                uPCEANExtensionSupport.add(new int[]{60, 139}, "US/CA");
                                uPCEANExtensionSupport.add(new int[]{300, 379}, "FR");
                                uPCEANExtensionSupport.add(new int[]{380}, "BG");
                                uPCEANExtensionSupport.add(new int[]{383}, "SI");
                                uPCEANExtensionSupport.add(new int[]{385}, "HR");
                                uPCEANExtensionSupport.add(new int[]{387}, "BA");
                                uPCEANExtensionSupport.add(new int[]{400, 440}, "DE");
                                uPCEANExtensionSupport.add(new int[]{450, 459}, "JP");
                                uPCEANExtensionSupport.add(new int[]{460, 469}, "RU");
                                uPCEANExtensionSupport.add(new int[]{471}, "TW");
                                uPCEANExtensionSupport.add(new int[]{474}, "EE");
                                uPCEANExtensionSupport.add(new int[]{475}, "LV");
                                uPCEANExtensionSupport.add(new int[]{476}, "AZ");
                                uPCEANExtensionSupport.add(new int[]{477}, "LT");
                                uPCEANExtensionSupport.add(new int[]{478}, "UZ");
                                uPCEANExtensionSupport.add(new int[]{479}, "LK");
                                uPCEANExtensionSupport.add(new int[]{480}, "PH");
                                uPCEANExtensionSupport.add(new int[]{481}, "BY");
                                uPCEANExtensionSupport.add(new int[]{482}, "UA");
                                uPCEANExtensionSupport.add(new int[]{484}, "MD");
                                uPCEANExtensionSupport.add(new int[]{485}, "AM");
                                uPCEANExtensionSupport.add(new int[]{486}, "GE");
                                uPCEANExtensionSupport.add(new int[]{487}, "KZ");
                                uPCEANExtensionSupport.add(new int[]{489}, "HK");
                                uPCEANExtensionSupport.add(new int[]{490, 499}, "JP");
                                uPCEANExtensionSupport.add(new int[]{500, 509}, "GB");
                                uPCEANExtensionSupport.add(new int[]{520}, "GR");
                                uPCEANExtensionSupport.add(new int[]{528}, "LB");
                                uPCEANExtensionSupport.add(new int[]{529}, "CY");
                                uPCEANExtensionSupport.add(new int[]{531}, "MK");
                                uPCEANExtensionSupport.add(new int[]{535}, "MT");
                                uPCEANExtensionSupport.add(new int[]{539}, "IE");
                                uPCEANExtensionSupport.add(new int[]{540, 549}, "BE/LU");
                                uPCEANExtensionSupport.add(new int[]{560}, "PT");
                                uPCEANExtensionSupport.add(new int[]{569}, "IS");
                                uPCEANExtensionSupport.add(new int[]{570, 579}, "DK");
                                uPCEANExtensionSupport.add(new int[]{590}, "PL");
                                uPCEANExtensionSupport.add(new int[]{594}, "RO");
                                uPCEANExtensionSupport.add(new int[]{599}, "HU");
                                uPCEANExtensionSupport.add(new int[]{600, 601}, "ZA");
                                uPCEANExtensionSupport.add(new int[]{603}, "GH");
                                uPCEANExtensionSupport.add(new int[]{608}, "BH");
                                uPCEANExtensionSupport.add(new int[]{609}, "MU");
                                uPCEANExtensionSupport.add(new int[]{611}, "MA");
                                uPCEANExtensionSupport.add(new int[]{613}, "DZ");
                                uPCEANExtensionSupport.add(new int[]{616}, "KE");
                                uPCEANExtensionSupport.add(new int[]{618}, "CI");
                                uPCEANExtensionSupport.add(new int[]{619}, "TN");
                                uPCEANExtensionSupport.add(new int[]{621}, "SY");
                                uPCEANExtensionSupport.add(new int[]{622}, "EG");
                                uPCEANExtensionSupport.add(new int[]{624}, "LY");
                                uPCEANExtensionSupport.add(new int[]{625}, "JO");
                                uPCEANExtensionSupport.add(new int[]{626}, "IR");
                                uPCEANExtensionSupport.add(new int[]{627}, "KW");
                                uPCEANExtensionSupport.add(new int[]{628}, "SA");
                                uPCEANExtensionSupport.add(new int[]{629}, "AE");
                                uPCEANExtensionSupport.add(new int[]{640, 649}, "FI");
                                uPCEANExtensionSupport.add(new int[]{690, 695}, "CN");
                                uPCEANExtensionSupport.add(new int[]{700, 709}, "NO");
                                uPCEANExtensionSupport.add(new int[]{729}, "IL");
                                uPCEANExtensionSupport.add(new int[]{730, 739}, "SE");
                                uPCEANExtensionSupport.add(new int[]{740}, "GT");
                                uPCEANExtensionSupport.add(new int[]{741}, "SV");
                                uPCEANExtensionSupport.add(new int[]{742}, "HN");
                                uPCEANExtensionSupport.add(new int[]{743}, "NI");
                                uPCEANExtensionSupport.add(new int[]{744}, "CR");
                                uPCEANExtensionSupport.add(new int[]{745}, "PA");
                                uPCEANExtensionSupport.add(new int[]{746}, "DO");
                                uPCEANExtensionSupport.add(new int[]{750}, "MX");
                                uPCEANExtensionSupport.add(new int[]{754, 755}, "CA");
                                uPCEANExtensionSupport.add(new int[]{759}, "VE");
                                uPCEANExtensionSupport.add(new int[]{760, 769}, "CH");
                                uPCEANExtensionSupport.add(new int[]{770}, "CO");
                                uPCEANExtensionSupport.add(new int[]{773}, "UY");
                                uPCEANExtensionSupport.add(new int[]{775}, "PE");
                                uPCEANExtensionSupport.add(new int[]{777}, "BO");
                                uPCEANExtensionSupport.add(new int[]{779}, "AR");
                                uPCEANExtensionSupport.add(new int[]{780}, "CL");
                                uPCEANExtensionSupport.add(new int[]{784}, "PY");
                                uPCEANExtensionSupport.add(new int[]{785}, "PE");
                                uPCEANExtensionSupport.add(new int[]{786}, "EC");
                                uPCEANExtensionSupport.add(new int[]{789, 790}, "BR");
                                uPCEANExtensionSupport.add(new int[]{800, 839}, "IT");
                                uPCEANExtensionSupport.add(new int[]{840, 849}, "ES");
                                uPCEANExtensionSupport.add(new int[]{850}, "CU");
                                uPCEANExtensionSupport.add(new int[]{858}, "SK");
                                uPCEANExtensionSupport.add(new int[]{859}, "CZ");
                                uPCEANExtensionSupport.add(new int[]{860}, "YU");
                                uPCEANExtensionSupport.add(new int[]{865}, "MN");
                                uPCEANExtensionSupport.add(new int[]{867}, "KP");
                                uPCEANExtensionSupport.add(new int[]{868, 869}, "TR");
                                uPCEANExtensionSupport.add(new int[]{870, 879}, "NL");
                                uPCEANExtensionSupport.add(new int[]{880}, "KR");
                                uPCEANExtensionSupport.add(new int[]{885}, "TH");
                                uPCEANExtensionSupport.add(new int[]{888}, "SG");
                                uPCEANExtensionSupport.add(new int[]{890}, "IN");
                                uPCEANExtensionSupport.add(new int[]{893}, "VN");
                                uPCEANExtensionSupport.add(new int[]{896}, "PK");
                                uPCEANExtensionSupport.add(new int[]{899}, "ID");
                                uPCEANExtensionSupport.add(new int[]{900, 919}, "AT");
                                uPCEANExtensionSupport.add(new int[]{930, 939}, "AU");
                                uPCEANExtensionSupport.add(new int[]{940, 949}, "AZ");
                                uPCEANExtensionSupport.add(new int[]{955}, "MY");
                                uPCEANExtensionSupport.add(new int[]{958}, "MO");
                            }
                        }
                        int parseInt = Integer.parseInt(sb2.substring(0, 3));
                        int size = ((ArrayList) uPCEANExtensionSupport.twoSupport).size();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size) {
                                break;
                            }
                            int[] iArr3 = (int[]) ((ArrayList) uPCEANExtensionSupport.twoSupport).get(i6);
                            int i7 = iArr3[0];
                            if (parseInt < i7) {
                                break;
                            }
                            if (iArr3.length != 1) {
                                i7 = iArr3[1];
                            }
                            if (parseInt <= i7) {
                                str = (String) ((ArrayList) uPCEANExtensionSupport.fiveSupport).get(i6);
                                break;
                            }
                            i6++;
                        }
                        if (str != null) {
                            result.putMetadata(ResultMetadataType.POSSIBLE_COUNTRY, str);
                        }
                    }
                    return result;
                }
                throw ChecksumException.getChecksumInstance();
            }
            throw FormatException.getFormatInstance();
        }
        throw NotFoundException.INSTANCE;
    }
}
