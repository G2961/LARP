package com.google.zxing.aztec;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Reader;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.aztec.detector.Detector;
import com.google.zxing.common.DecoderResult;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class AztecReader implements Reader {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0061 A[LOOP:0: B:17:0x005f->B:18:0x0061, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, com.google.zxing.aztec.decoder.Decoder] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, com.google.zxing.aztec.decoder.Decoder] */
    @Override // com.google.zxing.Reader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Result decode(BinaryBitmap binaryBitmap, Map map) {
        ResultPoint[] resultPointArr;
        NotFoundException notFoundException;
        ResultPoint[] resultPointArr2;
        FormatException formatException;
        ResultPoint[] resultPointArr3;
        List list;
        String str;
        ResultPointCallback resultPointCallback;
        AztecDetectorResult detect;
        Detector detector = new Detector(binaryBitmap.getBlackMatrix());
        DecoderResult decoderResult = null;
        try {
            detect = detector.detect(false);
            resultPointArr = detect.points;
        } catch (FormatException e) {
            e = e;
            resultPointArr = null;
        } catch (NotFoundException e2) {
            e = e2;
            resultPointArr = null;
        }
        try {
            formatException = null;
            decoderResult = new Object().decode(detect);
            resultPointArr2 = resultPointArr;
            notFoundException = null;
        } catch (FormatException e3) {
            e = e3;
            formatException = e;
            resultPointArr2 = resultPointArr;
            notFoundException = null;
            if (decoderResult == null) {
            }
            if (map != null) {
                while (r12 < r0) {
                }
            }
            String str2 = decoderResult.text;
            byte[] bArr = decoderResult.rawBytes;
            System.currentTimeMillis();
            Result result = new Result(str2, bArr, resultPointArr3, BarcodeFormat.AZTEC, 0);
            list = decoderResult.byteSegments;
            if (list != null) {
            }
            str = decoderResult.ecLevel;
            if (str != null) {
            }
            return result;
        } catch (NotFoundException e4) {
            e = e4;
            ResultPoint[] resultPointArr4 = resultPointArr;
            notFoundException = e;
            resultPointArr2 = resultPointArr4;
            formatException = null;
            if (decoderResult == null) {
            }
            if (map != null) {
            }
            String str22 = decoderResult.text;
            byte[] bArr2 = decoderResult.rawBytes;
            System.currentTimeMillis();
            Result result2 = new Result(str22, bArr2, resultPointArr3, BarcodeFormat.AZTEC, 0);
            list = decoderResult.byteSegments;
            if (list != null) {
            }
            str = decoderResult.ecLevel;
            if (str != null) {
            }
            return result2;
        }
        if (decoderResult == null) {
            try {
                AztecDetectorResult detect2 = detector.detect(true);
                ResultPoint[] resultPointArr5 = detect2.points;
                decoderResult = new Object().decode(detect2);
                resultPointArr3 = resultPointArr5;
            } catch (FormatException | NotFoundException e5) {
                if (notFoundException == null) {
                    if (formatException != null) {
                        throw formatException;
                    }
                    throw e5;
                }
                throw notFoundException;
            }
        } else {
            resultPointArr3 = resultPointArr2;
        }
        if (map != null && (resultPointCallback = (ResultPointCallback) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK)) != null) {
            for (ResultPoint resultPoint : resultPointArr3) {
                resultPointCallback.foundPossibleResultPoint(resultPoint);
            }
        }
        String str222 = decoderResult.text;
        byte[] bArr22 = decoderResult.rawBytes;
        System.currentTimeMillis();
        Result result22 = new Result(str222, bArr22, resultPointArr3, BarcodeFormat.AZTEC, 0);
        list = decoderResult.byteSegments;
        if (list != null) {
            result22.putMetadata(ResultMetadataType.BYTE_SEGMENTS, list);
        }
        str = decoderResult.ecLevel;
        if (str != null) {
            result22.putMetadata(ResultMetadataType.ERROR_CORRECTION_LEVEL, str);
        }
        return result22;
    }

    @Override // com.google.zxing.Reader
    public final void reset() {
    }
}
