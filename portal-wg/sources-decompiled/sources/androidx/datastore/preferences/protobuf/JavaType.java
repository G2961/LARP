package androidx.datastore.preferences.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class JavaType {
    public static final /* synthetic */ JavaType[] $VALUES;
    public static final JavaType BOOLEAN;
    public static final JavaType BYTE_STRING;
    public static final JavaType DOUBLE;
    public static final JavaType ENUM;
    public static final JavaType FLOAT;
    public static final JavaType INT;
    public static final JavaType LONG;
    public static final JavaType MESSAGE;
    public static final JavaType STRING;
    public static final JavaType VOID;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, androidx.datastore.preferences.protobuf.JavaType] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, androidx.datastore.preferences.protobuf.JavaType] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, androidx.datastore.preferences.protobuf.JavaType] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, androidx.datastore.preferences.protobuf.JavaType] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, androidx.datastore.preferences.protobuf.JavaType] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, androidx.datastore.preferences.protobuf.JavaType] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, androidx.datastore.preferences.protobuf.JavaType] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Enum, androidx.datastore.preferences.protobuf.JavaType] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Enum, androidx.datastore.preferences.protobuf.JavaType] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Enum, androidx.datastore.preferences.protobuf.JavaType] */
    static {
        ?? r0 = new Enum("VOID", 0);
        VOID = r0;
        ?? r1 = new Enum("INT", 1);
        INT = r1;
        ?? r2 = new Enum("LONG", 2);
        LONG = r2;
        ?? r3 = new Enum("FLOAT", 3);
        FLOAT = r3;
        ?? r4 = new Enum("DOUBLE", 4);
        DOUBLE = r4;
        ?? r5 = new Enum("BOOLEAN", 5);
        BOOLEAN = r5;
        ?? r6 = new Enum("STRING", 6);
        STRING = r6;
        ByteString$LiteralByteString byteString$LiteralByteString = ByteString$LiteralByteString.EMPTY;
        ?? r7 = new Enum("BYTE_STRING", 7);
        BYTE_STRING = r7;
        ?? r8 = new Enum("ENUM", 8);
        ENUM = r8;
        ?? r9 = new Enum("MESSAGE", 9);
        MESSAGE = r9;
        $VALUES = new JavaType[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9};
    }

    public static JavaType valueOf(String str) {
        return (JavaType) Enum.valueOf(JavaType.class, str);
    }

    public static JavaType[] values() {
        return (JavaType[]) $VALUES.clone();
    }
}
