package com.google.zxing;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class BarcodeFormat {
    public static final /* synthetic */ BarcodeFormat[] $VALUES;
    public static final BarcodeFormat AZTEC;
    public static final BarcodeFormat CODABAR;
    public static final BarcodeFormat CODE_128;
    public static final BarcodeFormat CODE_39;
    public static final BarcodeFormat CODE_93;
    public static final BarcodeFormat DATA_MATRIX;
    public static final BarcodeFormat EAN_13;
    public static final BarcodeFormat EAN_8;
    public static final BarcodeFormat ITF;
    public static final BarcodeFormat MAXICODE;
    public static final BarcodeFormat PDF_417;
    public static final BarcodeFormat QR_CODE;
    public static final BarcodeFormat RSS_14;
    public static final BarcodeFormat RSS_EXPANDED;
    public static final BarcodeFormat UPC_A;
    public static final BarcodeFormat UPC_E;
    public static final BarcodeFormat UPC_EAN_EXTENSION;

    /* JADX WARN: Type inference failed for: r0v15, types: [java.lang.Enum, com.google.zxing.BarcodeFormat] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Enum, com.google.zxing.BarcodeFormat] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Enum, com.google.zxing.BarcodeFormat] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Enum, com.google.zxing.BarcodeFormat] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Enum, com.google.zxing.BarcodeFormat] */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Enum, com.google.zxing.BarcodeFormat] */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Enum, com.google.zxing.BarcodeFormat] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Enum, com.google.zxing.BarcodeFormat] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Enum, com.google.zxing.BarcodeFormat] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Enum, com.google.zxing.BarcodeFormat] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Enum, com.google.zxing.BarcodeFormat] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Enum, com.google.zxing.BarcodeFormat] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, com.google.zxing.BarcodeFormat] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Enum, com.google.zxing.BarcodeFormat] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, com.google.zxing.BarcodeFormat] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Enum, com.google.zxing.BarcodeFormat] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Enum, com.google.zxing.BarcodeFormat] */
    static {
        ?? r1 = new Enum("AZTEC", 0);
        AZTEC = r1;
        ?? r2 = new Enum("CODABAR", 1);
        CODABAR = r2;
        ?? r3 = new Enum("CODE_39", 2);
        CODE_39 = r3;
        ?? r4 = new Enum("CODE_93", 3);
        CODE_93 = r4;
        ?? r5 = new Enum("CODE_128", 4);
        CODE_128 = r5;
        ?? r6 = new Enum("DATA_MATRIX", 5);
        DATA_MATRIX = r6;
        ?? r7 = new Enum("EAN_8", 6);
        EAN_8 = r7;
        ?? r8 = new Enum("EAN_13", 7);
        EAN_13 = r8;
        ?? r9 = new Enum("ITF", 8);
        ITF = r9;
        ?? r10 = new Enum("MAXICODE", 9);
        MAXICODE = r10;
        ?? r11 = new Enum("PDF_417", 10);
        PDF_417 = r11;
        ?? r12 = new Enum("QR_CODE", 11);
        QR_CODE = r12;
        ?? r13 = new Enum("RSS_14", 12);
        RSS_14 = r13;
        ?? r14 = new Enum("RSS_EXPANDED", 13);
        RSS_EXPANDED = r14;
        ?? r15 = new Enum("UPC_A", 14);
        UPC_A = r15;
        ?? r0 = new Enum("UPC_E", 15);
        UPC_E = r0;
        ?? r16 = new Enum("UPC_EAN_EXTENSION", 16);
        UPC_EAN_EXTENSION = r16;
        $VALUES = new BarcodeFormat[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r16};
    }

    public static BarcodeFormat valueOf(String str) {
        return (BarcodeFormat) Enum.valueOf(BarcodeFormat.class, str);
    }

    public static BarcodeFormat[] values() {
        return (BarcodeFormat[]) $VALUES.clone();
    }
}
