package com.google.zxing;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ResultMetadataType {
    public static final /* synthetic */ ResultMetadataType[] $VALUES;
    public static final ResultMetadataType BYTE_SEGMENTS;
    public static final ResultMetadataType ERROR_CORRECTION_LEVEL;
    public static final ResultMetadataType ISSUE_NUMBER;
    public static final ResultMetadataType ORIENTATION;
    public static final ResultMetadataType PDF417_EXTRA_METADATA;
    public static final ResultMetadataType POSSIBLE_COUNTRY;
    public static final ResultMetadataType STRUCTURED_APPEND_PARITY;
    public static final ResultMetadataType STRUCTURED_APPEND_SEQUENCE;
    public static final ResultMetadataType SUGGESTED_PRICE;
    public static final ResultMetadataType UPC_EAN_EXTENSION;

    /* JADX INFO: Fake field, exist only in values array */
    ResultMetadataType EF0;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, com.google.zxing.ResultMetadataType] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Enum, com.google.zxing.ResultMetadataType] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, com.google.zxing.ResultMetadataType] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, com.google.zxing.ResultMetadataType] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, com.google.zxing.ResultMetadataType] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, com.google.zxing.ResultMetadataType] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, com.google.zxing.ResultMetadataType] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, com.google.zxing.ResultMetadataType] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Enum, com.google.zxing.ResultMetadataType] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Enum, com.google.zxing.ResultMetadataType] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Enum, com.google.zxing.ResultMetadataType] */
    static {
        ?? r0 = new Enum("OTHER", 0);
        ?? r1 = new Enum("ORIENTATION", 1);
        ORIENTATION = r1;
        ?? r2 = new Enum("BYTE_SEGMENTS", 2);
        BYTE_SEGMENTS = r2;
        ?? r3 = new Enum("ERROR_CORRECTION_LEVEL", 3);
        ERROR_CORRECTION_LEVEL = r3;
        ?? r4 = new Enum("ISSUE_NUMBER", 4);
        ISSUE_NUMBER = r4;
        ?? r5 = new Enum("SUGGESTED_PRICE", 5);
        SUGGESTED_PRICE = r5;
        ?? r6 = new Enum("POSSIBLE_COUNTRY", 6);
        POSSIBLE_COUNTRY = r6;
        ?? r7 = new Enum("UPC_EAN_EXTENSION", 7);
        UPC_EAN_EXTENSION = r7;
        ?? r8 = new Enum("PDF417_EXTRA_METADATA", 8);
        PDF417_EXTRA_METADATA = r8;
        ?? r9 = new Enum("STRUCTURED_APPEND_SEQUENCE", 9);
        STRUCTURED_APPEND_SEQUENCE = r9;
        ?? r10 = new Enum("STRUCTURED_APPEND_PARITY", 10);
        STRUCTURED_APPEND_PARITY = r10;
        $VALUES = new ResultMetadataType[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10};
    }

    public static ResultMetadataType valueOf(String str) {
        return (ResultMetadataType) Enum.valueOf(ResultMetadataType.class, str);
    }

    public static ResultMetadataType[] values() {
        return (ResultMetadataType[]) $VALUES.clone();
    }
}
