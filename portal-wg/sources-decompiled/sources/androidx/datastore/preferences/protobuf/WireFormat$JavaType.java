package androidx.datastore.preferences.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class WireFormat$JavaType {
    public static final /* synthetic */ WireFormat$JavaType[] $VALUES;
    public static final WireFormat$JavaType BOOLEAN;
    public static final WireFormat$JavaType BYTE_STRING;
    public static final WireFormat$JavaType DOUBLE;
    public static final WireFormat$JavaType ENUM;
    public static final WireFormat$JavaType FLOAT;
    public static final WireFormat$JavaType INT;
    public static final WireFormat$JavaType LONG;
    public static final WireFormat$JavaType MESSAGE;
    public static final WireFormat$JavaType STRING;

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.datastore.preferences.protobuf.WireFormat$JavaType, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.datastore.preferences.protobuf.WireFormat$JavaType, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.datastore.preferences.protobuf.WireFormat$JavaType, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [androidx.datastore.preferences.protobuf.WireFormat$JavaType, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v2, types: [androidx.datastore.preferences.protobuf.WireFormat$JavaType, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r5v2, types: [androidx.datastore.preferences.protobuf.WireFormat$JavaType, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r6v2, types: [androidx.datastore.preferences.protobuf.WireFormat$JavaType, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r7v3, types: [androidx.datastore.preferences.protobuf.WireFormat$JavaType, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r8v2, types: [androidx.datastore.preferences.protobuf.WireFormat$JavaType, java.lang.Enum] */
    static {
        ?? r0 = new Enum("INT", 0);
        INT = r0;
        ?? r1 = new Enum("LONG", 1);
        LONG = r1;
        ?? r2 = new Enum("FLOAT", 2);
        FLOAT = r2;
        ?? r3 = new Enum("DOUBLE", 3);
        DOUBLE = r3;
        ?? r4 = new Enum("BOOLEAN", 4);
        BOOLEAN = r4;
        ?? r5 = new Enum("STRING", 5);
        STRING = r5;
        ByteString$LiteralByteString byteString$LiteralByteString = ByteString$LiteralByteString.EMPTY;
        ?? r6 = new Enum("BYTE_STRING", 6);
        BYTE_STRING = r6;
        ?? r7 = new Enum("ENUM", 7);
        ENUM = r7;
        ?? r8 = new Enum("MESSAGE", 8);
        MESSAGE = r8;
        $VALUES = new WireFormat$JavaType[]{r0, r1, r2, r3, r4, r5, r6, r7, r8};
    }

    public static WireFormat$JavaType valueOf(String str) {
        return (WireFormat$JavaType) Enum.valueOf(WireFormat$JavaType.class, str);
    }

    public static WireFormat$JavaType[] values() {
        return (WireFormat$JavaType[]) $VALUES.clone();
    }
}
