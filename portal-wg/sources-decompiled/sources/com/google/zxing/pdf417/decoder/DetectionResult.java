package com.google.zxing.pdf417.decoder;

import android.os.Handler;
import android.os.HandlerThread;
import com.google.zxing.ResultPoint;
import com.portal.wg.lite.crypto.KeyPair;
import java.util.Formatter;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class DetectionResult {
    public static DetectionResult instance;
    public final /* synthetic */ int $r8$classId;
    public int barcodeColumnCount;
    public Object barcodeMetadata;
    public Object boundingBox;
    public Object detectionResultColumns;

    public /* synthetic */ DetectionResult(int i) {
        this.$r8$classId = i;
    }

    public void adjustIndicatorColumnRowNumbers(KeyPair keyPair) {
        ResultPoint resultPoint;
        ResultPoint resultPoint2;
        boolean z;
        if (keyPair != null) {
            DetectionResultRowIndicatorColumn detectionResultRowIndicatorColumn = (DetectionResultRowIndicatorColumn) keyPair;
            Codeword codeword = (Codeword) this.barcodeMetadata;
            Codeword[] codewordArr = (Codeword[]) detectionResultRowIndicatorColumn.publicKey;
            for (Codeword codeword2 : codewordArr) {
                if (codeword2 != null) {
                    codeword2.setRowNumberAsRowIndicatorColumn();
                }
            }
            detectionResultRowIndicatorColumn.removeIncorrectCodewords(codewordArr, codeword);
            BoundingBox boundingBox = (BoundingBox) detectionResultRowIndicatorColumn.privateKey;
            boolean z2 = detectionResultRowIndicatorColumn.isLeft;
            if (z2) {
                resultPoint = boundingBox.topLeft;
            } else {
                resultPoint = boundingBox.topRight;
            }
            if (z2) {
                resultPoint2 = boundingBox.bottomLeft;
            } else {
                resultPoint2 = boundingBox.bottomRight;
            }
            int imageRowToCodewordIndex = detectionResultRowIndicatorColumn.imageRowToCodewordIndex((int) resultPoint2.y);
            int i = -1;
            int i2 = 1;
            int i3 = 0;
            for (int imageRowToCodewordIndex2 = detectionResultRowIndicatorColumn.imageRowToCodewordIndex((int) resultPoint.y); imageRowToCodewordIndex2 < imageRowToCodewordIndex; imageRowToCodewordIndex2++) {
                Codeword codeword3 = codewordArr[imageRowToCodewordIndex2];
                if (codeword3 != null) {
                    int i4 = codeword3.rowNumber;
                    int i5 = i4 - i;
                    if (i5 == 0) {
                        i3++;
                    } else {
                        if (i5 == 1) {
                            i2 = Math.max(i2, i3);
                            i = codeword3.rowNumber;
                        } else if (i5 >= 0 && i4 < codeword.rowNumber && i5 <= imageRowToCodewordIndex2) {
                            if (i2 > 2) {
                                i5 *= i2 - 2;
                            }
                            if (i5 >= imageRowToCodewordIndex2) {
                                z = true;
                            } else {
                                z = false;
                            }
                            for (int i6 = 1; i6 <= i5 && !z; i6++) {
                                if (codewordArr[imageRowToCodewordIndex2 - i6] != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                            }
                            if (z) {
                                codewordArr[imageRowToCodewordIndex2] = null;
                            } else {
                                i = codeword3.rowNumber;
                            }
                        } else {
                            codewordArr[imageRowToCodewordIndex2] = null;
                        }
                        i3 = 1;
                    }
                }
            }
        }
    }

    public void checkRunning() {
        synchronized (this.boundingBox) {
            try {
                if (((Handler) this.barcodeMetadata) == null) {
                    if (this.barcodeColumnCount > 0) {
                        HandlerThread handlerThread = new HandlerThread("CameraThread");
                        this.detectionResultColumns = handlerThread;
                        handlerThread.start();
                        this.barcodeMetadata = new Handler(((HandlerThread) this.detectionResultColumns).getLooper());
                    } else {
                        throw new IllegalStateException("CameraThread is not open");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void enqueue(Runnable runnable) {
        synchronized (this.boundingBox) {
            checkRunning();
            ((Handler) this.barcodeMetadata).post(runnable);
        }
    }

    public String toString() {
        switch (this.$r8$classId) {
            case 0:
                int i = this.barcodeColumnCount;
                KeyPair[] keyPairArr = (KeyPair[]) this.detectionResultColumns;
                KeyPair keyPair = keyPairArr[0];
                if (keyPair == null) {
                    keyPair = keyPairArr[i + 1];
                }
                Formatter formatter = new Formatter();
                for (int i2 = 0; i2 < ((Codeword[]) keyPair.publicKey).length; i2++) {
                    try {
                        formatter.format("CW %3d:", Integer.valueOf(i2));
                        for (int i3 = 0; i3 < i + 2; i3++) {
                            KeyPair keyPair2 = keyPairArr[i3];
                            if (keyPair2 == null) {
                                formatter.format("    |   ", new Object[0]);
                            } else {
                                Codeword codeword = ((Codeword[]) keyPair2.publicKey)[i2];
                                if (codeword == null) {
                                    formatter.format("    |   ", new Object[0]);
                                } else {
                                    formatter.format(" %3d|%3d", Integer.valueOf(codeword.rowNumber), Integer.valueOf(codeword.value));
                                }
                            }
                        }
                        formatter.format("%n", new Object[0]);
                    } finally {
                    }
                }
                String formatter2 = formatter.toString();
                formatter.close();
                return formatter2;
            default:
                return super.toString();
        }
    }

    public DetectionResult() {
        this.$r8$classId = 3;
        this.barcodeColumnCount = 0;
        this.boundingBox = new Object();
    }

    public DetectionResult(Codeword codeword, BoundingBox boundingBox) {
        this.$r8$classId = 0;
        this.barcodeMetadata = codeword;
        int i = codeword.startX;
        this.barcodeColumnCount = i;
        this.boundingBox = boundingBox;
        this.detectionResultColumns = new KeyPair[i + 2];
    }
}
