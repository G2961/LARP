package androidx.datastore.preferences.protobuf;

import androidx.collection.CircularArray;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.datastore.preferences.protobuf.MapEntryLite;
import androidx.datastore.preferences.protobuf.UnsafeUtil;
import androidx.datastore.preferences.protobuf.WireFormat$FieldType;
import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class MessageSchema implements Schema {
    public static final int[] EMPTY_INT_ARRAY = new int[0];
    public static final Unsafe UNSAFE = UnsafeUtil.getUnsafe();
    public final int[] buffer;
    public final int checkInitializedCount;
    public final AbstractMessageLite defaultInstance;
    public final int[] intArray;
    public final ListFieldSchema listFieldSchema;
    public final boolean lite;
    public final MapFieldSchemaLite mapFieldSchema;
    public final int maxFieldNumber;
    public final int minFieldNumber;
    public final NewInstanceSchemaLite newInstanceSchema;
    public final Object[] objects;
    public final boolean proto3;
    public final int repeatedFieldOffsetStart;
    public final UnknownFieldSetLiteSchema unknownFieldSchema;

    public MessageSchema(int[] iArr, Object[] objArr, int i, int i2, AbstractMessageLite abstractMessageLite, boolean z, int[] iArr2, int i3, int i4, NewInstanceSchemaLite newInstanceSchemaLite, ListFieldSchema listFieldSchema, UnknownFieldSetLiteSchema unknownFieldSetLiteSchema, ExtensionSchemaLite extensionSchemaLite, MapFieldSchemaLite mapFieldSchemaLite) {
        this.buffer = iArr;
        this.objects = objArr;
        this.minFieldNumber = i;
        this.maxFieldNumber = i2;
        this.lite = abstractMessageLite instanceof GeneratedMessageLite;
        this.proto3 = z;
        this.intArray = iArr2;
        this.checkInitializedCount = i3;
        this.repeatedFieldOffsetStart = i4;
        this.newInstanceSchema = newInstanceSchemaLite;
        this.listFieldSchema = listFieldSchema;
        this.unknownFieldSchema = unknownFieldSetLiteSchema;
        this.defaultInstance = abstractMessageLite;
        this.mapFieldSchema = mapFieldSchemaLite;
    }

    public static List listAt(long j, Object obj) {
        return (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(j, obj);
    }

    public static MessageSchema newSchema(RawMessageInfo rawMessageInfo, NewInstanceSchemaLite newInstanceSchemaLite, ListFieldSchema listFieldSchema, UnknownFieldSetLiteSchema unknownFieldSetLiteSchema, ExtensionSchemaLite extensionSchemaLite, MapFieldSchemaLite mapFieldSchemaLite) {
        if (rawMessageInfo instanceof RawMessageInfo) {
            return newSchemaForRawMessageInfo(rawMessageInfo, newInstanceSchemaLite, listFieldSchema, unknownFieldSetLiteSchema, extensionSchemaLite, mapFieldSchemaLite);
        }
        rawMessageInfo.getClass();
        throw new ClassCastException();
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0287  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static MessageSchema newSchemaForRawMessageInfo(RawMessageInfo rawMessageInfo, NewInstanceSchemaLite newInstanceSchemaLite, ListFieldSchema listFieldSchema, UnknownFieldSetLiteSchema unknownFieldSetLiteSchema, ExtensionSchemaLite extensionSchemaLite, MapFieldSchemaLite mapFieldSchemaLite) {
        int i;
        int charAt;
        int charAt2;
        int i2;
        int i3;
        int[] iArr;
        int i4;
        int i5;
        int i6;
        int i7;
        char charAt3;
        int i8;
        char charAt4;
        int i9;
        char charAt5;
        int i10;
        char charAt6;
        int i11;
        char charAt7;
        int i12;
        char charAt8;
        int i13;
        char charAt9;
        int i14;
        char charAt10;
        int[] iArr2;
        int i15;
        int i16;
        int i17;
        boolean z;
        int i18;
        int objectFieldOffset;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        Field reflectField;
        char charAt11;
        int i24;
        int i25;
        Object obj;
        Field reflectField2;
        Object obj2;
        Field reflectField3;
        int i26;
        char charAt12;
        int i27;
        char charAt13;
        int i28;
        int i29;
        char charAt14;
        int i30;
        char charAt15;
        char charAt16;
        int i31 = 0;
        boolean z2 = (rawMessageInfo.flags & 1) != 1;
        String str = rawMessageInfo.info;
        int length = str.length();
        int charAt17 = str.charAt(0);
        if (charAt17 >= 55296) {
            int i32 = charAt17 & 8191;
            int i33 = 1;
            int i34 = 13;
            while (true) {
                i = i33 + 1;
                charAt16 = str.charAt(i33);
                if (charAt16 < 55296) {
                    break;
                }
                i32 |= (charAt16 & 8191) << i34;
                i34 += 13;
                i33 = i;
            }
            charAt17 = i32 | (charAt16 << i34);
        } else {
            i = 1;
        }
        int i35 = i + 1;
        int charAt18 = str.charAt(i);
        if (charAt18 >= 55296) {
            int i36 = charAt18 & 8191;
            int i37 = 13;
            while (true) {
                i30 = i35 + 1;
                charAt15 = str.charAt(i35);
                if (charAt15 < 55296) {
                    break;
                }
                i36 |= (charAt15 & 8191) << i37;
                i37 += 13;
                i35 = i30;
            }
            charAt18 = i36 | (charAt15 << i37);
            i35 = i30;
        }
        if (charAt18 == 0) {
            i4 = 0;
            i6 = 0;
            charAt = 0;
            charAt2 = 0;
            i3 = 0;
            iArr = EMPTY_INT_ARRAY;
            i5 = 0;
        } else {
            int i38 = i35 + 1;
            int charAt19 = str.charAt(i35);
            if (charAt19 >= 55296) {
                int i39 = charAt19 & 8191;
                int i40 = 13;
                while (true) {
                    i14 = i38 + 1;
                    charAt10 = str.charAt(i38);
                    if (charAt10 < 55296) {
                        break;
                    }
                    i39 |= (charAt10 & 8191) << i40;
                    i40 += 13;
                    i38 = i14;
                }
                charAt19 = i39 | (charAt10 << i40);
                i38 = i14;
            }
            int i41 = i38 + 1;
            int charAt20 = str.charAt(i38);
            if (charAt20 >= 55296) {
                int i42 = charAt20 & 8191;
                int i43 = 13;
                while (true) {
                    i13 = i41 + 1;
                    charAt9 = str.charAt(i41);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i42 |= (charAt9 & 8191) << i43;
                    i43 += 13;
                    i41 = i13;
                }
                charAt20 = i42 | (charAt9 << i43);
                i41 = i13;
            }
            int i44 = i41 + 1;
            int charAt21 = str.charAt(i41);
            if (charAt21 >= 55296) {
                int i45 = charAt21 & 8191;
                int i46 = 13;
                while (true) {
                    i12 = i44 + 1;
                    charAt8 = str.charAt(i44);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i45 |= (charAt8 & 8191) << i46;
                    i46 += 13;
                    i44 = i12;
                }
                charAt21 = i45 | (charAt8 << i46);
                i44 = i12;
            }
            int i47 = i44 + 1;
            int charAt22 = str.charAt(i44);
            if (charAt22 >= 55296) {
                int i48 = charAt22 & 8191;
                int i49 = 13;
                while (true) {
                    i11 = i47 + 1;
                    charAt7 = str.charAt(i47);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i48 |= (charAt7 & 8191) << i49;
                    i49 += 13;
                    i47 = i11;
                }
                charAt22 = i48 | (charAt7 << i49);
                i47 = i11;
            }
            int i50 = i47 + 1;
            charAt = str.charAt(i47);
            if (charAt >= 55296) {
                int i51 = charAt & 8191;
                int i52 = 13;
                while (true) {
                    i10 = i50 + 1;
                    charAt6 = str.charAt(i50);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i51 |= (charAt6 & 8191) << i52;
                    i52 += 13;
                    i50 = i10;
                }
                charAt = i51 | (charAt6 << i52);
                i50 = i10;
            }
            int i53 = i50 + 1;
            charAt2 = str.charAt(i50);
            if (charAt2 >= 55296) {
                int i54 = charAt2 & 8191;
                int i55 = 13;
                while (true) {
                    i9 = i53 + 1;
                    charAt5 = str.charAt(i53);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i54 |= (charAt5 & 8191) << i55;
                    i55 += 13;
                    i53 = i9;
                }
                charAt2 = i54 | (charAt5 << i55);
                i53 = i9;
            }
            int i56 = i53 + 1;
            int charAt23 = str.charAt(i53);
            if (charAt23 >= 55296) {
                int i57 = charAt23 & 8191;
                int i58 = i56;
                int i59 = 13;
                while (true) {
                    i8 = i58 + 1;
                    charAt4 = str.charAt(i58);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i57 |= (charAt4 & 8191) << i59;
                    i59 += 13;
                    i58 = i8;
                }
                charAt23 = i57 | (charAt4 << i59);
                i2 = i8;
            } else {
                i2 = i56;
            }
            int i60 = i2 + 1;
            int charAt24 = str.charAt(i2);
            if (charAt24 >= 55296) {
                int i61 = charAt24 & 8191;
                int i62 = i60;
                int i63 = 13;
                while (true) {
                    i7 = i62 + 1;
                    charAt3 = str.charAt(i62);
                    if (charAt3 < 55296) {
                        break;
                    }
                    i61 |= (charAt3 & 8191) << i63;
                    i63 += 13;
                    i62 = i7;
                }
                charAt24 = i61 | (charAt3 << i63);
                i60 = i7;
            }
            int[] iArr3 = new int[charAt24 + charAt2 + charAt23];
            i3 = (charAt19 * 2) + charAt20;
            int i64 = charAt21;
            iArr = iArr3;
            i4 = i64;
            i5 = charAt22;
            i6 = charAt24;
            i31 = charAt19;
            i35 = i60;
        }
        Unsafe unsafe = UNSAFE;
        Object[] objArr = rawMessageInfo.objects;
        int i65 = i31;
        Class<?> cls = rawMessageInfo.defaultInstance.getClass();
        int i66 = charAt17;
        int[] iArr4 = new int[charAt * 3];
        Object[] objArr2 = new Object[charAt * 2];
        int i67 = charAt2 + i6;
        int i68 = i6;
        int i69 = i67;
        int i70 = 0;
        int i71 = 0;
        while (i35 < length) {
            int i72 = i35 + 1;
            int charAt25 = str.charAt(i35);
            int i73 = length;
            if (charAt25 >= 55296) {
                int i74 = charAt25 & 8191;
                int i75 = i72;
                int i76 = 13;
                while (true) {
                    i29 = i75 + 1;
                    charAt14 = str.charAt(i75);
                    iArr2 = iArr4;
                    if (charAt14 < 55296) {
                        break;
                    }
                    i74 |= (charAt14 & 8191) << i76;
                    i76 += 13;
                    i75 = i29;
                    iArr4 = iArr2;
                }
                charAt25 = i74 | (charAt14 << i76);
                i15 = i29;
            } else {
                iArr2 = iArr4;
                i15 = i72;
            }
            int i77 = i15 + 1;
            int charAt26 = str.charAt(i15);
            if (charAt26 >= 55296) {
                int i78 = charAt26 & 8191;
                int i79 = i77;
                int i80 = 13;
                while (true) {
                    i27 = i79 + 1;
                    charAt13 = str.charAt(i79);
                    i28 = i78;
                    if (charAt13 < 55296) {
                        break;
                    }
                    i78 = i28 | ((charAt13 & 8191) << i80);
                    i80 += 13;
                    i79 = i27;
                }
                charAt26 = i28 | (charAt13 << i80);
                i16 = i27;
            } else {
                i16 = i77;
            }
            int i81 = i4;
            int i82 = charAt26 & 255;
            Object[] objArr3 = objArr;
            if ((charAt26 & 1024) != 0) {
                iArr[i70] = i71;
                i70++;
            }
            int i83 = charAt25;
            if (i82 >= 51) {
                int i84 = i16 + 1;
                int charAt27 = str.charAt(i16);
                char c = 55296;
                if (charAt27 >= 55296) {
                    int i85 = charAt27 & 8191;
                    int i86 = 13;
                    while (true) {
                        i26 = i84 + 1;
                        charAt12 = str.charAt(i84);
                        if (charAt12 < c) {
                            break;
                        }
                        i85 |= (charAt12 & 8191) << i86;
                        i86 += 13;
                        i84 = i26;
                        c = 55296;
                    }
                    charAt27 = i85 | (charAt12 << i86);
                    i84 = i26;
                }
                int i87 = i82 - 51;
                int i88 = charAt27;
                if (i87 == 9 || i87 == 17) {
                    i25 = i3 + 1;
                    objArr2[((i71 / 3) * 2) + 1] = objArr3[i3];
                } else {
                    if (i87 == 12 && (i66 & 1) == 1) {
                        i25 = i3 + 1;
                        objArr2[((i71 / 3) * 2) + 1] = objArr3[i3];
                    }
                    int i89 = i88 * 2;
                    obj = objArr3[i89];
                    if (!(obj instanceof Field)) {
                        reflectField2 = (Field) obj;
                    } else {
                        reflectField2 = reflectField(cls, (String) obj);
                        objArr3[i89] = reflectField2;
                    }
                    int i90 = i84;
                    int objectFieldOffset2 = (int) unsafe.objectFieldOffset(reflectField2);
                    int i91 = i89 + 1;
                    obj2 = objArr3[i91];
                    if (!(obj2 instanceof Field)) {
                        reflectField3 = (Field) obj2;
                    } else {
                        reflectField3 = reflectField(cls, (String) obj2);
                        objArr3[i91] = reflectField3;
                    }
                    int i92 = i3;
                    z = z2;
                    i22 = i92;
                    i35 = i90;
                    i23 = objectFieldOffset2;
                    i17 = i5;
                    i21 = (int) unsafe.objectFieldOffset(reflectField3);
                    i20 = 0;
                }
                i3 = i25;
                int i892 = i88 * 2;
                obj = objArr3[i892];
                if (!(obj instanceof Field)) {
                }
                int i902 = i84;
                int objectFieldOffset22 = (int) unsafe.objectFieldOffset(reflectField2);
                int i912 = i892 + 1;
                obj2 = objArr3[i912];
                if (!(obj2 instanceof Field)) {
                }
                int i922 = i3;
                z = z2;
                i22 = i922;
                i35 = i902;
                i23 = objectFieldOffset22;
                i17 = i5;
                i21 = (int) unsafe.objectFieldOffset(reflectField3);
                i20 = 0;
            } else {
                int i93 = i3 + 1;
                Field reflectField4 = reflectField(cls, (String) objArr3[i3]);
                if (i82 == 9 || i82 == 17) {
                    i17 = i5;
                    objArr2[((i71 / 3) * 2) + 1] = reflectField4.getType();
                } else {
                    if (i82 == 27 || i82 == 49) {
                        i17 = i5;
                        i24 = i3 + 2;
                        objArr2[((i71 / 3) * 2) + 1] = objArr3[i93];
                    } else if (i82 == 12 || i82 == 30 || i82 == 44) {
                        i17 = i5;
                        if ((i66 & 1) == 1) {
                            i24 = i3 + 2;
                            objArr2[((i71 / 3) * 2) + 1] = objArr3[i93];
                        }
                    } else if (i82 == 50) {
                        int i94 = i68 + 1;
                        iArr[i68] = i71;
                        int i95 = (i71 / 3) * 2;
                        int i96 = i3 + 2;
                        objArr2[i95] = objArr3[i93];
                        if ((charAt26 & 2048) != 0) {
                            i18 = i3 + 3;
                            objArr2[i95 + 1] = objArr3[i96];
                            i17 = i5;
                            z = z2;
                            i68 = i94;
                        } else {
                            z = z2;
                            i18 = i96;
                            i68 = i94;
                            i17 = i5;
                        }
                        objectFieldOffset = (int) unsafe.objectFieldOffset(reflectField4);
                        if ((i66 & 1) == 1 || i82 > 17) {
                            i19 = i16;
                            i20 = 0;
                            i21 = 0;
                        } else {
                            int i97 = i16 + 1;
                            int charAt28 = str.charAt(i16);
                            if (charAt28 >= 55296) {
                                int i98 = charAt28 & 8191;
                                int i99 = 13;
                                while (true) {
                                    i19 = i97 + 1;
                                    charAt11 = str.charAt(i97);
                                    if (charAt11 < 55296) {
                                        break;
                                    }
                                    i98 |= (charAt11 & 8191) << i99;
                                    i99 += 13;
                                    i97 = i19;
                                }
                                charAt28 = i98 | (charAt11 << i99);
                            } else {
                                i19 = i97;
                            }
                            int i100 = (charAt28 / 32) + (i65 * 2);
                            Object obj3 = objArr3[i100];
                            if (obj3 instanceof Field) {
                                reflectField = (Field) obj3;
                            } else {
                                reflectField = reflectField(cls, (String) obj3);
                                objArr3[i100] = reflectField;
                            }
                            i21 = (int) unsafe.objectFieldOffset(reflectField);
                            i20 = charAt28 % 32;
                        }
                        if (i82 >= 18 && i82 <= 49) {
                            iArr[i69] = objectFieldOffset;
                            i69++;
                        }
                        i22 = i18;
                        i23 = objectFieldOffset;
                        i35 = i19;
                    } else {
                        i17 = i5;
                    }
                    i18 = i24;
                    z = z2;
                    objectFieldOffset = (int) unsafe.objectFieldOffset(reflectField4);
                    if ((i66 & 1) == 1) {
                    }
                    i19 = i16;
                    i20 = 0;
                    i21 = 0;
                    if (i82 >= 18) {
                        iArr[i69] = objectFieldOffset;
                        i69++;
                    }
                    i22 = i18;
                    i23 = objectFieldOffset;
                    i35 = i19;
                }
                z = z2;
                i18 = i93;
                objectFieldOffset = (int) unsafe.objectFieldOffset(reflectField4);
                if ((i66 & 1) == 1) {
                }
                i19 = i16;
                i20 = 0;
                i21 = 0;
                if (i82 >= 18) {
                }
                i22 = i18;
                i23 = objectFieldOffset;
                i35 = i19;
            }
            int i101 = i71 + 1;
            iArr2[i71] = i83;
            int i102 = i71 + 2;
            String str2 = str;
            iArr2[i101] = ((charAt26 & 512) != 0 ? 536870912 : 0) | ((charAt26 & 256) != 0 ? 268435456 : 0) | (i82 << 20) | i23;
            i71 += 3;
            iArr2[i102] = (i20 << 20) | i21;
            boolean z3 = z;
            i3 = i22;
            z2 = z3;
            i4 = i81;
            length = i73;
            objArr = objArr3;
            iArr4 = iArr2;
            i5 = i17;
            str = str2;
        }
        return new MessageSchema(iArr4, objArr2, i4, i5, rawMessageInfo.defaultInstance, z2, iArr, i6, i67, newInstanceSchemaLite, listFieldSchema, unknownFieldSetLiteSchema, extensionSchemaLite, mapFieldSchemaLite);
    }

    public static long offset(int i) {
        return i & 1048575;
    }

    public static int oneofIntAt(long j, Object obj) {
        return ((Integer) UnsafeUtil.MEMORY_ACCESSOR.getObject(j, obj)).intValue();
    }

    public static long oneofLongAt(long j, Object obj) {
        return ((Long) UnsafeUtil.MEMORY_ACCESSOR.getObject(j, obj)).longValue();
    }

    public static Field reflectField(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    public static int type(int i) {
        return (i & 267386880) >>> 20;
    }

    public static void writeString(int i, Object obj, ManifestSchemaFactory manifestSchemaFactory) {
        if (obj instanceof String) {
            ((CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory).writeString((String) obj, i);
        } else {
            manifestSchemaFactory.writeBytes(i, (ByteString$LiteralByteString) obj);
        }
    }

    public final boolean arePresentForEquals(GeneratedMessageLite generatedMessageLite, Object obj, int i) {
        if (isFieldPresent(i, generatedMessageLite) == isFieldPresent(i, obj)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0074, code lost:
    
        if (androidx.datastore.preferences.protobuf.SchemaUtil.safeEquals(r5.getObject(r7, r12), r5.getObject(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008a, code lost:
    
        if (r5.getLong(r7, r12) == r5.getLong(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009e, code lost:
    
        if (r5.getInt(r7, r12) == r5.getInt(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b4, code lost:
    
        if (r5.getLong(r7, r12) == r5.getLong(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c8, code lost:
    
        if (r5.getInt(r7, r12) == r5.getInt(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00dc, code lost:
    
        if (r5.getInt(r7, r12) == r5.getInt(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f0, code lost:
    
        if (r5.getInt(r7, r12) == r5.getInt(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0108, code lost:
    
        if (androidx.datastore.preferences.protobuf.SchemaUtil.safeEquals(r5.getObject(r7, r12), r5.getObject(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0120, code lost:
    
        if (androidx.datastore.preferences.protobuf.SchemaUtil.safeEquals(r5.getObject(r7, r12), r5.getObject(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0138, code lost:
    
        if (androidx.datastore.preferences.protobuf.SchemaUtil.safeEquals(r5.getObject(r7, r12), r5.getObject(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x014c, code lost:
    
        if (r5.getBoolean(r7, r12) == r5.getBoolean(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0160, code lost:
    
        if (r5.getInt(r7, r12) == r5.getInt(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0176, code lost:
    
        if (r5.getLong(r7, r12) == r5.getLong(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x018a, code lost:
    
        if (r5.getInt(r7, r12) == r5.getInt(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x019f, code lost:
    
        if (r5.getLong(r7, r12) == r5.getLong(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b4, code lost:
    
        if (r5.getLong(r7, r12) == r5.getLong(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01cf, code lost:
    
        if (java.lang.Float.floatToIntBits(r5.getFloat(r7, r12)) == java.lang.Float.floatToIntBits(r5.getFloat(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01ec, code lost:
    
        if (java.lang.Double.doubleToLongBits(r5.getDouble(r7, r12)) == java.lang.Double.doubleToLongBits(r5.getDouble(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0039, code lost:
    
        if (androidx.datastore.preferences.protobuf.SchemaUtil.safeEquals(r9.getObject(r7, r12), r9.getObject(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0016. Please report as an issue. */
    @Override // androidx.datastore.preferences.protobuf.Schema
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(GeneratedMessageLite generatedMessageLite, GeneratedMessageLite generatedMessageLite2) {
        int[] iArr = this.buffer;
        int length = iArr.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i < length) {
                int typeAndOffsetAt = typeAndOffsetAt(i);
                long j = typeAndOffsetAt & 1048575;
                switch (type(typeAndOffsetAt)) {
                    case 0:
                        if (arePresentForEquals(generatedMessageLite, generatedMessageLite2, i)) {
                            UnsafeUtil.MemoryAccessor memoryAccessor = UnsafeUtil.MEMORY_ACCESSOR;
                            break;
                        }
                        z = false;
                        break;
                    case 1:
                        if (arePresentForEquals(generatedMessageLite, generatedMessageLite2, i)) {
                            UnsafeUtil.MemoryAccessor memoryAccessor2 = UnsafeUtil.MEMORY_ACCESSOR;
                            break;
                        }
                        z = false;
                        break;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        if (arePresentForEquals(generatedMessageLite, generatedMessageLite2, i)) {
                            UnsafeUtil.MemoryAccessor memoryAccessor3 = UnsafeUtil.MEMORY_ACCESSOR;
                            break;
                        }
                        z = false;
                        break;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        if (arePresentForEquals(generatedMessageLite, generatedMessageLite2, i)) {
                            UnsafeUtil.MemoryAccessor memoryAccessor4 = UnsafeUtil.MEMORY_ACCESSOR;
                            break;
                        }
                        z = false;
                        break;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        if (arePresentForEquals(generatedMessageLite, generatedMessageLite2, i)) {
                            UnsafeUtil.MemoryAccessor memoryAccessor5 = UnsafeUtil.MEMORY_ACCESSOR;
                            break;
                        }
                        z = false;
                        break;
                    case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                        if (arePresentForEquals(generatedMessageLite, generatedMessageLite2, i)) {
                            UnsafeUtil.MemoryAccessor memoryAccessor6 = UnsafeUtil.MEMORY_ACCESSOR;
                            break;
                        }
                        z = false;
                        break;
                    case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                        if (arePresentForEquals(generatedMessageLite, generatedMessageLite2, i)) {
                            UnsafeUtil.MemoryAccessor memoryAccessor7 = UnsafeUtil.MEMORY_ACCESSOR;
                            break;
                        }
                        z = false;
                        break;
                    case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                        if (arePresentForEquals(generatedMessageLite, generatedMessageLite2, i)) {
                            UnsafeUtil.MemoryAccessor memoryAccessor8 = UnsafeUtil.MEMORY_ACCESSOR;
                            break;
                        }
                        z = false;
                        break;
                    case 8:
                        if (arePresentForEquals(generatedMessageLite, generatedMessageLite2, i)) {
                            UnsafeUtil.MemoryAccessor memoryAccessor9 = UnsafeUtil.MEMORY_ACCESSOR;
                            break;
                        }
                        z = false;
                        break;
                    case 9:
                        if (arePresentForEquals(generatedMessageLite, generatedMessageLite2, i)) {
                            UnsafeUtil.MemoryAccessor memoryAccessor10 = UnsafeUtil.MEMORY_ACCESSOR;
                            break;
                        }
                        z = false;
                        break;
                    case 10:
                        if (arePresentForEquals(generatedMessageLite, generatedMessageLite2, i)) {
                            UnsafeUtil.MemoryAccessor memoryAccessor11 = UnsafeUtil.MEMORY_ACCESSOR;
                            break;
                        }
                        z = false;
                        break;
                    case 11:
                        if (arePresentForEquals(generatedMessageLite, generatedMessageLite2, i)) {
                            UnsafeUtil.MemoryAccessor memoryAccessor12 = UnsafeUtil.MEMORY_ACCESSOR;
                            break;
                        }
                        z = false;
                        break;
                    case 12:
                        if (arePresentForEquals(generatedMessageLite, generatedMessageLite2, i)) {
                            UnsafeUtil.MemoryAccessor memoryAccessor13 = UnsafeUtil.MEMORY_ACCESSOR;
                            break;
                        }
                        z = false;
                        break;
                    case 13:
                        if (arePresentForEquals(generatedMessageLite, generatedMessageLite2, i)) {
                            UnsafeUtil.MemoryAccessor memoryAccessor14 = UnsafeUtil.MEMORY_ACCESSOR;
                            break;
                        }
                        z = false;
                        break;
                    case 14:
                        if (arePresentForEquals(generatedMessageLite, generatedMessageLite2, i)) {
                            UnsafeUtil.MemoryAccessor memoryAccessor15 = UnsafeUtil.MEMORY_ACCESSOR;
                            break;
                        }
                        z = false;
                        break;
                    case 15:
                        if (arePresentForEquals(generatedMessageLite, generatedMessageLite2, i)) {
                            UnsafeUtil.MemoryAccessor memoryAccessor16 = UnsafeUtil.MEMORY_ACCESSOR;
                            break;
                        }
                        z = false;
                        break;
                    case 16:
                        if (arePresentForEquals(generatedMessageLite, generatedMessageLite2, i)) {
                            UnsafeUtil.MemoryAccessor memoryAccessor17 = UnsafeUtil.MEMORY_ACCESSOR;
                            break;
                        }
                        z = false;
                        break;
                    case 17:
                        if (arePresentForEquals(generatedMessageLite, generatedMessageLite2, i)) {
                            UnsafeUtil.MemoryAccessor memoryAccessor18 = UnsafeUtil.MEMORY_ACCESSOR;
                            break;
                        }
                        z = false;
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        UnsafeUtil.MemoryAccessor memoryAccessor19 = UnsafeUtil.MEMORY_ACCESSOR;
                        z = SchemaUtil.safeEquals(memoryAccessor19.getObject(j, generatedMessageLite), memoryAccessor19.getObject(j, generatedMessageLite2));
                        break;
                    case 50:
                        UnsafeUtil.MemoryAccessor memoryAccessor20 = UnsafeUtil.MEMORY_ACCESSOR;
                        z = SchemaUtil.safeEquals(memoryAccessor20.getObject(j, generatedMessageLite), memoryAccessor20.getObject(j, generatedMessageLite2));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        long j2 = iArr[i + 2] & 1048575;
                        UnsafeUtil.MemoryAccessor memoryAccessor21 = UnsafeUtil.MEMORY_ACCESSOR;
                        if (memoryAccessor21.getInt(j2, generatedMessageLite) == memoryAccessor21.getInt(j2, generatedMessageLite2)) {
                            break;
                        }
                        z = false;
                        break;
                }
                if (z) {
                    i += 3;
                }
            } else {
                this.unknownFieldSchema.getClass();
                if (generatedMessageLite.unknownFields.equals(generatedMessageLite2.unknownFields)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void filterMapUnknownEnumValues(Object obj, int i, Object obj2) {
        int i2 = this.buffer[i];
        if (UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt(i) & 1048575, obj) == null) {
            return;
        }
        getEnumFieldVerifier(i);
    }

    public final void getEnumFieldVerifier(int i) {
        if (this.objects[((i / 3) * 2) + 1] == null) {
        } else {
            throw new ClassCastException();
        }
    }

    public final Object getMapFieldDefaultEntry(int i) {
        return this.objects[(i / 3) * 2];
    }

    public final Schema getMessageFieldSchema(int i) {
        int i2 = (i / 3) * 2;
        Object[] objArr = this.objects;
        Schema schema = (Schema) objArr[i2];
        if (schema != null) {
            return schema;
        }
        Schema schemaFor = Protobuf.INSTANCE.schemaFor((Class) objArr[i2 + 1]);
        objArr[i2] = schemaFor;
        return schemaFor;
    }

    @Override // androidx.datastore.preferences.protobuf.Schema
    public final int getSerializedSize(AbstractMessageLite abstractMessageLite) {
        if (this.proto3) {
            return getSerializedSizeProto3(abstractMessageLite);
        }
        return getSerializedSizeProto2(abstractMessageLite);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x003d. Please report as an issue. */
    public final int getSerializedSizeProto2(Object obj) {
        int i;
        int computeTagSize;
        int computeUInt64SizeNoTag;
        int computeTagSize2;
        int computeInt32SizeNoTag;
        int computeFixed64Size;
        int computeTagSize3;
        int computeStringSizeNoTag;
        int m;
        int computeTagSize4;
        int i2;
        Unsafe unsafe = UNSAFE;
        int i3 = -1;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int[] iArr = this.buffer;
            if (i4 < iArr.length) {
                int typeAndOffsetAt = typeAndOffsetAt(i4);
                int i7 = iArr[i4];
                int type = type(typeAndOffsetAt);
                if (type <= 17) {
                    int i8 = iArr[i4 + 2];
                    int i9 = i8 & 1048575;
                    i = 1 << (i8 >>> 20);
                    if (i9 != i3) {
                        i6 = unsafe.getInt(obj, i9);
                        i3 = i9;
                    }
                } else {
                    i = 0;
                }
                long j = typeAndOffsetAt & 1048575;
                switch (type) {
                    case 0:
                        if ((i & i6) != 0) {
                            i5 = Fragment$$ExternalSyntheticOutline0.m(i7, 8, i5);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if ((i6 & i) != 0) {
                            i5 = Fragment$$ExternalSyntheticOutline0.m(i7, 4, i5);
                            break;
                        } else {
                            break;
                        }
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        if ((i6 & i) != 0) {
                            long j2 = unsafe.getLong(obj, j);
                            computeTagSize = CodedOutputStream$OutputStreamEncoder.computeTagSize(i7);
                            computeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag(j2);
                            computeTagSize4 = computeUInt64SizeNoTag + computeTagSize;
                            i5 += computeTagSize4;
                            break;
                        } else {
                            break;
                        }
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        if ((i6 & i) != 0) {
                            long j3 = unsafe.getLong(obj, j);
                            computeTagSize = CodedOutputStream$OutputStreamEncoder.computeTagSize(i7);
                            computeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag(j3);
                            computeTagSize4 = computeUInt64SizeNoTag + computeTagSize;
                            i5 += computeTagSize4;
                            break;
                        } else {
                            break;
                        }
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        if ((i6 & i) != 0) {
                            int i10 = unsafe.getInt(obj, j);
                            computeTagSize2 = CodedOutputStream$OutputStreamEncoder.computeTagSize(i7);
                            computeInt32SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeInt32SizeNoTag(i10);
                            computeFixed64Size = computeInt32SizeNoTag + computeTagSize2;
                            i5 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                        if ((i6 & i) != 0) {
                            computeFixed64Size = CodedOutputStream$OutputStreamEncoder.computeFixed64Size(i7);
                            i5 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                        if ((i6 & i) != 0) {
                            computeFixed64Size = CodedOutputStream$OutputStreamEncoder.computeFixed32Size(i7);
                            i5 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                        if ((i6 & i) != 0) {
                            i5 = Fragment$$ExternalSyntheticOutline0.m(i7, 1, i5);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if ((i6 & i) == 0) {
                            break;
                        } else {
                            Object object = unsafe.getObject(obj, j);
                            if (object instanceof ByteString$LiteralByteString) {
                                int computeTagSize5 = CodedOutputStream$OutputStreamEncoder.computeTagSize(i7);
                                int size = ((ByteString$LiteralByteString) object).size();
                                m = Fragment$$ExternalSyntheticOutline0.m(size, size, computeTagSize5, i5);
                                i5 = m;
                                break;
                            } else {
                                computeTagSize3 = CodedOutputStream$OutputStreamEncoder.computeTagSize(i7);
                                computeStringSizeNoTag = CodedOutputStream$OutputStreamEncoder.computeStringSizeNoTag((String) object);
                                m = computeStringSizeNoTag + computeTagSize3 + i5;
                                i5 = m;
                            }
                        }
                    case 9:
                        if ((i6 & i) != 0) {
                            Object object2 = unsafe.getObject(obj, j);
                            Schema messageFieldSchema = getMessageFieldSchema(i4);
                            Class cls = SchemaUtil.GENERATED_MESSAGE_CLASS;
                            int computeTagSize6 = CodedOutputStream$OutputStreamEncoder.computeTagSize(i7);
                            int serializedSize = ((AbstractMessageLite) object2).getSerializedSize(messageFieldSchema);
                            i5 = Fragment$$ExternalSyntheticOutline0.m(serializedSize, serializedSize, computeTagSize6, i5);
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if ((i6 & i) != 0) {
                            computeFixed64Size = CodedOutputStream$OutputStreamEncoder.computeBytesSize(i7, (ByteString$LiteralByteString) unsafe.getObject(obj, j));
                            i5 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if ((i6 & i) != 0) {
                            int i11 = unsafe.getInt(obj, j);
                            computeTagSize2 = CodedOutputStream$OutputStreamEncoder.computeTagSize(i7);
                            computeInt32SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(i11);
                            computeFixed64Size = computeInt32SizeNoTag + computeTagSize2;
                            i5 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if ((i6 & i) != 0) {
                            int i12 = unsafe.getInt(obj, j);
                            computeTagSize2 = CodedOutputStream$OutputStreamEncoder.computeTagSize(i7);
                            computeInt32SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeInt32SizeNoTag(i12);
                            computeFixed64Size = computeInt32SizeNoTag + computeTagSize2;
                            i5 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if ((i6 & i) != 0) {
                            i5 = Fragment$$ExternalSyntheticOutline0.m(i7, 4, i5);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if ((i & i6) != 0) {
                            i5 = Fragment$$ExternalSyntheticOutline0.m(i7, 8, i5);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if ((i6 & i) != 0) {
                            int i13 = unsafe.getInt(obj, j);
                            computeTagSize2 = CodedOutputStream$OutputStreamEncoder.computeTagSize(i7);
                            computeInt32SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag((i13 >> 31) ^ (i13 << 1));
                            computeFixed64Size = computeInt32SizeNoTag + computeTagSize2;
                            i5 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if ((i6 & i) != 0) {
                            long j4 = unsafe.getLong(obj, j);
                            computeTagSize = CodedOutputStream$OutputStreamEncoder.computeTagSize(i7);
                            computeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag((j4 >> 63) ^ (j4 << 1));
                            computeTagSize4 = computeUInt64SizeNoTag + computeTagSize;
                            i5 += computeTagSize4;
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if ((i6 & i) != 0) {
                            computeFixed64Size = CodedOutputStream$OutputStreamEncoder.computeGroupSize(i7, (AbstractMessageLite) unsafe.getObject(obj, j), getMessageFieldSchema(i4));
                            i5 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        computeFixed64Size = SchemaUtil.computeSizeFixed64List(i7, (List) unsafe.getObject(obj, j));
                        i5 += computeFixed64Size;
                        break;
                    case 19:
                        computeFixed64Size = SchemaUtil.computeSizeFixed32List(i7, (List) unsafe.getObject(obj, j));
                        i5 += computeFixed64Size;
                        break;
                    case 20:
                        computeFixed64Size = SchemaUtil.computeSizeInt64List(i7, (List) unsafe.getObject(obj, j));
                        i5 += computeFixed64Size;
                        break;
                    case 21:
                        computeFixed64Size = SchemaUtil.computeSizeUInt64List(i7, (List) unsafe.getObject(obj, j));
                        i5 += computeFixed64Size;
                        break;
                    case 22:
                        computeFixed64Size = SchemaUtil.computeSizeInt32List(i7, (List) unsafe.getObject(obj, j));
                        i5 += computeFixed64Size;
                        break;
                    case 23:
                        computeFixed64Size = SchemaUtil.computeSizeFixed64List(i7, (List) unsafe.getObject(obj, j));
                        i5 += computeFixed64Size;
                        break;
                    case 24:
                        computeFixed64Size = SchemaUtil.computeSizeFixed32List(i7, (List) unsafe.getObject(obj, j));
                        i5 += computeFixed64Size;
                        break;
                    case 25:
                        List list = (List) unsafe.getObject(obj, j);
                        Class cls2 = SchemaUtil.GENERATED_MESSAGE_CLASS;
                        int size2 = list.size();
                        if (size2 == 0) {
                            computeTagSize4 = 0;
                        } else {
                            computeTagSize4 = (CodedOutputStream$OutputStreamEncoder.computeTagSize(i7) + 1) * size2;
                        }
                        i5 += computeTagSize4;
                        break;
                    case 26:
                        computeFixed64Size = SchemaUtil.computeSizeStringList(i7, (List) unsafe.getObject(obj, j));
                        i5 += computeFixed64Size;
                        break;
                    case 27:
                        computeFixed64Size = SchemaUtil.computeSizeMessageList(i7, (List) unsafe.getObject(obj, j), getMessageFieldSchema(i4));
                        i5 += computeFixed64Size;
                        break;
                    case 28:
                        computeFixed64Size = SchemaUtil.computeSizeByteStringList(i7, (List) unsafe.getObject(obj, j));
                        i5 += computeFixed64Size;
                        break;
                    case 29:
                        computeFixed64Size = SchemaUtil.computeSizeUInt32List(i7, (List) unsafe.getObject(obj, j));
                        i5 += computeFixed64Size;
                        break;
                    case 30:
                        computeFixed64Size = SchemaUtil.computeSizeEnumList(i7, (List) unsafe.getObject(obj, j));
                        i5 += computeFixed64Size;
                        break;
                    case 31:
                        computeFixed64Size = SchemaUtil.computeSizeFixed32List(i7, (List) unsafe.getObject(obj, j));
                        i5 += computeFixed64Size;
                        break;
                    case 32:
                        computeFixed64Size = SchemaUtil.computeSizeFixed64List(i7, (List) unsafe.getObject(obj, j));
                        i5 += computeFixed64Size;
                        break;
                    case 33:
                        computeFixed64Size = SchemaUtil.computeSizeSInt32List(i7, (List) unsafe.getObject(obj, j));
                        i5 += computeFixed64Size;
                        break;
                    case 34:
                        computeFixed64Size = SchemaUtil.computeSizeSInt64List(i7, (List) unsafe.getObject(obj, j));
                        i5 += computeFixed64Size;
                        break;
                    case 35:
                        int computeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(obj, j));
                        if (computeSizeFixed64ListNoTag > 0) {
                            i5 = Fragment$$ExternalSyntheticOutline0.m(computeSizeFixed64ListNoTag, CodedOutputStream$OutputStreamEncoder.computeTagSize(i7), computeSizeFixed64ListNoTag, i5);
                            break;
                        } else {
                            break;
                        }
                    case 36:
                        int computeSizeFixed32ListNoTag = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(obj, j));
                        if (computeSizeFixed32ListNoTag > 0) {
                            i5 = Fragment$$ExternalSyntheticOutline0.m(computeSizeFixed32ListNoTag, CodedOutputStream$OutputStreamEncoder.computeTagSize(i7), computeSizeFixed32ListNoTag, i5);
                            break;
                        } else {
                            break;
                        }
                    case 37:
                        int computeSizeInt64ListNoTag = SchemaUtil.computeSizeInt64ListNoTag((List) unsafe.getObject(obj, j));
                        if (computeSizeInt64ListNoTag > 0) {
                            i5 = Fragment$$ExternalSyntheticOutline0.m(computeSizeInt64ListNoTag, CodedOutputStream$OutputStreamEncoder.computeTagSize(i7), computeSizeInt64ListNoTag, i5);
                            break;
                        } else {
                            break;
                        }
                    case 38:
                        int computeSizeUInt64ListNoTag = SchemaUtil.computeSizeUInt64ListNoTag((List) unsafe.getObject(obj, j));
                        if (computeSizeUInt64ListNoTag > 0) {
                            i5 = Fragment$$ExternalSyntheticOutline0.m(computeSizeUInt64ListNoTag, CodedOutputStream$OutputStreamEncoder.computeTagSize(i7), computeSizeUInt64ListNoTag, i5);
                            break;
                        } else {
                            break;
                        }
                    case 39:
                        int computeSizeInt32ListNoTag = SchemaUtil.computeSizeInt32ListNoTag((List) unsafe.getObject(obj, j));
                        if (computeSizeInt32ListNoTag > 0) {
                            i5 = Fragment$$ExternalSyntheticOutline0.m(computeSizeInt32ListNoTag, CodedOutputStream$OutputStreamEncoder.computeTagSize(i7), computeSizeInt32ListNoTag, i5);
                            break;
                        } else {
                            break;
                        }
                    case 40:
                        int computeSizeFixed64ListNoTag2 = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(obj, j));
                        if (computeSizeFixed64ListNoTag2 > 0) {
                            i5 = Fragment$$ExternalSyntheticOutline0.m(computeSizeFixed64ListNoTag2, CodedOutputStream$OutputStreamEncoder.computeTagSize(i7), computeSizeFixed64ListNoTag2, i5);
                            break;
                        } else {
                            break;
                        }
                    case 41:
                        int computeSizeFixed32ListNoTag2 = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(obj, j));
                        if (computeSizeFixed32ListNoTag2 > 0) {
                            i5 = Fragment$$ExternalSyntheticOutline0.m(computeSizeFixed32ListNoTag2, CodedOutputStream$OutputStreamEncoder.computeTagSize(i7), computeSizeFixed32ListNoTag2, i5);
                            break;
                        } else {
                            break;
                        }
                    case 42:
                        List list2 = (List) unsafe.getObject(obj, j);
                        Class cls3 = SchemaUtil.GENERATED_MESSAGE_CLASS;
                        int size3 = list2.size();
                        if (size3 > 0) {
                            i5 = Fragment$$ExternalSyntheticOutline0.m(size3, CodedOutputStream$OutputStreamEncoder.computeTagSize(i7), size3, i5);
                            break;
                        } else {
                            break;
                        }
                    case 43:
                        int computeSizeUInt32ListNoTag = SchemaUtil.computeSizeUInt32ListNoTag((List) unsafe.getObject(obj, j));
                        if (computeSizeUInt32ListNoTag > 0) {
                            i5 = Fragment$$ExternalSyntheticOutline0.m(computeSizeUInt32ListNoTag, CodedOutputStream$OutputStreamEncoder.computeTagSize(i7), computeSizeUInt32ListNoTag, i5);
                            break;
                        } else {
                            break;
                        }
                    case 44:
                        int computeSizeEnumListNoTag = SchemaUtil.computeSizeEnumListNoTag((List) unsafe.getObject(obj, j));
                        if (computeSizeEnumListNoTag > 0) {
                            i5 = Fragment$$ExternalSyntheticOutline0.m(computeSizeEnumListNoTag, CodedOutputStream$OutputStreamEncoder.computeTagSize(i7), computeSizeEnumListNoTag, i5);
                            break;
                        } else {
                            break;
                        }
                    case 45:
                        int computeSizeFixed32ListNoTag3 = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(obj, j));
                        if (computeSizeFixed32ListNoTag3 > 0) {
                            i5 = Fragment$$ExternalSyntheticOutline0.m(computeSizeFixed32ListNoTag3, CodedOutputStream$OutputStreamEncoder.computeTagSize(i7), computeSizeFixed32ListNoTag3, i5);
                            break;
                        } else {
                            break;
                        }
                    case 46:
                        int computeSizeFixed64ListNoTag3 = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(obj, j));
                        if (computeSizeFixed64ListNoTag3 > 0) {
                            i5 = Fragment$$ExternalSyntheticOutline0.m(computeSizeFixed64ListNoTag3, CodedOutputStream$OutputStreamEncoder.computeTagSize(i7), computeSizeFixed64ListNoTag3, i5);
                            break;
                        } else {
                            break;
                        }
                    case 47:
                        int computeSizeSInt32ListNoTag = SchemaUtil.computeSizeSInt32ListNoTag((List) unsafe.getObject(obj, j));
                        if (computeSizeSInt32ListNoTag > 0) {
                            i5 = Fragment$$ExternalSyntheticOutline0.m(computeSizeSInt32ListNoTag, CodedOutputStream$OutputStreamEncoder.computeTagSize(i7), computeSizeSInt32ListNoTag, i5);
                            break;
                        } else {
                            break;
                        }
                    case 48:
                        int computeSizeSInt64ListNoTag = SchemaUtil.computeSizeSInt64ListNoTag((List) unsafe.getObject(obj, j));
                        if (computeSizeSInt64ListNoTag > 0) {
                            i5 = Fragment$$ExternalSyntheticOutline0.m(computeSizeSInt64ListNoTag, CodedOutputStream$OutputStreamEncoder.computeTagSize(i7), computeSizeSInt64ListNoTag, i5);
                            break;
                        } else {
                            break;
                        }
                    case 49:
                        List list3 = (List) unsafe.getObject(obj, j);
                        Schema messageFieldSchema2 = getMessageFieldSchema(i4);
                        Class cls4 = SchemaUtil.GENERATED_MESSAGE_CLASS;
                        int size4 = list3.size();
                        if (size4 == 0) {
                            i2 = 0;
                        } else {
                            i2 = 0;
                            for (int i14 = 0; i14 < size4; i14++) {
                                i2 += CodedOutputStream$OutputStreamEncoder.computeGroupSize(i7, (AbstractMessageLite) list3.get(i14), messageFieldSchema2);
                            }
                        }
                        i5 += i2;
                        break;
                    case 50:
                        Object object3 = unsafe.getObject(obj, j);
                        Object mapFieldDefaultEntry = getMapFieldDefaultEntry(i4);
                        this.mapFieldSchema.getClass();
                        computeFixed64Size = MapFieldSchemaLite.getSerializedSize(object3, i7, mapFieldDefaultEntry);
                        i5 += computeFixed64Size;
                        break;
                    case 51:
                        if (isOneofPresent(i7, i4, obj)) {
                            i5 = Fragment$$ExternalSyntheticOutline0.m(i7, 8, i5);
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (isOneofPresent(i7, i4, obj)) {
                            i5 = Fragment$$ExternalSyntheticOutline0.m(i7, 4, i5);
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (isOneofPresent(i7, i4, obj)) {
                            long oneofLongAt = oneofLongAt(j, obj);
                            computeTagSize = CodedOutputStream$OutputStreamEncoder.computeTagSize(i7);
                            computeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag(oneofLongAt);
                            computeTagSize4 = computeUInt64SizeNoTag + computeTagSize;
                            i5 += computeTagSize4;
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (isOneofPresent(i7, i4, obj)) {
                            long oneofLongAt2 = oneofLongAt(j, obj);
                            computeTagSize = CodedOutputStream$OutputStreamEncoder.computeTagSize(i7);
                            computeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag(oneofLongAt2);
                            computeTagSize4 = computeUInt64SizeNoTag + computeTagSize;
                            i5 += computeTagSize4;
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (isOneofPresent(i7, i4, obj)) {
                            int oneofIntAt = oneofIntAt(j, obj);
                            computeTagSize2 = CodedOutputStream$OutputStreamEncoder.computeTagSize(i7);
                            computeInt32SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeInt32SizeNoTag(oneofIntAt);
                            computeFixed64Size = computeInt32SizeNoTag + computeTagSize2;
                            i5 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (isOneofPresent(i7, i4, obj)) {
                            computeFixed64Size = CodedOutputStream$OutputStreamEncoder.computeFixed64Size(i7);
                            i5 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (isOneofPresent(i7, i4, obj)) {
                            computeFixed64Size = CodedOutputStream$OutputStreamEncoder.computeFixed32Size(i7);
                            i5 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (isOneofPresent(i7, i4, obj)) {
                            i5 = Fragment$$ExternalSyntheticOutline0.m(i7, 1, i5);
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (!isOneofPresent(i7, i4, obj)) {
                            break;
                        } else {
                            Object object4 = unsafe.getObject(obj, j);
                            if (object4 instanceof ByteString$LiteralByteString) {
                                int computeTagSize7 = CodedOutputStream$OutputStreamEncoder.computeTagSize(i7);
                                int size5 = ((ByteString$LiteralByteString) object4).size();
                                m = Fragment$$ExternalSyntheticOutline0.m(size5, size5, computeTagSize7, i5);
                                i5 = m;
                                break;
                            } else {
                                computeTagSize3 = CodedOutputStream$OutputStreamEncoder.computeTagSize(i7);
                                computeStringSizeNoTag = CodedOutputStream$OutputStreamEncoder.computeStringSizeNoTag((String) object4);
                                m = computeStringSizeNoTag + computeTagSize3 + i5;
                                i5 = m;
                            }
                        }
                    case 60:
                        if (isOneofPresent(i7, i4, obj)) {
                            Object object5 = unsafe.getObject(obj, j);
                            Schema messageFieldSchema3 = getMessageFieldSchema(i4);
                            Class cls5 = SchemaUtil.GENERATED_MESSAGE_CLASS;
                            int computeTagSize8 = CodedOutputStream$OutputStreamEncoder.computeTagSize(i7);
                            int serializedSize2 = ((AbstractMessageLite) object5).getSerializedSize(messageFieldSchema3);
                            i5 = Fragment$$ExternalSyntheticOutline0.m(serializedSize2, serializedSize2, computeTagSize8, i5);
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (isOneofPresent(i7, i4, obj)) {
                            computeFixed64Size = CodedOutputStream$OutputStreamEncoder.computeBytesSize(i7, (ByteString$LiteralByteString) unsafe.getObject(obj, j));
                            i5 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (isOneofPresent(i7, i4, obj)) {
                            int oneofIntAt2 = oneofIntAt(j, obj);
                            computeTagSize2 = CodedOutputStream$OutputStreamEncoder.computeTagSize(i7);
                            computeInt32SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(oneofIntAt2);
                            computeFixed64Size = computeInt32SizeNoTag + computeTagSize2;
                            i5 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (isOneofPresent(i7, i4, obj)) {
                            int oneofIntAt3 = oneofIntAt(j, obj);
                            computeTagSize2 = CodedOutputStream$OutputStreamEncoder.computeTagSize(i7);
                            computeInt32SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeInt32SizeNoTag(oneofIntAt3);
                            computeFixed64Size = computeInt32SizeNoTag + computeTagSize2;
                            i5 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (isOneofPresent(i7, i4, obj)) {
                            i5 = Fragment$$ExternalSyntheticOutline0.m(i7, 4, i5);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (isOneofPresent(i7, i4, obj)) {
                            i5 = Fragment$$ExternalSyntheticOutline0.m(i7, 8, i5);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (isOneofPresent(i7, i4, obj)) {
                            int oneofIntAt4 = oneofIntAt(j, obj);
                            computeTagSize2 = CodedOutputStream$OutputStreamEncoder.computeTagSize(i7);
                            computeInt32SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag((oneofIntAt4 >> 31) ^ (oneofIntAt4 << 1));
                            computeFixed64Size = computeInt32SizeNoTag + computeTagSize2;
                            i5 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (isOneofPresent(i7, i4, obj)) {
                            long oneofLongAt3 = oneofLongAt(j, obj);
                            computeTagSize = CodedOutputStream$OutputStreamEncoder.computeTagSize(i7);
                            computeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag((oneofLongAt3 >> 63) ^ (oneofLongAt3 << 1));
                            computeTagSize4 = computeUInt64SizeNoTag + computeTagSize;
                            i5 += computeTagSize4;
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (isOneofPresent(i7, i4, obj)) {
                            computeFixed64Size = CodedOutputStream$OutputStreamEncoder.computeGroupSize(i7, (AbstractMessageLite) unsafe.getObject(obj, j), getMessageFieldSchema(i4));
                            i5 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                }
                i4 += 3;
            } else {
                this.unknownFieldSchema.getClass();
                return ((GeneratedMessageLite) obj).unknownFields.getSerializedSize() + i5;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x002f. Please report as an issue. */
    public final int getSerializedSizeProto3(Object obj) {
        int computeTagSize;
        int computeUInt64SizeNoTag;
        int computeTagSize2;
        int computeInt32SizeNoTag;
        int computeFixed64Size;
        int computeTagSize3;
        int computeStringSizeNoTag;
        int computeTagSize4;
        int computeUInt64SizeNoTag2;
        int computeTagSize5;
        int i;
        Unsafe unsafe = UNSAFE;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int[] iArr = this.buffer;
            if (i2 < iArr.length) {
                int typeAndOffsetAt = typeAndOffsetAt(i2);
                int type = type(typeAndOffsetAt);
                int i4 = iArr[i2];
                long j = typeAndOffsetAt & 1048575;
                if (type >= FieldType.DOUBLE_LIST_PACKED.id && type <= FieldType.SINT64_LIST_PACKED.id) {
                    int i5 = iArr[i2 + 2];
                }
                switch (type) {
                    case 0:
                        if (isFieldPresent(i2, obj)) {
                            i3 = Fragment$$ExternalSyntheticOutline0.m(i4, 8, i3);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (isFieldPresent(i2, obj)) {
                            i3 = Fragment$$ExternalSyntheticOutline0.m(i4, 4, i3);
                            break;
                        } else {
                            break;
                        }
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        if (isFieldPresent(i2, obj)) {
                            long j2 = UnsafeUtil.MEMORY_ACCESSOR.getLong(j, obj);
                            computeTagSize = CodedOutputStream$OutputStreamEncoder.computeTagSize(i4);
                            computeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag(j2);
                            computeFixed64Size = computeUInt64SizeNoTag + computeTagSize;
                            i3 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        if (isFieldPresent(i2, obj)) {
                            long j3 = UnsafeUtil.MEMORY_ACCESSOR.getLong(j, obj);
                            computeTagSize = CodedOutputStream$OutputStreamEncoder.computeTagSize(i4);
                            computeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag(j3);
                            computeFixed64Size = computeUInt64SizeNoTag + computeTagSize;
                            i3 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        if (isFieldPresent(i2, obj)) {
                            int i6 = UnsafeUtil.MEMORY_ACCESSOR.getInt(j, obj);
                            computeTagSize2 = CodedOutputStream$OutputStreamEncoder.computeTagSize(i4);
                            computeInt32SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeInt32SizeNoTag(i6);
                            computeFixed64Size = computeInt32SizeNoTag + computeTagSize2;
                            i3 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                        if (isFieldPresent(i2, obj)) {
                            computeFixed64Size = CodedOutputStream$OutputStreamEncoder.computeFixed64Size(i4);
                            i3 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                        if (isFieldPresent(i2, obj)) {
                            computeFixed64Size = CodedOutputStream$OutputStreamEncoder.computeFixed32Size(i4);
                            i3 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                        if (isFieldPresent(i2, obj)) {
                            i3 = Fragment$$ExternalSyntheticOutline0.m(i4, 1, i3);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (isFieldPresent(i2, obj)) {
                            Object object = UnsafeUtil.MEMORY_ACCESSOR.getObject(j, obj);
                            if (object instanceof ByteString$LiteralByteString) {
                                int computeTagSize6 = CodedOutputStream$OutputStreamEncoder.computeTagSize(i4);
                                int size = ((ByteString$LiteralByteString) object).size();
                                i3 = Fragment$$ExternalSyntheticOutline0.m(size, size, computeTagSize6, i3);
                                break;
                            } else {
                                computeTagSize3 = CodedOutputStream$OutputStreamEncoder.computeTagSize(i4);
                                computeStringSizeNoTag = CodedOutputStream$OutputStreamEncoder.computeStringSizeNoTag((String) object);
                                i3 = computeStringSizeNoTag + computeTagSize3 + i3;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 9:
                        if (isFieldPresent(i2, obj)) {
                            Object object2 = UnsafeUtil.MEMORY_ACCESSOR.getObject(j, obj);
                            Schema messageFieldSchema = getMessageFieldSchema(i2);
                            Class cls = SchemaUtil.GENERATED_MESSAGE_CLASS;
                            int computeTagSize7 = CodedOutputStream$OutputStreamEncoder.computeTagSize(i4);
                            int serializedSize = ((AbstractMessageLite) object2).getSerializedSize(messageFieldSchema);
                            i3 = Fragment$$ExternalSyntheticOutline0.m(serializedSize, serializedSize, computeTagSize7, i3);
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (isFieldPresent(i2, obj)) {
                            computeFixed64Size = CodedOutputStream$OutputStreamEncoder.computeBytesSize(i4, (ByteString$LiteralByteString) UnsafeUtil.MEMORY_ACCESSOR.getObject(j, obj));
                            i3 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (isFieldPresent(i2, obj)) {
                            int i7 = UnsafeUtil.MEMORY_ACCESSOR.getInt(j, obj);
                            computeTagSize2 = CodedOutputStream$OutputStreamEncoder.computeTagSize(i4);
                            computeInt32SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(i7);
                            computeFixed64Size = computeInt32SizeNoTag + computeTagSize2;
                            i3 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (isFieldPresent(i2, obj)) {
                            int i8 = UnsafeUtil.MEMORY_ACCESSOR.getInt(j, obj);
                            computeTagSize2 = CodedOutputStream$OutputStreamEncoder.computeTagSize(i4);
                            computeInt32SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeInt32SizeNoTag(i8);
                            computeFixed64Size = computeInt32SizeNoTag + computeTagSize2;
                            i3 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (isFieldPresent(i2, obj)) {
                            i3 = Fragment$$ExternalSyntheticOutline0.m(i4, 4, i3);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (isFieldPresent(i2, obj)) {
                            i3 = Fragment$$ExternalSyntheticOutline0.m(i4, 8, i3);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (isFieldPresent(i2, obj)) {
                            int i9 = UnsafeUtil.MEMORY_ACCESSOR.getInt(j, obj);
                            computeTagSize2 = CodedOutputStream$OutputStreamEncoder.computeTagSize(i4);
                            computeInt32SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag((i9 >> 31) ^ (i9 << 1));
                            computeFixed64Size = computeInt32SizeNoTag + computeTagSize2;
                            i3 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (isFieldPresent(i2, obj)) {
                            long j4 = UnsafeUtil.MEMORY_ACCESSOR.getLong(j, obj);
                            computeTagSize4 = CodedOutputStream$OutputStreamEncoder.computeTagSize(i4);
                            computeUInt64SizeNoTag2 = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag((j4 >> 63) ^ (j4 << 1));
                            computeFixed64Size = computeUInt64SizeNoTag2 + computeTagSize4;
                            i3 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (isFieldPresent(i2, obj)) {
                            computeFixed64Size = CodedOutputStream$OutputStreamEncoder.computeGroupSize(i4, (AbstractMessageLite) UnsafeUtil.MEMORY_ACCESSOR.getObject(j, obj), getMessageFieldSchema(i2));
                            i3 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        computeFixed64Size = SchemaUtil.computeSizeFixed64List(i4, listAt(j, obj));
                        i3 += computeFixed64Size;
                        break;
                    case 19:
                        computeFixed64Size = SchemaUtil.computeSizeFixed32List(i4, listAt(j, obj));
                        i3 += computeFixed64Size;
                        break;
                    case 20:
                        computeFixed64Size = SchemaUtil.computeSizeInt64List(i4, listAt(j, obj));
                        i3 += computeFixed64Size;
                        break;
                    case 21:
                        computeFixed64Size = SchemaUtil.computeSizeUInt64List(i4, listAt(j, obj));
                        i3 += computeFixed64Size;
                        break;
                    case 22:
                        computeFixed64Size = SchemaUtil.computeSizeInt32List(i4, listAt(j, obj));
                        i3 += computeFixed64Size;
                        break;
                    case 23:
                        computeFixed64Size = SchemaUtil.computeSizeFixed64List(i4, listAt(j, obj));
                        i3 += computeFixed64Size;
                        break;
                    case 24:
                        computeFixed64Size = SchemaUtil.computeSizeFixed32List(i4, listAt(j, obj));
                        i3 += computeFixed64Size;
                        break;
                    case 25:
                        List listAt = listAt(j, obj);
                        Class cls2 = SchemaUtil.GENERATED_MESSAGE_CLASS;
                        int size2 = listAt.size();
                        if (size2 == 0) {
                            computeTagSize5 = 0;
                        } else {
                            computeTagSize5 = (CodedOutputStream$OutputStreamEncoder.computeTagSize(i4) + 1) * size2;
                        }
                        i3 += computeTagSize5;
                        break;
                    case 26:
                        computeFixed64Size = SchemaUtil.computeSizeStringList(i4, listAt(j, obj));
                        i3 += computeFixed64Size;
                        break;
                    case 27:
                        computeFixed64Size = SchemaUtil.computeSizeMessageList(i4, listAt(j, obj), getMessageFieldSchema(i2));
                        i3 += computeFixed64Size;
                        break;
                    case 28:
                        computeFixed64Size = SchemaUtil.computeSizeByteStringList(i4, listAt(j, obj));
                        i3 += computeFixed64Size;
                        break;
                    case 29:
                        computeFixed64Size = SchemaUtil.computeSizeUInt32List(i4, listAt(j, obj));
                        i3 += computeFixed64Size;
                        break;
                    case 30:
                        computeFixed64Size = SchemaUtil.computeSizeEnumList(i4, listAt(j, obj));
                        i3 += computeFixed64Size;
                        break;
                    case 31:
                        computeFixed64Size = SchemaUtil.computeSizeFixed32List(i4, listAt(j, obj));
                        i3 += computeFixed64Size;
                        break;
                    case 32:
                        computeFixed64Size = SchemaUtil.computeSizeFixed64List(i4, listAt(j, obj));
                        i3 += computeFixed64Size;
                        break;
                    case 33:
                        computeFixed64Size = SchemaUtil.computeSizeSInt32List(i4, listAt(j, obj));
                        i3 += computeFixed64Size;
                        break;
                    case 34:
                        computeFixed64Size = SchemaUtil.computeSizeSInt64List(i4, listAt(j, obj));
                        i3 += computeFixed64Size;
                        break;
                    case 35:
                        int computeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(obj, j));
                        if (computeSizeFixed64ListNoTag > 0) {
                            i3 = Fragment$$ExternalSyntheticOutline0.m(computeSizeFixed64ListNoTag, CodedOutputStream$OutputStreamEncoder.computeTagSize(i4), computeSizeFixed64ListNoTag, i3);
                            break;
                        } else {
                            break;
                        }
                    case 36:
                        int computeSizeFixed32ListNoTag = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(obj, j));
                        if (computeSizeFixed32ListNoTag > 0) {
                            i3 = Fragment$$ExternalSyntheticOutline0.m(computeSizeFixed32ListNoTag, CodedOutputStream$OutputStreamEncoder.computeTagSize(i4), computeSizeFixed32ListNoTag, i3);
                            break;
                        } else {
                            break;
                        }
                    case 37:
                        int computeSizeInt64ListNoTag = SchemaUtil.computeSizeInt64ListNoTag((List) unsafe.getObject(obj, j));
                        if (computeSizeInt64ListNoTag > 0) {
                            i3 = Fragment$$ExternalSyntheticOutline0.m(computeSizeInt64ListNoTag, CodedOutputStream$OutputStreamEncoder.computeTagSize(i4), computeSizeInt64ListNoTag, i3);
                            break;
                        } else {
                            break;
                        }
                    case 38:
                        int computeSizeUInt64ListNoTag = SchemaUtil.computeSizeUInt64ListNoTag((List) unsafe.getObject(obj, j));
                        if (computeSizeUInt64ListNoTag > 0) {
                            i3 = Fragment$$ExternalSyntheticOutline0.m(computeSizeUInt64ListNoTag, CodedOutputStream$OutputStreamEncoder.computeTagSize(i4), computeSizeUInt64ListNoTag, i3);
                            break;
                        } else {
                            break;
                        }
                    case 39:
                        int computeSizeInt32ListNoTag = SchemaUtil.computeSizeInt32ListNoTag((List) unsafe.getObject(obj, j));
                        if (computeSizeInt32ListNoTag > 0) {
                            i3 = Fragment$$ExternalSyntheticOutline0.m(computeSizeInt32ListNoTag, CodedOutputStream$OutputStreamEncoder.computeTagSize(i4), computeSizeInt32ListNoTag, i3);
                            break;
                        } else {
                            break;
                        }
                    case 40:
                        int computeSizeFixed64ListNoTag2 = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(obj, j));
                        if (computeSizeFixed64ListNoTag2 > 0) {
                            i3 = Fragment$$ExternalSyntheticOutline0.m(computeSizeFixed64ListNoTag2, CodedOutputStream$OutputStreamEncoder.computeTagSize(i4), computeSizeFixed64ListNoTag2, i3);
                            break;
                        } else {
                            break;
                        }
                    case 41:
                        int computeSizeFixed32ListNoTag2 = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(obj, j));
                        if (computeSizeFixed32ListNoTag2 > 0) {
                            i3 = Fragment$$ExternalSyntheticOutline0.m(computeSizeFixed32ListNoTag2, CodedOutputStream$OutputStreamEncoder.computeTagSize(i4), computeSizeFixed32ListNoTag2, i3);
                            break;
                        } else {
                            break;
                        }
                    case 42:
                        List list = (List) unsafe.getObject(obj, j);
                        Class cls3 = SchemaUtil.GENERATED_MESSAGE_CLASS;
                        int size3 = list.size();
                        if (size3 > 0) {
                            i3 = Fragment$$ExternalSyntheticOutline0.m(size3, CodedOutputStream$OutputStreamEncoder.computeTagSize(i4), size3, i3);
                            break;
                        } else {
                            break;
                        }
                    case 43:
                        int computeSizeUInt32ListNoTag = SchemaUtil.computeSizeUInt32ListNoTag((List) unsafe.getObject(obj, j));
                        if (computeSizeUInt32ListNoTag > 0) {
                            i3 = Fragment$$ExternalSyntheticOutline0.m(computeSizeUInt32ListNoTag, CodedOutputStream$OutputStreamEncoder.computeTagSize(i4), computeSizeUInt32ListNoTag, i3);
                            break;
                        } else {
                            break;
                        }
                    case 44:
                        int computeSizeEnumListNoTag = SchemaUtil.computeSizeEnumListNoTag((List) unsafe.getObject(obj, j));
                        if (computeSizeEnumListNoTag > 0) {
                            i3 = Fragment$$ExternalSyntheticOutline0.m(computeSizeEnumListNoTag, CodedOutputStream$OutputStreamEncoder.computeTagSize(i4), computeSizeEnumListNoTag, i3);
                            break;
                        } else {
                            break;
                        }
                    case 45:
                        int computeSizeFixed32ListNoTag3 = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(obj, j));
                        if (computeSizeFixed32ListNoTag3 > 0) {
                            i3 = Fragment$$ExternalSyntheticOutline0.m(computeSizeFixed32ListNoTag3, CodedOutputStream$OutputStreamEncoder.computeTagSize(i4), computeSizeFixed32ListNoTag3, i3);
                            break;
                        } else {
                            break;
                        }
                    case 46:
                        int computeSizeFixed64ListNoTag3 = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(obj, j));
                        if (computeSizeFixed64ListNoTag3 > 0) {
                            i3 = Fragment$$ExternalSyntheticOutline0.m(computeSizeFixed64ListNoTag3, CodedOutputStream$OutputStreamEncoder.computeTagSize(i4), computeSizeFixed64ListNoTag3, i3);
                            break;
                        } else {
                            break;
                        }
                    case 47:
                        int computeSizeSInt32ListNoTag = SchemaUtil.computeSizeSInt32ListNoTag((List) unsafe.getObject(obj, j));
                        if (computeSizeSInt32ListNoTag > 0) {
                            i3 = Fragment$$ExternalSyntheticOutline0.m(computeSizeSInt32ListNoTag, CodedOutputStream$OutputStreamEncoder.computeTagSize(i4), computeSizeSInt32ListNoTag, i3);
                            break;
                        } else {
                            break;
                        }
                    case 48:
                        int computeSizeSInt64ListNoTag = SchemaUtil.computeSizeSInt64ListNoTag((List) unsafe.getObject(obj, j));
                        if (computeSizeSInt64ListNoTag > 0) {
                            i3 = Fragment$$ExternalSyntheticOutline0.m(computeSizeSInt64ListNoTag, CodedOutputStream$OutputStreamEncoder.computeTagSize(i4), computeSizeSInt64ListNoTag, i3);
                            break;
                        } else {
                            break;
                        }
                    case 49:
                        List listAt2 = listAt(j, obj);
                        Schema messageFieldSchema2 = getMessageFieldSchema(i2);
                        Class cls4 = SchemaUtil.GENERATED_MESSAGE_CLASS;
                        int size4 = listAt2.size();
                        if (size4 == 0) {
                            i = 0;
                        } else {
                            i = 0;
                            for (int i10 = 0; i10 < size4; i10++) {
                                i += CodedOutputStream$OutputStreamEncoder.computeGroupSize(i4, (AbstractMessageLite) listAt2.get(i10), messageFieldSchema2);
                            }
                        }
                        i3 += i;
                        break;
                    case 50:
                        Object object3 = UnsafeUtil.MEMORY_ACCESSOR.getObject(j, obj);
                        Object mapFieldDefaultEntry = getMapFieldDefaultEntry(i2);
                        this.mapFieldSchema.getClass();
                        computeFixed64Size = MapFieldSchemaLite.getSerializedSize(object3, i4, mapFieldDefaultEntry);
                        i3 += computeFixed64Size;
                        break;
                    case 51:
                        if (isOneofPresent(i4, i2, obj)) {
                            i3 = Fragment$$ExternalSyntheticOutline0.m(i4, 8, i3);
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (isOneofPresent(i4, i2, obj)) {
                            i3 = Fragment$$ExternalSyntheticOutline0.m(i4, 4, i3);
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (isOneofPresent(i4, i2, obj)) {
                            long oneofLongAt = oneofLongAt(j, obj);
                            computeTagSize = CodedOutputStream$OutputStreamEncoder.computeTagSize(i4);
                            computeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag(oneofLongAt);
                            computeFixed64Size = computeUInt64SizeNoTag + computeTagSize;
                            i3 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (isOneofPresent(i4, i2, obj)) {
                            long oneofLongAt2 = oneofLongAt(j, obj);
                            computeTagSize = CodedOutputStream$OutputStreamEncoder.computeTagSize(i4);
                            computeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag(oneofLongAt2);
                            computeFixed64Size = computeUInt64SizeNoTag + computeTagSize;
                            i3 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (isOneofPresent(i4, i2, obj)) {
                            int oneofIntAt = oneofIntAt(j, obj);
                            computeTagSize2 = CodedOutputStream$OutputStreamEncoder.computeTagSize(i4);
                            computeInt32SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeInt32SizeNoTag(oneofIntAt);
                            computeFixed64Size = computeInt32SizeNoTag + computeTagSize2;
                            i3 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (isOneofPresent(i4, i2, obj)) {
                            computeFixed64Size = CodedOutputStream$OutputStreamEncoder.computeFixed64Size(i4);
                            i3 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (isOneofPresent(i4, i2, obj)) {
                            computeFixed64Size = CodedOutputStream$OutputStreamEncoder.computeFixed32Size(i4);
                            i3 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (isOneofPresent(i4, i2, obj)) {
                            i3 = Fragment$$ExternalSyntheticOutline0.m(i4, 1, i3);
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (isOneofPresent(i4, i2, obj)) {
                            Object object4 = UnsafeUtil.MEMORY_ACCESSOR.getObject(j, obj);
                            if (object4 instanceof ByteString$LiteralByteString) {
                                int computeTagSize8 = CodedOutputStream$OutputStreamEncoder.computeTagSize(i4);
                                int size5 = ((ByteString$LiteralByteString) object4).size();
                                i3 = Fragment$$ExternalSyntheticOutline0.m(size5, size5, computeTagSize8, i3);
                                break;
                            } else {
                                computeTagSize3 = CodedOutputStream$OutputStreamEncoder.computeTagSize(i4);
                                computeStringSizeNoTag = CodedOutputStream$OutputStreamEncoder.computeStringSizeNoTag((String) object4);
                                i3 = computeStringSizeNoTag + computeTagSize3 + i3;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 60:
                        if (isOneofPresent(i4, i2, obj)) {
                            Object object5 = UnsafeUtil.MEMORY_ACCESSOR.getObject(j, obj);
                            Schema messageFieldSchema3 = getMessageFieldSchema(i2);
                            Class cls5 = SchemaUtil.GENERATED_MESSAGE_CLASS;
                            int computeTagSize9 = CodedOutputStream$OutputStreamEncoder.computeTagSize(i4);
                            int serializedSize2 = ((AbstractMessageLite) object5).getSerializedSize(messageFieldSchema3);
                            i3 = Fragment$$ExternalSyntheticOutline0.m(serializedSize2, serializedSize2, computeTagSize9, i3);
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (isOneofPresent(i4, i2, obj)) {
                            computeFixed64Size = CodedOutputStream$OutputStreamEncoder.computeBytesSize(i4, (ByteString$LiteralByteString) UnsafeUtil.MEMORY_ACCESSOR.getObject(j, obj));
                            i3 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (isOneofPresent(i4, i2, obj)) {
                            int oneofIntAt2 = oneofIntAt(j, obj);
                            computeTagSize2 = CodedOutputStream$OutputStreamEncoder.computeTagSize(i4);
                            computeInt32SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(oneofIntAt2);
                            computeFixed64Size = computeInt32SizeNoTag + computeTagSize2;
                            i3 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (isOneofPresent(i4, i2, obj)) {
                            int oneofIntAt3 = oneofIntAt(j, obj);
                            computeTagSize2 = CodedOutputStream$OutputStreamEncoder.computeTagSize(i4);
                            computeInt32SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeInt32SizeNoTag(oneofIntAt3);
                            computeFixed64Size = computeInt32SizeNoTag + computeTagSize2;
                            i3 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (isOneofPresent(i4, i2, obj)) {
                            i3 = Fragment$$ExternalSyntheticOutline0.m(i4, 4, i3);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (isOneofPresent(i4, i2, obj)) {
                            i3 = Fragment$$ExternalSyntheticOutline0.m(i4, 8, i3);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (isOneofPresent(i4, i2, obj)) {
                            int oneofIntAt4 = oneofIntAt(j, obj);
                            computeTagSize2 = CodedOutputStream$OutputStreamEncoder.computeTagSize(i4);
                            computeInt32SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag((oneofIntAt4 >> 31) ^ (oneofIntAt4 << 1));
                            computeFixed64Size = computeInt32SizeNoTag + computeTagSize2;
                            i3 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (isOneofPresent(i4, i2, obj)) {
                            long oneofLongAt3 = oneofLongAt(j, obj);
                            computeTagSize4 = CodedOutputStream$OutputStreamEncoder.computeTagSize(i4);
                            computeUInt64SizeNoTag2 = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag((oneofLongAt3 >> 63) ^ (oneofLongAt3 << 1));
                            computeFixed64Size = computeUInt64SizeNoTag2 + computeTagSize4;
                            i3 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (isOneofPresent(i4, i2, obj)) {
                            computeFixed64Size = CodedOutputStream$OutputStreamEncoder.computeGroupSize(i4, (AbstractMessageLite) UnsafeUtil.MEMORY_ACCESSOR.getObject(j, obj), getMessageFieldSchema(i2));
                            i3 += computeFixed64Size;
                            break;
                        } else {
                            break;
                        }
                }
                i2 += 3;
            } else {
                this.unknownFieldSchema.getClass();
                return ((GeneratedMessageLite) obj).unknownFields.getSerializedSize() + i3;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0216, code lost:
    
        if (r4 != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00df, code lost:
    
        if (r4 != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e1, code lost:
    
        r8 = 1231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e2, code lost:
    
        r3 = r8 + r3;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x001c. Please report as an issue. */
    @Override // androidx.datastore.preferences.protobuf.Schema
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int hashCode(GeneratedMessageLite generatedMessageLite) {
        int i;
        int hashLong;
        int i2;
        int[] iArr = this.buffer;
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int typeAndOffsetAt = typeAndOffsetAt(i4);
            int i5 = iArr[i4];
            long j = 1048575 & typeAndOffsetAt;
            int i6 = 1237;
            int i7 = 37;
            switch (type(typeAndOffsetAt)) {
                case 0:
                    i = i3 * 53;
                    hashLong = Internal.hashLong(Double.doubleToLongBits(UnsafeUtil.MEMORY_ACCESSOR.getDouble(j, generatedMessageLite)));
                    i3 = hashLong + i;
                    break;
                case 1:
                    i = i3 * 53;
                    hashLong = Float.floatToIntBits(UnsafeUtil.MEMORY_ACCESSOR.getFloat(j, generatedMessageLite));
                    i3 = hashLong + i;
                    break;
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    i = i3 * 53;
                    hashLong = Internal.hashLong(UnsafeUtil.MEMORY_ACCESSOR.getLong(j, generatedMessageLite));
                    i3 = hashLong + i;
                    break;
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    i = i3 * 53;
                    hashLong = Internal.hashLong(UnsafeUtil.MEMORY_ACCESSOR.getLong(j, generatedMessageLite));
                    i3 = hashLong + i;
                    break;
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    i = i3 * 53;
                    hashLong = UnsafeUtil.MEMORY_ACCESSOR.getInt(j, generatedMessageLite);
                    i3 = hashLong + i;
                    break;
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    i = i3 * 53;
                    hashLong = Internal.hashLong(UnsafeUtil.MEMORY_ACCESSOR.getLong(j, generatedMessageLite));
                    i3 = hashLong + i;
                    break;
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    i = i3 * 53;
                    hashLong = UnsafeUtil.MEMORY_ACCESSOR.getInt(j, generatedMessageLite);
                    i3 = hashLong + i;
                    break;
                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                    i2 = i3 * 53;
                    boolean z = UnsafeUtil.MEMORY_ACCESSOR.getBoolean(j, generatedMessageLite);
                    Charset charset = Internal.UTF_8;
                    break;
                case 8:
                    i = i3 * 53;
                    hashLong = ((String) UnsafeUtil.MEMORY_ACCESSOR.getObject(j, generatedMessageLite)).hashCode();
                    i3 = hashLong + i;
                    break;
                case 9:
                    Object object = UnsafeUtil.MEMORY_ACCESSOR.getObject(j, generatedMessageLite);
                    if (object != null) {
                        i7 = object.hashCode();
                    }
                    i3 = (i3 * 53) + i7;
                    break;
                case 10:
                    i = i3 * 53;
                    hashLong = UnsafeUtil.MEMORY_ACCESSOR.getObject(j, generatedMessageLite).hashCode();
                    i3 = hashLong + i;
                    break;
                case 11:
                    i = i3 * 53;
                    hashLong = UnsafeUtil.MEMORY_ACCESSOR.getInt(j, generatedMessageLite);
                    i3 = hashLong + i;
                    break;
                case 12:
                    i = i3 * 53;
                    hashLong = UnsafeUtil.MEMORY_ACCESSOR.getInt(j, generatedMessageLite);
                    i3 = hashLong + i;
                    break;
                case 13:
                    i = i3 * 53;
                    hashLong = UnsafeUtil.MEMORY_ACCESSOR.getInt(j, generatedMessageLite);
                    i3 = hashLong + i;
                    break;
                case 14:
                    i = i3 * 53;
                    hashLong = Internal.hashLong(UnsafeUtil.MEMORY_ACCESSOR.getLong(j, generatedMessageLite));
                    i3 = hashLong + i;
                    break;
                case 15:
                    i = i3 * 53;
                    hashLong = UnsafeUtil.MEMORY_ACCESSOR.getInt(j, generatedMessageLite);
                    i3 = hashLong + i;
                    break;
                case 16:
                    i = i3 * 53;
                    hashLong = Internal.hashLong(UnsafeUtil.MEMORY_ACCESSOR.getLong(j, generatedMessageLite));
                    i3 = hashLong + i;
                    break;
                case 17:
                    Object object2 = UnsafeUtil.MEMORY_ACCESSOR.getObject(j, generatedMessageLite);
                    if (object2 != null) {
                        i7 = object2.hashCode();
                    }
                    i3 = (i3 * 53) + i7;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i3 * 53;
                    hashLong = UnsafeUtil.MEMORY_ACCESSOR.getObject(j, generatedMessageLite).hashCode();
                    i3 = hashLong + i;
                    break;
                case 50:
                    i = i3 * 53;
                    hashLong = UnsafeUtil.MEMORY_ACCESSOR.getObject(j, generatedMessageLite).hashCode();
                    i3 = hashLong + i;
                    break;
                case 51:
                    if (isOneofPresent(i5, i4, generatedMessageLite)) {
                        i = i3 * 53;
                        hashLong = Internal.hashLong(Double.doubleToLongBits(((Double) UnsafeUtil.MEMORY_ACCESSOR.getObject(j, generatedMessageLite)).doubleValue()));
                        i3 = hashLong + i;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (isOneofPresent(i5, i4, generatedMessageLite)) {
                        i = i3 * 53;
                        hashLong = Float.floatToIntBits(((Float) UnsafeUtil.MEMORY_ACCESSOR.getObject(j, generatedMessageLite)).floatValue());
                        i3 = hashLong + i;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (isOneofPresent(i5, i4, generatedMessageLite)) {
                        i = i3 * 53;
                        hashLong = Internal.hashLong(oneofLongAt(j, generatedMessageLite));
                        i3 = hashLong + i;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (isOneofPresent(i5, i4, generatedMessageLite)) {
                        i = i3 * 53;
                        hashLong = Internal.hashLong(oneofLongAt(j, generatedMessageLite));
                        i3 = hashLong + i;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (isOneofPresent(i5, i4, generatedMessageLite)) {
                        i = i3 * 53;
                        hashLong = oneofIntAt(j, generatedMessageLite);
                        i3 = hashLong + i;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (isOneofPresent(i5, i4, generatedMessageLite)) {
                        i = i3 * 53;
                        hashLong = Internal.hashLong(oneofLongAt(j, generatedMessageLite));
                        i3 = hashLong + i;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (isOneofPresent(i5, i4, generatedMessageLite)) {
                        i = i3 * 53;
                        hashLong = oneofIntAt(j, generatedMessageLite);
                        i3 = hashLong + i;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (isOneofPresent(i5, i4, generatedMessageLite)) {
                        i2 = i3 * 53;
                        boolean booleanValue = ((Boolean) UnsafeUtil.MEMORY_ACCESSOR.getObject(j, generatedMessageLite)).booleanValue();
                        Charset charset2 = Internal.UTF_8;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (isOneofPresent(i5, i4, generatedMessageLite)) {
                        i = i3 * 53;
                        hashLong = ((String) UnsafeUtil.MEMORY_ACCESSOR.getObject(j, generatedMessageLite)).hashCode();
                        i3 = hashLong + i;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (isOneofPresent(i5, i4, generatedMessageLite)) {
                        i = i3 * 53;
                        hashLong = UnsafeUtil.MEMORY_ACCESSOR.getObject(j, generatedMessageLite).hashCode();
                        i3 = hashLong + i;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (isOneofPresent(i5, i4, generatedMessageLite)) {
                        i = i3 * 53;
                        hashLong = UnsafeUtil.MEMORY_ACCESSOR.getObject(j, generatedMessageLite).hashCode();
                        i3 = hashLong + i;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (isOneofPresent(i5, i4, generatedMessageLite)) {
                        i = i3 * 53;
                        hashLong = oneofIntAt(j, generatedMessageLite);
                        i3 = hashLong + i;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (isOneofPresent(i5, i4, generatedMessageLite)) {
                        i = i3 * 53;
                        hashLong = oneofIntAt(j, generatedMessageLite);
                        i3 = hashLong + i;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (isOneofPresent(i5, i4, generatedMessageLite)) {
                        i = i3 * 53;
                        hashLong = oneofIntAt(j, generatedMessageLite);
                        i3 = hashLong + i;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (isOneofPresent(i5, i4, generatedMessageLite)) {
                        i = i3 * 53;
                        hashLong = Internal.hashLong(oneofLongAt(j, generatedMessageLite));
                        i3 = hashLong + i;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (isOneofPresent(i5, i4, generatedMessageLite)) {
                        i = i3 * 53;
                        hashLong = oneofIntAt(j, generatedMessageLite);
                        i3 = hashLong + i;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (isOneofPresent(i5, i4, generatedMessageLite)) {
                        i = i3 * 53;
                        hashLong = Internal.hashLong(oneofLongAt(j, generatedMessageLite));
                        i3 = hashLong + i;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (isOneofPresent(i5, i4, generatedMessageLite)) {
                        i = i3 * 53;
                        hashLong = UnsafeUtil.MEMORY_ACCESSOR.getObject(j, generatedMessageLite).hashCode();
                        i3 = hashLong + i;
                        break;
                    } else {
                        break;
                    }
            }
        }
        this.unknownFieldSchema.getClass();
        return generatedMessageLite.unknownFields.hashCode() + (i3 * 53);
    }

    public final boolean isFieldPresent(int i, Object obj) {
        if (this.proto3) {
            int typeAndOffsetAt = typeAndOffsetAt(i);
            long j = typeAndOffsetAt & 1048575;
            switch (type(typeAndOffsetAt)) {
                case 0:
                    if (UnsafeUtil.MEMORY_ACCESSOR.getDouble(j, obj) == 0.0d) {
                        return false;
                    }
                    break;
                case 1:
                    if (UnsafeUtil.MEMORY_ACCESSOR.getFloat(j, obj) == 0.0f) {
                        return false;
                    }
                    break;
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    if (UnsafeUtil.MEMORY_ACCESSOR.getLong(j, obj) == 0) {
                        return false;
                    }
                    break;
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    if (UnsafeUtil.MEMORY_ACCESSOR.getLong(j, obj) == 0) {
                        return false;
                    }
                    break;
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    if (UnsafeUtil.MEMORY_ACCESSOR.getInt(j, obj) == 0) {
                        return false;
                    }
                    break;
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    if (UnsafeUtil.MEMORY_ACCESSOR.getLong(j, obj) == 0) {
                        return false;
                    }
                    break;
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (UnsafeUtil.MEMORY_ACCESSOR.getInt(j, obj) == 0) {
                        return false;
                    }
                    break;
                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                    return UnsafeUtil.MEMORY_ACCESSOR.getBoolean(j, obj);
                case 8:
                    Object object = UnsafeUtil.MEMORY_ACCESSOR.getObject(j, obj);
                    if (object instanceof String) {
                        return !((String) object).isEmpty();
                    }
                    if (object instanceof ByteString$LiteralByteString) {
                        return !ByteString$LiteralByteString.EMPTY.equals(object);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (UnsafeUtil.MEMORY_ACCESSOR.getObject(j, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    return !ByteString$LiteralByteString.EMPTY.equals(UnsafeUtil.MEMORY_ACCESSOR.getObject(j, obj));
                case 11:
                    if (UnsafeUtil.MEMORY_ACCESSOR.getInt(j, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (UnsafeUtil.MEMORY_ACCESSOR.getInt(j, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (UnsafeUtil.MEMORY_ACCESSOR.getInt(j, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (UnsafeUtil.MEMORY_ACCESSOR.getLong(j, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (UnsafeUtil.MEMORY_ACCESSOR.getInt(j, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (UnsafeUtil.MEMORY_ACCESSOR.getLong(j, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (UnsafeUtil.MEMORY_ACCESSOR.getObject(j, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else {
            if ((UnsafeUtil.MEMORY_ACCESSOR.getInt(r6 & 1048575, obj) & (1 << (this.buffer[i + 2] >>> 20))) == 0) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.Schema
    public final boolean isInitialized(Object obj) {
        int i;
        boolean z;
        int i2 = -1;
        int i3 = 0;
        int i4 = 0;
        loop0: while (true) {
            boolean z2 = true;
            if (i3 >= this.checkInitializedCount) {
                return true;
            }
            int i5 = this.intArray[i3];
            int[] iArr = this.buffer;
            int i6 = iArr[i5];
            int typeAndOffsetAt = typeAndOffsetAt(i5);
            boolean z3 = this.proto3;
            if (!z3) {
                int i7 = iArr[i5 + 2];
                int i8 = i7 & 1048575;
                i = 1 << (i7 >>> 20);
                if (i8 != i2) {
                    i4 = UNSAFE.getInt(obj, i8);
                    i2 = i8;
                }
            } else {
                i = 0;
            }
            if ((268435456 & typeAndOffsetAt) != 0) {
                if (z3) {
                    z = isFieldPresent(i5, obj);
                } else if ((i4 & i) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    break;
                }
            }
            int type = type(typeAndOffsetAt);
            if (type != 9 && type != 17) {
                if (type != 27) {
                    if (type != 60 && type != 68) {
                        if (type != 49) {
                            if (type == 50) {
                                Object object = UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj);
                                this.mapFieldSchema.getClass();
                                MapFieldLite mapFieldLite = (MapFieldLite) object;
                                if (!mapFieldLite.isEmpty() && ((MapEntryLite) getMapFieldDefaultEntry(i5)).metadata.valueType.javaType == WireFormat$JavaType.MESSAGE) {
                                    Schema schema = null;
                                    for (Object obj2 : mapFieldLite.values()) {
                                        if (schema == null) {
                                            schema = Protobuf.INSTANCE.schemaFor(obj2.getClass());
                                        }
                                        if (!schema.isInitialized(obj2)) {
                                            break loop0;
                                        }
                                    }
                                }
                            } else {
                                continue;
                            }
                            i3++;
                        }
                    } else {
                        if (isOneofPresent(i6, i5, obj)) {
                            if (!getMessageFieldSchema(i5).isInitialized(UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj))) {
                                break;
                            }
                        } else {
                            continue;
                        }
                        i3++;
                    }
                }
                List list = (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj);
                if (list.isEmpty()) {
                    continue;
                } else {
                    Schema messageFieldSchema = getMessageFieldSchema(i5);
                    for (int i9 = 0; i9 < list.size(); i9++) {
                        if (!messageFieldSchema.isInitialized(list.get(i9))) {
                            break loop0;
                        }
                    }
                }
                i3++;
            } else {
                if (z3) {
                    z2 = isFieldPresent(i5, obj);
                } else if ((i & i4) == 0) {
                    z2 = false;
                }
                if (z2) {
                    if (!getMessageFieldSchema(i5).isInitialized(UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj))) {
                        break;
                    }
                } else {
                    continue;
                }
                i3++;
            }
        }
        return false;
    }

    public final boolean isOneofPresent(int i, int i2, Object obj) {
        if (UnsafeUtil.MEMORY_ACCESSOR.getInt(this.buffer[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.Schema
    public final void makeImmutable(Object obj) {
        int[] iArr;
        int i;
        int i2 = this.checkInitializedCount;
        while (true) {
            iArr = this.intArray;
            i = this.repeatedFieldOffsetStart;
            if (i2 >= i) {
                break;
            }
            long typeAndOffsetAt = typeAndOffsetAt(iArr[i2]) & 1048575;
            Object object = UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt, obj);
            if (object != null) {
                this.mapFieldSchema.getClass();
                ((MapFieldLite) object).isMutable = false;
                UnsafeUtil.putObject(typeAndOffsetAt, obj, object);
            }
            i2++;
        }
        int length = iArr.length;
        while (i < length) {
            this.listFieldSchema.makeImmutableListAt(iArr[i], obj);
            i++;
        }
        this.unknownFieldSchema.getClass();
        ((GeneratedMessageLite) obj).unknownFields.isMutable = false;
    }

    @Override // androidx.datastore.preferences.protobuf.Schema
    public final void mergeFrom(GeneratedMessageLite generatedMessageLite, GeneratedMessageLite generatedMessageLite2) {
        GeneratedMessageLite generatedMessageLite3;
        generatedMessageLite2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.buffer;
            if (i < iArr.length) {
                int typeAndOffsetAt = typeAndOffsetAt(i);
                long j = 1048575 & typeAndOffsetAt;
                int i2 = iArr[i];
                switch (type(typeAndOffsetAt)) {
                    case 0:
                        if (isFieldPresent(i, generatedMessageLite2)) {
                            UnsafeUtil.MemoryAccessor memoryAccessor = UnsafeUtil.MEMORY_ACCESSOR;
                            generatedMessageLite3 = generatedMessageLite;
                            memoryAccessor.putDouble(generatedMessageLite3, j, memoryAccessor.getDouble(j, generatedMessageLite2));
                            setFieldPresent(i, generatedMessageLite3);
                            break;
                        }
                        break;
                    case 1:
                        if (isFieldPresent(i, generatedMessageLite2)) {
                            UnsafeUtil.MemoryAccessor memoryAccessor2 = UnsafeUtil.MEMORY_ACCESSOR;
                            memoryAccessor2.putFloat(generatedMessageLite, j, memoryAccessor2.getFloat(j, generatedMessageLite2));
                            setFieldPresent(i, generatedMessageLite);
                            break;
                        }
                        break;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        if (isFieldPresent(i, generatedMessageLite2)) {
                            UnsafeUtil.putLong(generatedMessageLite, j, UnsafeUtil.MEMORY_ACCESSOR.getLong(j, generatedMessageLite2));
                            setFieldPresent(i, generatedMessageLite);
                            break;
                        }
                        break;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        if (isFieldPresent(i, generatedMessageLite2)) {
                            UnsafeUtil.putLong(generatedMessageLite, j, UnsafeUtil.MEMORY_ACCESSOR.getLong(j, generatedMessageLite2));
                            setFieldPresent(i, generatedMessageLite);
                            break;
                        }
                        break;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        if (isFieldPresent(i, generatedMessageLite2)) {
                            UnsafeUtil.putInt(generatedMessageLite, j, UnsafeUtil.MEMORY_ACCESSOR.getInt(j, generatedMessageLite2));
                            setFieldPresent(i, generatedMessageLite);
                            break;
                        }
                        break;
                    case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                        if (isFieldPresent(i, generatedMessageLite2)) {
                            UnsafeUtil.putLong(generatedMessageLite, j, UnsafeUtil.MEMORY_ACCESSOR.getLong(j, generatedMessageLite2));
                            setFieldPresent(i, generatedMessageLite);
                            break;
                        }
                        break;
                    case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                        if (isFieldPresent(i, generatedMessageLite2)) {
                            UnsafeUtil.putInt(generatedMessageLite, j, UnsafeUtil.MEMORY_ACCESSOR.getInt(j, generatedMessageLite2));
                            setFieldPresent(i, generatedMessageLite);
                            break;
                        }
                        break;
                    case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                        if (isFieldPresent(i, generatedMessageLite2)) {
                            UnsafeUtil.MemoryAccessor memoryAccessor3 = UnsafeUtil.MEMORY_ACCESSOR;
                            memoryAccessor3.putBoolean(generatedMessageLite, j, memoryAccessor3.getBoolean(j, generatedMessageLite2));
                            setFieldPresent(i, generatedMessageLite);
                            break;
                        }
                        break;
                    case 8:
                        if (isFieldPresent(i, generatedMessageLite2)) {
                            UnsafeUtil.putObject(j, generatedMessageLite, UnsafeUtil.MEMORY_ACCESSOR.getObject(j, generatedMessageLite2));
                            setFieldPresent(i, generatedMessageLite);
                            break;
                        }
                        break;
                    case 9:
                        mergeMessage(generatedMessageLite, i, generatedMessageLite2);
                        break;
                    case 10:
                        if (isFieldPresent(i, generatedMessageLite2)) {
                            UnsafeUtil.putObject(j, generatedMessageLite, UnsafeUtil.MEMORY_ACCESSOR.getObject(j, generatedMessageLite2));
                            setFieldPresent(i, generatedMessageLite);
                            break;
                        }
                        break;
                    case 11:
                        if (isFieldPresent(i, generatedMessageLite2)) {
                            UnsafeUtil.putInt(generatedMessageLite, j, UnsafeUtil.MEMORY_ACCESSOR.getInt(j, generatedMessageLite2));
                            setFieldPresent(i, generatedMessageLite);
                            break;
                        }
                        break;
                    case 12:
                        if (isFieldPresent(i, generatedMessageLite2)) {
                            UnsafeUtil.putInt(generatedMessageLite, j, UnsafeUtil.MEMORY_ACCESSOR.getInt(j, generatedMessageLite2));
                            setFieldPresent(i, generatedMessageLite);
                            break;
                        }
                        break;
                    case 13:
                        if (isFieldPresent(i, generatedMessageLite2)) {
                            UnsafeUtil.putInt(generatedMessageLite, j, UnsafeUtil.MEMORY_ACCESSOR.getInt(j, generatedMessageLite2));
                            setFieldPresent(i, generatedMessageLite);
                            break;
                        }
                        break;
                    case 14:
                        if (isFieldPresent(i, generatedMessageLite2)) {
                            UnsafeUtil.putLong(generatedMessageLite, j, UnsafeUtil.MEMORY_ACCESSOR.getLong(j, generatedMessageLite2));
                            setFieldPresent(i, generatedMessageLite);
                            break;
                        }
                        break;
                    case 15:
                        if (isFieldPresent(i, generatedMessageLite2)) {
                            UnsafeUtil.putInt(generatedMessageLite, j, UnsafeUtil.MEMORY_ACCESSOR.getInt(j, generatedMessageLite2));
                            setFieldPresent(i, generatedMessageLite);
                            break;
                        }
                        break;
                    case 16:
                        if (isFieldPresent(i, generatedMessageLite2)) {
                            UnsafeUtil.putLong(generatedMessageLite, j, UnsafeUtil.MEMORY_ACCESSOR.getLong(j, generatedMessageLite2));
                            setFieldPresent(i, generatedMessageLite);
                            break;
                        }
                        break;
                    case 17:
                        mergeMessage(generatedMessageLite, i, generatedMessageLite2);
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        this.listFieldSchema.mergeListsAt(j, generatedMessageLite, generatedMessageLite2);
                        break;
                    case 50:
                        Class cls = SchemaUtil.GENERATED_MESSAGE_CLASS;
                        UnsafeUtil.MemoryAccessor memoryAccessor4 = UnsafeUtil.MEMORY_ACCESSOR;
                        Object object = memoryAccessor4.getObject(j, generatedMessageLite);
                        Object object2 = memoryAccessor4.getObject(j, generatedMessageLite2);
                        this.mapFieldSchema.getClass();
                        UnsafeUtil.putObject(j, generatedMessageLite, MapFieldSchemaLite.mergeFrom(object, object2));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                        if (isOneofPresent(i2, i, generatedMessageLite2)) {
                            UnsafeUtil.putObject(j, generatedMessageLite, UnsafeUtil.MEMORY_ACCESSOR.getObject(j, generatedMessageLite2));
                            setOneofPresent(i2, i, generatedMessageLite);
                            break;
                        }
                        break;
                    case 60:
                        mergeOneofMessage(generatedMessageLite, i, generatedMessageLite2);
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (isOneofPresent(i2, i, generatedMessageLite2)) {
                            UnsafeUtil.putObject(j, generatedMessageLite, UnsafeUtil.MEMORY_ACCESSOR.getObject(j, generatedMessageLite2));
                            setOneofPresent(i2, i, generatedMessageLite);
                            break;
                        }
                        break;
                    case 68:
                        mergeOneofMessage(generatedMessageLite, i, generatedMessageLite2);
                        break;
                }
                generatedMessageLite3 = generatedMessageLite;
                i += 3;
                generatedMessageLite = generatedMessageLite3;
            } else {
                GeneratedMessageLite generatedMessageLite4 = generatedMessageLite;
                if (this.proto3) {
                    return;
                }
                SchemaUtil.mergeUnknownFields(this.unknownFieldSchema, generatedMessageLite4, generatedMessageLite2);
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009b, code lost:
    
        r10.put(r3, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009e, code lost:
    
        r0.popLimit(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a1, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mergeMap(Object obj, int i, Object obj2, ExtensionRegistryLite extensionRegistryLite, CircularArray circularArray) {
        long typeAndOffsetAt = typeAndOffsetAt(i) & 1048575;
        Object object = UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt, obj);
        MapFieldSchemaLite mapFieldSchemaLite = this.mapFieldSchema;
        if (object == null) {
            mapFieldSchemaLite.getClass();
            object = MapFieldLite.EMPTY_MAP_FIELD.mutableCopy();
            UnsafeUtil.putObject(typeAndOffsetAt, obj, object);
        } else {
            mapFieldSchemaLite.getClass();
            if (!((MapFieldLite) object).isMutable) {
                MapFieldLite mutableCopy = MapFieldLite.EMPTY_MAP_FIELD.mutableCopy();
                MapFieldSchemaLite.mergeFrom(mutableCopy, object);
                UnsafeUtil.putObject(typeAndOffsetAt, obj, mutableCopy);
                object = mutableCopy;
            }
        }
        mapFieldSchemaLite.getClass();
        MapFieldLite mapFieldLite = (MapFieldLite) object;
        MapEntryLite.Metadata metadata = ((MapEntryLite) obj2).metadata;
        circularArray.requireWireType$1(2);
        CodedInputStream$StreamDecoder codedInputStream$StreamDecoder = (CodedInputStream$StreamDecoder) circularArray.elements;
        int pushLimit = codedInputStream$StreamDecoder.pushLimit(codedInputStream$StreamDecoder.readUInt32());
        Object obj3 = metadata.defaultValue;
        Object obj4 = "";
        Object obj5 = obj3;
        while (true) {
            try {
                int fieldNumber = circularArray.getFieldNumber();
                if (fieldNumber == Integer.MAX_VALUE || codedInputStream$StreamDecoder.isAtEnd()) {
                    break;
                }
                if (fieldNumber != 1) {
                    if (fieldNumber != 2) {
                        try {
                            if (!circularArray.skipField()) {
                                throw new IOException("Unable to parse map entry.");
                                break;
                            }
                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                            if (!circularArray.skipField()) {
                                throw new IOException("Unable to parse map entry.");
                            }
                        }
                    } else {
                        obj5 = circularArray.readField$1(metadata.valueType, obj3.getClass(), extensionRegistryLite);
                    }
                } else {
                    obj4 = circularArray.readField$1(metadata.keyType, null, null);
                }
            } catch (Throwable th) {
                codedInputStream$StreamDecoder.popLimit(pushLimit);
                throw th;
            }
        }
    }

    public final void mergeMessage(Object obj, int i, Object obj2) {
        long typeAndOffsetAt = typeAndOffsetAt(i) & 1048575;
        if (isFieldPresent(i, obj2)) {
            UnsafeUtil.MemoryAccessor memoryAccessor = UnsafeUtil.MEMORY_ACCESSOR;
            Object object = memoryAccessor.getObject(typeAndOffsetAt, obj);
            Object object2 = memoryAccessor.getObject(typeAndOffsetAt, obj2);
            if (object != null && object2 != null) {
                UnsafeUtil.putObject(typeAndOffsetAt, obj, Internal.mergeMessage(object, object2));
                setFieldPresent(i, obj);
            } else if (object2 != null) {
                UnsafeUtil.putObject(typeAndOffsetAt, obj, object2);
                setFieldPresent(i, obj);
            }
        }
    }

    public final void mergeOneofMessage(Object obj, int i, Object obj2) {
        int typeAndOffsetAt = typeAndOffsetAt(i);
        int i2 = this.buffer[i];
        long j = typeAndOffsetAt & 1048575;
        if (isOneofPresent(i2, i, obj2)) {
            UnsafeUtil.MemoryAccessor memoryAccessor = UnsafeUtil.MEMORY_ACCESSOR;
            Object object = memoryAccessor.getObject(j, obj);
            Object object2 = memoryAccessor.getObject(j, obj2);
            if (object != null && object2 != null) {
                UnsafeUtil.putObject(j, obj, Internal.mergeMessage(object, object2));
                setOneofPresent(i2, i, obj);
            } else if (object2 != null) {
                UnsafeUtil.putObject(j, obj, object2);
                setOneofPresent(i2, i, obj);
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Schema
    public final Object newInstance() {
        this.newInstanceSchema.getClass();
        return ((GeneratedMessageLite) this.defaultInstance).dynamicMethod(4);
    }

    public final void readMessageList(Object obj, int i, CircularArray circularArray, Schema schema, ExtensionRegistryLite extensionRegistryLite) {
        int readTag;
        List mutableListAt = this.listFieldSchema.mutableListAt(i & 1048575, obj);
        CodedInputStream$StreamDecoder codedInputStream$StreamDecoder = (CodedInputStream$StreamDecoder) circularArray.elements;
        int i2 = circularArray.head;
        if ((i2 & 7) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            mutableListAt.add(circularArray.readMessage$1(schema, extensionRegistryLite));
            if (!codedInputStream$StreamDecoder.isAtEnd() && circularArray.capacityBitmask == 0) {
                readTag = codedInputStream$StreamDecoder.readTag();
            } else {
                return;
            }
        } while (readTag == i2);
        circularArray.capacityBitmask = readTag;
    }

    public final void readString(Object obj, int i, CircularArray circularArray) {
        if ((536870912 & i) != 0) {
            UnsafeUtil.putObject(i & 1048575, obj, circularArray.readStringRequireUtf8());
        } else if (this.lite) {
            UnsafeUtil.putObject(i & 1048575, obj, circularArray.readString());
        } else {
            UnsafeUtil.putObject(i & 1048575, obj, circularArray.readBytes());
        }
    }

    public final void setFieldPresent(int i, Object obj) {
        if (this.proto3) {
            return;
        }
        int i2 = this.buffer[i + 2];
        long j = i2 & 1048575;
        UnsafeUtil.putInt(obj, j, UnsafeUtil.MEMORY_ACCESSOR.getInt(j, obj) | (1 << (i2 >>> 20)));
    }

    public final void setOneofPresent(int i, int i2, Object obj) {
        UnsafeUtil.putInt(obj, this.buffer[i2 + 2] & 1048575, i);
    }

    public final int typeAndOffsetAt(int i) {
        return this.buffer[i + 1];
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x0046. Please report as an issue. */
    public final void writeFieldsInAscendingOrderProto2(Object obj, ManifestSchemaFactory manifestSchemaFactory) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        int[] iArr = this.buffer;
        int length = iArr.length;
        Unsafe unsafe = UNSAFE;
        int i5 = -1;
        int i6 = 0;
        for (int i7 = 0; i7 < length; i7 = i4 + 3) {
            int typeAndOffsetAt = typeAndOffsetAt(i7);
            int i8 = iArr[i7];
            int type = type(typeAndOffsetAt);
            if (!this.proto3 && type <= 17) {
                int i9 = iArr[i7 + 2];
                i2 = 1048575;
                int i10 = i9 & 1048575;
                i = i7;
                if (i10 != i5) {
                    i6 = unsafe.getInt(obj, i10);
                    i5 = i10;
                }
                i3 = 1 << (i9 >>> 20);
            } else {
                i = i7;
                i2 = 1048575;
                i3 = 0;
            }
            long j = typeAndOffsetAt & i2;
            switch (type) {
                case 0:
                    i4 = i;
                    if ((i3 & i6) != 0) {
                        double d = UnsafeUtil.MEMORY_ACCESSOR.getDouble(j, obj);
                        CodedOutputStream$OutputStreamEncoder codedOutputStream$OutputStreamEncoder = (CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory;
                        codedOutputStream$OutputStreamEncoder.getClass();
                        codedOutputStream$OutputStreamEncoder.writeFixed64(i8, Double.doubleToRawLongBits(d));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    i4 = i;
                    if ((i3 & i6) != 0) {
                        float f = UnsafeUtil.MEMORY_ACCESSOR.getFloat(j, obj);
                        CodedOutputStream$OutputStreamEncoder codedOutputStream$OutputStreamEncoder2 = (CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory;
                        codedOutputStream$OutputStreamEncoder2.getClass();
                        codedOutputStream$OutputStreamEncoder2.writeFixed32(i8, Float.floatToRawIntBits(f));
                        break;
                    } else {
                        break;
                    }
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    i4 = i;
                    if ((i3 & i6) != 0) {
                        ((CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory).writeUInt64(i8, unsafe.getLong(obj, j));
                        break;
                    } else {
                        break;
                    }
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    i4 = i;
                    if ((i3 & i6) != 0) {
                        ((CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory).writeUInt64(i8, unsafe.getLong(obj, j));
                        break;
                    } else {
                        break;
                    }
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    i4 = i;
                    if ((i3 & i6) != 0) {
                        ((CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory).writeInt32(i8, unsafe.getInt(obj, j));
                        break;
                    } else {
                        break;
                    }
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    i4 = i;
                    if ((i3 & i6) != 0) {
                        ((CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory).writeFixed64(i8, unsafe.getLong(obj, j));
                        break;
                    } else {
                        break;
                    }
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    i4 = i;
                    if ((i3 & i6) != 0) {
                        ((CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory).writeFixed32(i8, unsafe.getInt(obj, j));
                        break;
                    } else {
                        break;
                    }
                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                    i4 = i;
                    if ((i3 & i6) != 0) {
                        ((CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory).writeBool(i8, UnsafeUtil.MEMORY_ACCESSOR.getBoolean(j, obj));
                        break;
                    } else {
                        break;
                    }
                case 8:
                    i4 = i;
                    if ((i3 & i6) != 0) {
                        writeString(i8, unsafe.getObject(obj, j), manifestSchemaFactory);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    i4 = i;
                    if ((i3 & i6) != 0) {
                        ((CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory).writeMessage(i8, (AbstractMessageLite) unsafe.getObject(obj, j), getMessageFieldSchema(i4));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    i4 = i;
                    if ((i3 & i6) != 0) {
                        manifestSchemaFactory.writeBytes(i8, (ByteString$LiteralByteString) unsafe.getObject(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 11:
                    i4 = i;
                    if ((i3 & i6) != 0) {
                        ((CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory).writeUInt32(i8, unsafe.getInt(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 12:
                    i4 = i;
                    if ((i3 & i6) != 0) {
                        ((CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory).writeInt32(i8, unsafe.getInt(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 13:
                    i4 = i;
                    if ((i3 & i6) != 0) {
                        ((CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory).writeFixed32(i8, unsafe.getInt(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 14:
                    i4 = i;
                    if ((i3 & i6) != 0) {
                        ((CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory).writeFixed64(i8, unsafe.getLong(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 15:
                    i4 = i;
                    if ((i3 & i6) != 0) {
                        int i11 = unsafe.getInt(obj, j);
                        ((CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory).writeUInt32(i8, (i11 >> 31) ^ (i11 << 1));
                        break;
                    } else {
                        break;
                    }
                case 16:
                    i4 = i;
                    if ((i3 & i6) != 0) {
                        long j2 = unsafe.getLong(obj, j);
                        ((CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory).writeUInt64(i8, (j2 >> 63) ^ (j2 << 1));
                        break;
                    } else {
                        break;
                    }
                case 17:
                    i4 = i;
                    if ((i3 & i6) != 0) {
                        manifestSchemaFactory.writeGroup(i8, unsafe.getObject(obj, j), getMessageFieldSchema(i4));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    i4 = i;
                    SchemaUtil.writeDoubleList(iArr[i4], (List) unsafe.getObject(obj, j), manifestSchemaFactory, false);
                    break;
                case 19:
                    i4 = i;
                    SchemaUtil.writeFloatList(iArr[i4], (List) unsafe.getObject(obj, j), manifestSchemaFactory, false);
                    break;
                case 20:
                    i4 = i;
                    SchemaUtil.writeInt64List(iArr[i4], (List) unsafe.getObject(obj, j), manifestSchemaFactory, false);
                    break;
                case 21:
                    i4 = i;
                    SchemaUtil.writeUInt64List(iArr[i4], (List) unsafe.getObject(obj, j), manifestSchemaFactory, false);
                    break;
                case 22:
                    i4 = i;
                    SchemaUtil.writeInt32List(iArr[i4], (List) unsafe.getObject(obj, j), manifestSchemaFactory, false);
                    break;
                case 23:
                    i4 = i;
                    SchemaUtil.writeFixed64List(iArr[i4], (List) unsafe.getObject(obj, j), manifestSchemaFactory, false);
                    break;
                case 24:
                    i4 = i;
                    SchemaUtil.writeFixed32List(iArr[i4], (List) unsafe.getObject(obj, j), manifestSchemaFactory, false);
                    break;
                case 25:
                    i4 = i;
                    SchemaUtil.writeBoolList(iArr[i4], (List) unsafe.getObject(obj, j), manifestSchemaFactory, false);
                    break;
                case 26:
                    i4 = i;
                    SchemaUtil.writeStringList(iArr[i4], (List) unsafe.getObject(obj, j), manifestSchemaFactory);
                    break;
                case 27:
                    i4 = i;
                    SchemaUtil.writeMessageList(iArr[i4], (List) unsafe.getObject(obj, j), manifestSchemaFactory, getMessageFieldSchema(i4));
                    break;
                case 28:
                    i4 = i;
                    SchemaUtil.writeBytesList(iArr[i4], (List) unsafe.getObject(obj, j), manifestSchemaFactory);
                    break;
                case 29:
                    i4 = i;
                    z = false;
                    SchemaUtil.writeUInt32List(iArr[i4], (List) unsafe.getObject(obj, j), manifestSchemaFactory, false);
                    break;
                case 30:
                    i4 = i;
                    z = false;
                    SchemaUtil.writeEnumList(iArr[i4], (List) unsafe.getObject(obj, j), manifestSchemaFactory, false);
                    break;
                case 31:
                    i4 = i;
                    z = false;
                    SchemaUtil.writeSFixed32List(iArr[i4], (List) unsafe.getObject(obj, j), manifestSchemaFactory, false);
                    break;
                case 32:
                    i4 = i;
                    z = false;
                    SchemaUtil.writeSFixed64List(iArr[i4], (List) unsafe.getObject(obj, j), manifestSchemaFactory, false);
                    break;
                case 33:
                    i4 = i;
                    z = false;
                    SchemaUtil.writeSInt32List(iArr[i4], (List) unsafe.getObject(obj, j), manifestSchemaFactory, false);
                    break;
                case 34:
                    i4 = i;
                    z = false;
                    SchemaUtil.writeSInt64List(iArr[i4], (List) unsafe.getObject(obj, j), manifestSchemaFactory, false);
                    break;
                case 35:
                    i4 = i;
                    SchemaUtil.writeDoubleList(iArr[i4], (List) unsafe.getObject(obj, j), manifestSchemaFactory, true);
                    break;
                case 36:
                    i4 = i;
                    SchemaUtil.writeFloatList(iArr[i4], (List) unsafe.getObject(obj, j), manifestSchemaFactory, true);
                    break;
                case 37:
                    i4 = i;
                    SchemaUtil.writeInt64List(iArr[i4], (List) unsafe.getObject(obj, j), manifestSchemaFactory, true);
                    break;
                case 38:
                    i4 = i;
                    SchemaUtil.writeUInt64List(iArr[i4], (List) unsafe.getObject(obj, j), manifestSchemaFactory, true);
                    break;
                case 39:
                    i4 = i;
                    SchemaUtil.writeInt32List(iArr[i4], (List) unsafe.getObject(obj, j), manifestSchemaFactory, true);
                    break;
                case 40:
                    i4 = i;
                    SchemaUtil.writeFixed64List(iArr[i4], (List) unsafe.getObject(obj, j), manifestSchemaFactory, true);
                    break;
                case 41:
                    i4 = i;
                    SchemaUtil.writeFixed32List(iArr[i4], (List) unsafe.getObject(obj, j), manifestSchemaFactory, true);
                    break;
                case 42:
                    i4 = i;
                    SchemaUtil.writeBoolList(iArr[i4], (List) unsafe.getObject(obj, j), manifestSchemaFactory, true);
                    break;
                case 43:
                    i4 = i;
                    SchemaUtil.writeUInt32List(iArr[i4], (List) unsafe.getObject(obj, j), manifestSchemaFactory, true);
                    break;
                case 44:
                    i4 = i;
                    SchemaUtil.writeEnumList(iArr[i4], (List) unsafe.getObject(obj, j), manifestSchemaFactory, true);
                    break;
                case 45:
                    i4 = i;
                    SchemaUtil.writeSFixed32List(iArr[i4], (List) unsafe.getObject(obj, j), manifestSchemaFactory, true);
                    break;
                case 46:
                    i4 = i;
                    SchemaUtil.writeSFixed64List(iArr[i4], (List) unsafe.getObject(obj, j), manifestSchemaFactory, true);
                    break;
                case 47:
                    i4 = i;
                    SchemaUtil.writeSInt32List(iArr[i4], (List) unsafe.getObject(obj, j), manifestSchemaFactory, true);
                    break;
                case 48:
                    i4 = i;
                    SchemaUtil.writeSInt64List(iArr[i4], (List) unsafe.getObject(obj, j), manifestSchemaFactory, true);
                    break;
                case 49:
                    i4 = i;
                    SchemaUtil.writeGroupList(iArr[i4], (List) unsafe.getObject(obj, j), manifestSchemaFactory, getMessageFieldSchema(i4));
                    break;
                case 50:
                    i4 = i;
                    writeMapHelper(manifestSchemaFactory, i8, unsafe.getObject(obj, j), i4);
                    break;
                case 51:
                    i4 = i;
                    if (isOneofPresent(i8, i4, obj)) {
                        double doubleValue = ((Double) UnsafeUtil.MEMORY_ACCESSOR.getObject(j, obj)).doubleValue();
                        CodedOutputStream$OutputStreamEncoder codedOutputStream$OutputStreamEncoder3 = (CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory;
                        codedOutputStream$OutputStreamEncoder3.getClass();
                        codedOutputStream$OutputStreamEncoder3.writeFixed64(i8, Double.doubleToRawLongBits(doubleValue));
                    }
                    break;
                case 52:
                    i4 = i;
                    if (isOneofPresent(i8, i4, obj)) {
                        float floatValue = ((Float) UnsafeUtil.MEMORY_ACCESSOR.getObject(j, obj)).floatValue();
                        CodedOutputStream$OutputStreamEncoder codedOutputStream$OutputStreamEncoder4 = (CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory;
                        codedOutputStream$OutputStreamEncoder4.getClass();
                        codedOutputStream$OutputStreamEncoder4.writeFixed32(i8, Float.floatToRawIntBits(floatValue));
                    }
                    break;
                case 53:
                    i4 = i;
                    if (isOneofPresent(i8, i4, obj)) {
                        ((CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory).writeUInt64(i8, oneofLongAt(j, obj));
                    }
                    break;
                case 54:
                    i4 = i;
                    if (isOneofPresent(i8, i4, obj)) {
                        ((CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory).writeUInt64(i8, oneofLongAt(j, obj));
                    }
                    break;
                case 55:
                    i4 = i;
                    if (isOneofPresent(i8, i4, obj)) {
                        ((CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory).writeInt32(i8, oneofIntAt(j, obj));
                    }
                    break;
                case 56:
                    i4 = i;
                    if (isOneofPresent(i8, i4, obj)) {
                        ((CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory).writeFixed64(i8, oneofLongAt(j, obj));
                    }
                    break;
                case 57:
                    i4 = i;
                    if (isOneofPresent(i8, i4, obj)) {
                        ((CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory).writeFixed32(i8, oneofIntAt(j, obj));
                    }
                    break;
                case 58:
                    i4 = i;
                    if (isOneofPresent(i8, i4, obj)) {
                        ((CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory).writeBool(i8, ((Boolean) UnsafeUtil.MEMORY_ACCESSOR.getObject(j, obj)).booleanValue());
                    }
                    break;
                case 59:
                    i4 = i;
                    if (isOneofPresent(i8, i4, obj)) {
                        writeString(i8, unsafe.getObject(obj, j), manifestSchemaFactory);
                    }
                    break;
                case 60:
                    i4 = i;
                    if (isOneofPresent(i8, i4, obj)) {
                        ((CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory).writeMessage(i8, (AbstractMessageLite) unsafe.getObject(obj, j), getMessageFieldSchema(i4));
                    }
                    break;
                case 61:
                    i4 = i;
                    if (isOneofPresent(i8, i4, obj)) {
                        manifestSchemaFactory.writeBytes(i8, (ByteString$LiteralByteString) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    i4 = i;
                    if (isOneofPresent(i8, i4, obj)) {
                        ((CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory).writeUInt32(i8, oneofIntAt(j, obj));
                    }
                    break;
                case 63:
                    i4 = i;
                    if (isOneofPresent(i8, i4, obj)) {
                        ((CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory).writeInt32(i8, oneofIntAt(j, obj));
                    }
                    break;
                case 64:
                    i4 = i;
                    if (isOneofPresent(i8, i4, obj)) {
                        ((CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory).writeFixed32(i8, oneofIntAt(j, obj));
                    }
                    break;
                case 65:
                    i4 = i;
                    if (isOneofPresent(i8, i4, obj)) {
                        ((CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory).writeFixed64(i8, oneofLongAt(j, obj));
                    }
                    break;
                case 66:
                    i4 = i;
                    if (isOneofPresent(i8, i4, obj)) {
                        int oneofIntAt = oneofIntAt(j, obj);
                        ((CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory).writeUInt32(i8, (oneofIntAt >> 31) ^ (oneofIntAt << 1));
                    }
                    break;
                case 67:
                    i4 = i;
                    if (isOneofPresent(i8, i4, obj)) {
                        long oneofLongAt = oneofLongAt(j, obj);
                        ((CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory).writeUInt64(i8, (oneofLongAt >> 63) ^ (oneofLongAt << 1));
                    }
                    break;
                case 68:
                    i4 = i;
                    if (isOneofPresent(i8, i4, obj)) {
                        manifestSchemaFactory.writeGroup(i8, unsafe.getObject(obj, j), getMessageFieldSchema(i4));
                    }
                    break;
                default:
                    i4 = i;
                    break;
            }
        }
        this.unknownFieldSchema.getClass();
        ((GeneratedMessageLite) obj).unknownFields.writeTo(manifestSchemaFactory);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x005f. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x0145. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:14:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0148 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void writeMapHelper(ManifestSchemaFactory manifestSchemaFactory, int i, Object obj, int i2) {
        int computeUInt64SizeNoTag;
        int size;
        int computeUInt32SizeNoTag;
        int size2;
        int computeUInt32SizeNoTag2;
        if (obj != null) {
            Object mapFieldDefaultEntry = getMapFieldDefaultEntry(i2);
            this.mapFieldSchema.getClass();
            MapEntryLite.Metadata metadata = ((MapEntryLite) mapFieldDefaultEntry).metadata;
            WireFormat$FieldType wireFormat$FieldType = metadata.valueType;
            WireFormat$FieldType wireFormat$FieldType2 = metadata.keyType;
            CodedOutputStream$OutputStreamEncoder codedOutputStream$OutputStreamEncoder = (CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory;
            codedOutputStream$OutputStreamEncoder.getClass();
            for (Map.Entry entry : ((MapFieldLite) obj).entrySet()) {
                codedOutputStream$OutputStreamEncoder.writeTag(i, 2);
                Object key = entry.getKey();
                Object value = entry.getValue();
                int i3 = FieldSet.$r8$clinit;
                int computeTagSize = CodedOutputStream$OutputStreamEncoder.computeTagSize(1);
                WireFormat$FieldType.AnonymousClass2 anonymousClass2 = WireFormat$FieldType.GROUP;
                if (wireFormat$FieldType2 == anonymousClass2) {
                    computeTagSize *= 2;
                }
                int i4 = 8;
                switch (wireFormat$FieldType2.ordinal()) {
                    case 0:
                        ((Double) key).getClass();
                        computeUInt64SizeNoTag = 8;
                        int i5 = computeUInt64SizeNoTag + computeTagSize;
                        int computeTagSize2 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                        if (wireFormat$FieldType == anonymousClass2) {
                            computeTagSize2 *= 2;
                        }
                        switch (wireFormat$FieldType.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                codedOutputStream$OutputStreamEncoder.writeUInt32NoTag(i4 + computeTagSize2 + i5);
                                Object key2 = entry.getKey();
                                Object value2 = entry.getValue();
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType2, 1, key2);
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType, 2, value2);
                            case 1:
                                ((Float) value).getClass();
                                i4 = 4;
                                codedOutputStream$OutputStreamEncoder.writeUInt32NoTag(i4 + computeTagSize2 + i5);
                                Object key22 = entry.getKey();
                                Object value22 = entry.getValue();
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType2, 1, key22);
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType, 2, value22);
                            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                                i4 = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag(((Long) value).longValue());
                                codedOutputStream$OutputStreamEncoder.writeUInt32NoTag(i4 + computeTagSize2 + i5);
                                Object key222 = entry.getKey();
                                Object value222 = entry.getValue();
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType2, 1, key222);
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType, 2, value222);
                            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                                i4 = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag(((Long) value).longValue());
                                codedOutputStream$OutputStreamEncoder.writeUInt32NoTag(i4 + computeTagSize2 + i5);
                                Object key2222 = entry.getKey();
                                Object value2222 = entry.getValue();
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType2, 1, key2222);
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType, 2, value2222);
                            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                                i4 = CodedOutputStream$OutputStreamEncoder.computeInt32SizeNoTag(((Integer) value).intValue());
                                codedOutputStream$OutputStreamEncoder.writeUInt32NoTag(i4 + computeTagSize2 + i5);
                                Object key22222 = entry.getKey();
                                Object value22222 = entry.getValue();
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType2, 1, key22222);
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType, 2, value22222);
                            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                                ((Long) value).getClass();
                                codedOutputStream$OutputStreamEncoder.writeUInt32NoTag(i4 + computeTagSize2 + i5);
                                Object key222222 = entry.getKey();
                                Object value222222 = entry.getValue();
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType2, 1, key222222);
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType, 2, value222222);
                            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                                ((Integer) value).getClass();
                                i4 = 4;
                                codedOutputStream$OutputStreamEncoder.writeUInt32NoTag(i4 + computeTagSize2 + i5);
                                Object key2222222 = entry.getKey();
                                Object value2222222 = entry.getValue();
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType2, 1, key2222222);
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType, 2, value2222222);
                            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                i4 = 1;
                                codedOutputStream$OutputStreamEncoder.writeUInt32NoTag(i4 + computeTagSize2 + i5);
                                Object key22222222 = entry.getKey();
                                Object value22222222 = entry.getValue();
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType2, 1, key22222222);
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType, 2, value22222222);
                            case 8:
                                if (value instanceof ByteString$LiteralByteString) {
                                    size2 = ((ByteString$LiteralByteString) value).size();
                                    computeUInt32SizeNoTag2 = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(size2);
                                    i4 = computeUInt32SizeNoTag2 + size2;
                                    codedOutputStream$OutputStreamEncoder.writeUInt32NoTag(i4 + computeTagSize2 + i5);
                                    Object key222222222 = entry.getKey();
                                    Object value222222222 = entry.getValue();
                                    FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType2, 1, key222222222);
                                    FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType, 2, value222222222);
                                } else {
                                    i4 = CodedOutputStream$OutputStreamEncoder.computeStringSizeNoTag((String) value);
                                    codedOutputStream$OutputStreamEncoder.writeUInt32NoTag(i4 + computeTagSize2 + i5);
                                    Object key2222222222 = entry.getKey();
                                    Object value2222222222 = entry.getValue();
                                    FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType2, 1, key2222222222);
                                    FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType, 2, value2222222222);
                                }
                            case 9:
                                i4 = ((AbstractMessageLite) value).getSerializedSize();
                                codedOutputStream$OutputStreamEncoder.writeUInt32NoTag(i4 + computeTagSize2 + i5);
                                Object key22222222222 = entry.getKey();
                                Object value22222222222 = entry.getValue();
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType2, 1, key22222222222);
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType, 2, value22222222222);
                            case 10:
                                size2 = ((AbstractMessageLite) value).getSerializedSize();
                                computeUInt32SizeNoTag2 = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(size2);
                                i4 = computeUInt32SizeNoTag2 + size2;
                                codedOutputStream$OutputStreamEncoder.writeUInt32NoTag(i4 + computeTagSize2 + i5);
                                Object key222222222222 = entry.getKey();
                                Object value222222222222 = entry.getValue();
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType2, 1, key222222222222);
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType, 2, value222222222222);
                            case 11:
                                if (value instanceof ByteString$LiteralByteString) {
                                    size2 = ((ByteString$LiteralByteString) value).size();
                                    computeUInt32SizeNoTag2 = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(size2);
                                } else {
                                    size2 = ((byte[]) value).length;
                                    computeUInt32SizeNoTag2 = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(size2);
                                }
                                i4 = computeUInt32SizeNoTag2 + size2;
                                codedOutputStream$OutputStreamEncoder.writeUInt32NoTag(i4 + computeTagSize2 + i5);
                                Object key2222222222222 = entry.getKey();
                                Object value2222222222222 = entry.getValue();
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType2, 1, key2222222222222);
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType, 2, value2222222222222);
                            case 12:
                                i4 = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(((Integer) value).intValue());
                                codedOutputStream$OutputStreamEncoder.writeUInt32NoTag(i4 + computeTagSize2 + i5);
                                Object key22222222222222 = entry.getKey();
                                Object value22222222222222 = entry.getValue();
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType2, 1, key22222222222222);
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType, 2, value22222222222222);
                            case 13:
                                i4 = CodedOutputStream$OutputStreamEncoder.computeInt32SizeNoTag(((Integer) value).intValue());
                                codedOutputStream$OutputStreamEncoder.writeUInt32NoTag(i4 + computeTagSize2 + i5);
                                Object key222222222222222 = entry.getKey();
                                Object value222222222222222 = entry.getValue();
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType2, 1, key222222222222222);
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType, 2, value222222222222222);
                            case 14:
                                ((Integer) value).getClass();
                                i4 = 4;
                                codedOutputStream$OutputStreamEncoder.writeUInt32NoTag(i4 + computeTagSize2 + i5);
                                Object key2222222222222222 = entry.getKey();
                                Object value2222222222222222 = entry.getValue();
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType2, 1, key2222222222222222);
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType, 2, value2222222222222222);
                            case 15:
                                ((Long) value).getClass();
                                codedOutputStream$OutputStreamEncoder.writeUInt32NoTag(i4 + computeTagSize2 + i5);
                                Object key22222222222222222 = entry.getKey();
                                Object value22222222222222222 = entry.getValue();
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType2, 1, key22222222222222222);
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType, 2, value22222222222222222);
                            case 16:
                                int intValue = ((Integer) value).intValue();
                                i4 = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag((intValue >> 31) ^ (intValue << 1));
                                codedOutputStream$OutputStreamEncoder.writeUInt32NoTag(i4 + computeTagSize2 + i5);
                                Object key222222222222222222 = entry.getKey();
                                Object value222222222222222222 = entry.getValue();
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType2, 1, key222222222222222222);
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType, 2, value222222222222222222);
                            case 17:
                                long longValue = ((Long) value).longValue();
                                i4 = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag((longValue >> 63) ^ (longValue << 1));
                                codedOutputStream$OutputStreamEncoder.writeUInt32NoTag(i4 + computeTagSize2 + i5);
                                Object key2222222222222222222 = entry.getKey();
                                Object value2222222222222222222 = entry.getValue();
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType2, 1, key2222222222222222222);
                                FieldSet.writeElement(codedOutputStream$OutputStreamEncoder, wireFormat$FieldType, 2, value2222222222222222222);
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                    case 1:
                        ((Float) key).getClass();
                        computeUInt64SizeNoTag = 4;
                        int i52 = computeUInt64SizeNoTag + computeTagSize;
                        int computeTagSize22 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                        if (wireFormat$FieldType == anonymousClass2) {
                        }
                        switch (wireFormat$FieldType.ordinal()) {
                        }
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        computeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag(((Long) key).longValue());
                        int i522 = computeUInt64SizeNoTag + computeTagSize;
                        int computeTagSize222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                        if (wireFormat$FieldType == anonymousClass2) {
                        }
                        switch (wireFormat$FieldType.ordinal()) {
                        }
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        computeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag(((Long) key).longValue());
                        int i5222 = computeUInt64SizeNoTag + computeTagSize;
                        int computeTagSize2222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                        if (wireFormat$FieldType == anonymousClass2) {
                        }
                        switch (wireFormat$FieldType.ordinal()) {
                        }
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        computeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeInt32SizeNoTag(((Integer) key).intValue());
                        int i52222 = computeUInt64SizeNoTag + computeTagSize;
                        int computeTagSize22222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                        if (wireFormat$FieldType == anonymousClass2) {
                        }
                        switch (wireFormat$FieldType.ordinal()) {
                        }
                    case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) key).getClass();
                        computeUInt64SizeNoTag = 8;
                        int i522222 = computeUInt64SizeNoTag + computeTagSize;
                        int computeTagSize222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                        if (wireFormat$FieldType == anonymousClass2) {
                        }
                        switch (wireFormat$FieldType.ordinal()) {
                        }
                    case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) key).getClass();
                        computeUInt64SizeNoTag = 4;
                        int i5222222 = computeUInt64SizeNoTag + computeTagSize;
                        int computeTagSize2222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                        if (wireFormat$FieldType == anonymousClass2) {
                        }
                        switch (wireFormat$FieldType.ordinal()) {
                        }
                    case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) key).getClass();
                        computeUInt64SizeNoTag = 1;
                        int i52222222 = computeUInt64SizeNoTag + computeTagSize;
                        int computeTagSize22222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                        if (wireFormat$FieldType == anonymousClass2) {
                        }
                        switch (wireFormat$FieldType.ordinal()) {
                        }
                    case 8:
                        if (key instanceof ByteString$LiteralByteString) {
                            size = ((ByteString$LiteralByteString) key).size();
                            computeUInt32SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(size);
                            computeUInt64SizeNoTag = size + computeUInt32SizeNoTag;
                            int i522222222 = computeUInt64SizeNoTag + computeTagSize;
                            int computeTagSize222222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                            if (wireFormat$FieldType == anonymousClass2) {
                            }
                            switch (wireFormat$FieldType.ordinal()) {
                            }
                        } else {
                            computeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeStringSizeNoTag((String) key);
                            int i5222222222 = computeUInt64SizeNoTag + computeTagSize;
                            int computeTagSize2222222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                            if (wireFormat$FieldType == anonymousClass2) {
                            }
                            switch (wireFormat$FieldType.ordinal()) {
                            }
                        }
                    case 9:
                        computeUInt64SizeNoTag = ((AbstractMessageLite) key).getSerializedSize();
                        int i52222222222 = computeUInt64SizeNoTag + computeTagSize;
                        int computeTagSize22222222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                        if (wireFormat$FieldType == anonymousClass2) {
                        }
                        switch (wireFormat$FieldType.ordinal()) {
                        }
                    case 10:
                        size = ((AbstractMessageLite) key).getSerializedSize();
                        computeUInt32SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(size);
                        computeUInt64SizeNoTag = size + computeUInt32SizeNoTag;
                        int i522222222222 = computeUInt64SizeNoTag + computeTagSize;
                        int computeTagSize222222222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                        if (wireFormat$FieldType == anonymousClass2) {
                        }
                        switch (wireFormat$FieldType.ordinal()) {
                        }
                    case 11:
                        if (key instanceof ByteString$LiteralByteString) {
                            size = ((ByteString$LiteralByteString) key).size();
                            computeUInt32SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(size);
                        } else {
                            size = ((byte[]) key).length;
                            computeUInt32SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(size);
                        }
                        computeUInt64SizeNoTag = size + computeUInt32SizeNoTag;
                        int i5222222222222 = computeUInt64SizeNoTag + computeTagSize;
                        int computeTagSize2222222222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                        if (wireFormat$FieldType == anonymousClass2) {
                        }
                        switch (wireFormat$FieldType.ordinal()) {
                        }
                    case 12:
                        computeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(((Integer) key).intValue());
                        int i52222222222222 = computeUInt64SizeNoTag + computeTagSize;
                        int computeTagSize22222222222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                        if (wireFormat$FieldType == anonymousClass2) {
                        }
                        switch (wireFormat$FieldType.ordinal()) {
                        }
                    case 13:
                        computeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeInt32SizeNoTag(((Integer) key).intValue());
                        int i522222222222222 = computeUInt64SizeNoTag + computeTagSize;
                        int computeTagSize222222222222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                        if (wireFormat$FieldType == anonymousClass2) {
                        }
                        switch (wireFormat$FieldType.ordinal()) {
                        }
                    case 14:
                        ((Integer) key).getClass();
                        computeUInt64SizeNoTag = 4;
                        int i5222222222222222 = computeUInt64SizeNoTag + computeTagSize;
                        int computeTagSize2222222222222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                        if (wireFormat$FieldType == anonymousClass2) {
                        }
                        switch (wireFormat$FieldType.ordinal()) {
                        }
                    case 15:
                        ((Long) key).getClass();
                        computeUInt64SizeNoTag = 8;
                        int i52222222222222222 = computeUInt64SizeNoTag + computeTagSize;
                        int computeTagSize22222222222222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                        if (wireFormat$FieldType == anonymousClass2) {
                        }
                        switch (wireFormat$FieldType.ordinal()) {
                        }
                    case 16:
                        int intValue2 = ((Integer) key).intValue();
                        computeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag((intValue2 >> 31) ^ (intValue2 << 1));
                        int i522222222222222222 = computeUInt64SizeNoTag + computeTagSize;
                        int computeTagSize222222222222222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                        if (wireFormat$FieldType == anonymousClass2) {
                        }
                        switch (wireFormat$FieldType.ordinal()) {
                        }
                    case 17:
                        long longValue2 = ((Long) key).longValue();
                        computeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag((longValue2 << 1) ^ (longValue2 >> 63));
                        int i5222222222222222222 = computeUInt64SizeNoTag + computeTagSize;
                        int computeTagSize2222222222222222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                        if (wireFormat$FieldType == anonymousClass2) {
                        }
                        switch (wireFormat$FieldType.ordinal()) {
                        }
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Schema
    public final void writeTo(Object obj, ManifestSchemaFactory manifestSchemaFactory) {
        manifestSchemaFactory.getClass();
        CodedOutputStream$OutputStreamEncoder codedOutputStream$OutputStreamEncoder = (CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory;
        if (this.proto3) {
            int[] iArr = this.buffer;
            int length = iArr.length;
            for (int i = 0; i < length; i += 3) {
                int typeAndOffsetAt = typeAndOffsetAt(i);
                int i2 = iArr[i];
                switch (type(typeAndOffsetAt)) {
                    case 0:
                        if (isFieldPresent(i, obj)) {
                            double d = UnsafeUtil.MEMORY_ACCESSOR.getDouble(typeAndOffsetAt & 1048575, obj);
                            codedOutputStream$OutputStreamEncoder.getClass();
                            codedOutputStream$OutputStreamEncoder.writeFixed64(i2, Double.doubleToRawLongBits(d));
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (isFieldPresent(i, obj)) {
                            float f = UnsafeUtil.MEMORY_ACCESSOR.getFloat(typeAndOffsetAt & 1048575, obj);
                            codedOutputStream$OutputStreamEncoder.getClass();
                            codedOutputStream$OutputStreamEncoder.writeFixed32(i2, Float.floatToRawIntBits(f));
                            break;
                        } else {
                            break;
                        }
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        if (isFieldPresent(i, obj)) {
                            codedOutputStream$OutputStreamEncoder.writeUInt64(i2, UnsafeUtil.MEMORY_ACCESSOR.getLong(typeAndOffsetAt & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        if (isFieldPresent(i, obj)) {
                            codedOutputStream$OutputStreamEncoder.writeUInt64(i2, UnsafeUtil.MEMORY_ACCESSOR.getLong(typeAndOffsetAt & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        if (isFieldPresent(i, obj)) {
                            codedOutputStream$OutputStreamEncoder.writeInt32(i2, UnsafeUtil.MEMORY_ACCESSOR.getInt(typeAndOffsetAt & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                        if (isFieldPresent(i, obj)) {
                            codedOutputStream$OutputStreamEncoder.writeFixed64(i2, UnsafeUtil.MEMORY_ACCESSOR.getLong(typeAndOffsetAt & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                        if (isFieldPresent(i, obj)) {
                            codedOutputStream$OutputStreamEncoder.writeFixed32(i2, UnsafeUtil.MEMORY_ACCESSOR.getInt(typeAndOffsetAt & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                        if (isFieldPresent(i, obj)) {
                            codedOutputStream$OutputStreamEncoder.writeBool(i2, UnsafeUtil.MEMORY_ACCESSOR.getBoolean(typeAndOffsetAt & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (isFieldPresent(i, obj)) {
                            writeString(i2, UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        if (isFieldPresent(i, obj)) {
                            codedOutputStream$OutputStreamEncoder.writeMessage(i2, (AbstractMessageLite) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), getMessageFieldSchema(i));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (isFieldPresent(i, obj)) {
                            manifestSchemaFactory.writeBytes(i2, (ByteString$LiteralByteString) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (isFieldPresent(i, obj)) {
                            codedOutputStream$OutputStreamEncoder.writeUInt32(i2, UnsafeUtil.MEMORY_ACCESSOR.getInt(typeAndOffsetAt & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (isFieldPresent(i, obj)) {
                            codedOutputStream$OutputStreamEncoder.writeInt32(i2, UnsafeUtil.MEMORY_ACCESSOR.getInt(typeAndOffsetAt & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (isFieldPresent(i, obj)) {
                            codedOutputStream$OutputStreamEncoder.writeFixed32(i2, UnsafeUtil.MEMORY_ACCESSOR.getInt(typeAndOffsetAt & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (isFieldPresent(i, obj)) {
                            codedOutputStream$OutputStreamEncoder.writeFixed64(i2, UnsafeUtil.MEMORY_ACCESSOR.getLong(typeAndOffsetAt & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (isFieldPresent(i, obj)) {
                            int i3 = UnsafeUtil.MEMORY_ACCESSOR.getInt(typeAndOffsetAt & 1048575, obj);
                            codedOutputStream$OutputStreamEncoder.writeUInt32(i2, (i3 >> 31) ^ (i3 << 1));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (isFieldPresent(i, obj)) {
                            long j = UnsafeUtil.MEMORY_ACCESSOR.getLong(typeAndOffsetAt & 1048575, obj);
                            codedOutputStream$OutputStreamEncoder.writeUInt64(i2, (j >> 63) ^ (j << 1));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (isFieldPresent(i, obj)) {
                            manifestSchemaFactory.writeGroup(i2, UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), getMessageFieldSchema(i));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        SchemaUtil.writeDoubleList(iArr[i], (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory, false);
                        break;
                    case 19:
                        SchemaUtil.writeFloatList(iArr[i], (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory, false);
                        break;
                    case 20:
                        SchemaUtil.writeInt64List(iArr[i], (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory, false);
                        break;
                    case 21:
                        SchemaUtil.writeUInt64List(iArr[i], (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory, false);
                        break;
                    case 22:
                        SchemaUtil.writeInt32List(iArr[i], (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory, false);
                        break;
                    case 23:
                        SchemaUtil.writeFixed64List(iArr[i], (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory, false);
                        break;
                    case 24:
                        SchemaUtil.writeFixed32List(iArr[i], (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory, false);
                        break;
                    case 25:
                        SchemaUtil.writeBoolList(iArr[i], (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory, false);
                        break;
                    case 26:
                        SchemaUtil.writeStringList(iArr[i], (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory);
                        break;
                    case 27:
                        SchemaUtil.writeMessageList(iArr[i], (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory, getMessageFieldSchema(i));
                        break;
                    case 28:
                        SchemaUtil.writeBytesList(iArr[i], (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory);
                        break;
                    case 29:
                        SchemaUtil.writeUInt32List(iArr[i], (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory, false);
                        break;
                    case 30:
                        SchemaUtil.writeEnumList(iArr[i], (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory, false);
                        break;
                    case 31:
                        SchemaUtil.writeSFixed32List(iArr[i], (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory, false);
                        break;
                    case 32:
                        SchemaUtil.writeSFixed64List(iArr[i], (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory, false);
                        break;
                    case 33:
                        SchemaUtil.writeSInt32List(iArr[i], (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory, false);
                        break;
                    case 34:
                        SchemaUtil.writeSInt64List(iArr[i], (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory, false);
                        break;
                    case 35:
                        SchemaUtil.writeDoubleList(iArr[i], (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory, true);
                        break;
                    case 36:
                        SchemaUtil.writeFloatList(iArr[i], (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory, true);
                        break;
                    case 37:
                        SchemaUtil.writeInt64List(iArr[i], (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory, true);
                        break;
                    case 38:
                        SchemaUtil.writeUInt64List(iArr[i], (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory, true);
                        break;
                    case 39:
                        SchemaUtil.writeInt32List(iArr[i], (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory, true);
                        break;
                    case 40:
                        SchemaUtil.writeFixed64List(iArr[i], (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory, true);
                        break;
                    case 41:
                        SchemaUtil.writeFixed32List(iArr[i], (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory, true);
                        break;
                    case 42:
                        SchemaUtil.writeBoolList(iArr[i], (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory, true);
                        break;
                    case 43:
                        SchemaUtil.writeUInt32List(iArr[i], (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory, true);
                        break;
                    case 44:
                        SchemaUtil.writeEnumList(iArr[i], (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory, true);
                        break;
                    case 45:
                        SchemaUtil.writeSFixed32List(iArr[i], (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory, true);
                        break;
                    case 46:
                        SchemaUtil.writeSFixed64List(iArr[i], (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory, true);
                        break;
                    case 47:
                        SchemaUtil.writeSInt32List(iArr[i], (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory, true);
                        break;
                    case 48:
                        SchemaUtil.writeSInt64List(iArr[i], (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory, true);
                        break;
                    case 49:
                        SchemaUtil.writeGroupList(iArr[i], (List) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory, getMessageFieldSchema(i));
                        break;
                    case 50:
                        writeMapHelper(manifestSchemaFactory, i2, UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), i);
                        break;
                    case 51:
                        if (isOneofPresent(i2, i, obj)) {
                            double doubleValue = ((Double) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj)).doubleValue();
                            codedOutputStream$OutputStreamEncoder.getClass();
                            codedOutputStream$OutputStreamEncoder.writeFixed64(i2, Double.doubleToRawLongBits(doubleValue));
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (isOneofPresent(i2, i, obj)) {
                            float floatValue = ((Float) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj)).floatValue();
                            codedOutputStream$OutputStreamEncoder.getClass();
                            codedOutputStream$OutputStreamEncoder.writeFixed32(i2, Float.floatToRawIntBits(floatValue));
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (isOneofPresent(i2, i, obj)) {
                            codedOutputStream$OutputStreamEncoder.writeUInt64(i2, oneofLongAt(typeAndOffsetAt & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (isOneofPresent(i2, i, obj)) {
                            codedOutputStream$OutputStreamEncoder.writeUInt64(i2, oneofLongAt(typeAndOffsetAt & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (isOneofPresent(i2, i, obj)) {
                            codedOutputStream$OutputStreamEncoder.writeInt32(i2, oneofIntAt(typeAndOffsetAt & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (isOneofPresent(i2, i, obj)) {
                            codedOutputStream$OutputStreamEncoder.writeFixed64(i2, oneofLongAt(typeAndOffsetAt & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (isOneofPresent(i2, i, obj)) {
                            codedOutputStream$OutputStreamEncoder.writeFixed32(i2, oneofIntAt(typeAndOffsetAt & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (isOneofPresent(i2, i, obj)) {
                            codedOutputStream$OutputStreamEncoder.writeBool(i2, ((Boolean) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj)).booleanValue());
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (isOneofPresent(i2, i, obj)) {
                            writeString(i2, UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), manifestSchemaFactory);
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        if (isOneofPresent(i2, i, obj)) {
                            codedOutputStream$OutputStreamEncoder.writeMessage(i2, (AbstractMessageLite) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), getMessageFieldSchema(i));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (isOneofPresent(i2, i, obj)) {
                            manifestSchemaFactory.writeBytes(i2, (ByteString$LiteralByteString) UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (isOneofPresent(i2, i, obj)) {
                            codedOutputStream$OutputStreamEncoder.writeUInt32(i2, oneofIntAt(typeAndOffsetAt & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (isOneofPresent(i2, i, obj)) {
                            codedOutputStream$OutputStreamEncoder.writeInt32(i2, oneofIntAt(typeAndOffsetAt & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (isOneofPresent(i2, i, obj)) {
                            codedOutputStream$OutputStreamEncoder.writeFixed32(i2, oneofIntAt(typeAndOffsetAt & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (isOneofPresent(i2, i, obj)) {
                            codedOutputStream$OutputStreamEncoder.writeFixed64(i2, oneofLongAt(typeAndOffsetAt & 1048575, obj));
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (isOneofPresent(i2, i, obj)) {
                            int oneofIntAt = oneofIntAt(typeAndOffsetAt & 1048575, obj);
                            codedOutputStream$OutputStreamEncoder.writeUInt32(i2, (oneofIntAt >> 31) ^ (oneofIntAt << 1));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (isOneofPresent(i2, i, obj)) {
                            long oneofLongAt = oneofLongAt(typeAndOffsetAt & 1048575, obj);
                            codedOutputStream$OutputStreamEncoder.writeUInt64(i2, (oneofLongAt >> 63) ^ (oneofLongAt << 1));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (isOneofPresent(i2, i, obj)) {
                            manifestSchemaFactory.writeGroup(i2, UnsafeUtil.MEMORY_ACCESSOR.getObject(typeAndOffsetAt & 1048575, obj), getMessageFieldSchema(i));
                            break;
                        } else {
                            break;
                        }
                }
            }
            this.unknownFieldSchema.getClass();
            ((GeneratedMessageLite) obj).unknownFields.writeTo(manifestSchemaFactory);
            return;
        }
        writeFieldsInAscendingOrderProto2(obj, manifestSchemaFactory);
    }

    /* JADX WARN: Code restructure failed: missing block: B:213:0x0084, code lost:
    
        if (r11 != null) goto L49;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:28:0x0094. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0608 A[Catch: all -> 0x039e, TryCatch #9 {all -> 0x039e, blocks: (B:101:0x0603, B:103:0x0608, B:105:0x060f, B:107:0x0616, B:134:0x0388, B:137:0x0391, B:138:0x03a1, B:139:0x03b2, B:140:0x03c3, B:141:0x03d4, B:142:0x03e5, B:143:0x03f6, B:144:0x0407, B:145:0x0418, B:146:0x0429, B:148:0x0434, B:149:0x0453, B:150:0x0467, B:151:0x047c, B:152:0x0491, B:153:0x04a6, B:154:0x04bb, B:155:0x04d3, B:156:0x04e8, B:157:0x04fd, B:159:0x0508, B:160:0x0527, B:161:0x053b, B:162:0x0548, B:163:0x055f, B:164:0x0574, B:165:0x0589, B:166:0x059e, B:167:0x05b3, B:168:0x05c8, B:169:0x05de, B:177:0x05f4), top: B:100:0x0603 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x061c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0639 A[LOOP:4: B:121:0x0637->B:122:0x0639, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0643  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x004b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0087 A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.Schema
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mergeFrom(Object obj, CircularArray circularArray, ExtensionRegistryLite extensionRegistryLite) {
        MessageSchema messageSchema;
        int i;
        CircularArray circularArray2;
        int type;
        ListFieldSchema listFieldSchema;
        MessageSchema messageSchema2 = this;
        Object obj2 = obj;
        CircularArray circularArray3 = circularArray;
        ExtensionRegistryLite extensionRegistryLite2 = extensionRegistryLite;
        extensionRegistryLite2.getClass();
        UnknownFieldSetLiteSchema unknownFieldSetLiteSchema = messageSchema2.unknownFieldSchema;
        int[] iArr = messageSchema2.intArray;
        int i2 = messageSchema2.repeatedFieldOffsetStart;
        int i3 = messageSchema2.checkInitializedCount;
        UnknownFieldSetLite unknownFieldSetLite = null;
        while (true) {
            try {
                int fieldNumber = circularArray3.getFieldNumber();
                if (fieldNumber >= messageSchema2.minFieldNumber && fieldNumber <= messageSchema2.maxFieldNumber) {
                    int[] iArr2 = messageSchema2.buffer;
                    int length = (iArr2.length / 3) - 1;
                    int i4 = 0;
                    while (i4 <= length) {
                        int i5 = (length + i4) >>> 1;
                        int i6 = i5 * 3;
                        int i7 = iArr2[i6];
                        if (fieldNumber == i7) {
                            i = i6;
                            UnknownFieldSetLite unknownFieldSetLite2 = UnknownFieldSetLite.DEFAULT_INSTANCE;
                            if (i < 0) {
                                int typeAndOffsetAt = messageSchema2.typeAndOffsetAt(i);
                                try {
                                    type = type(typeAndOffsetAt);
                                    listFieldSchema = messageSchema2.listFieldSchema;
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                                }
                                switch (type) {
                                    case 0:
                                        int i8 = i;
                                        circularArray2 = circularArray3;
                                        messageSchema = messageSchema2;
                                        try {
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused2) {
                                            obj2 = obj;
                                        } catch (Throwable th) {
                                            th = th;
                                            obj2 = obj;
                                        }
                                        try {
                                            UnsafeUtil.MEMORY_ACCESSOR.putDouble(obj, offset(typeAndOffsetAt), circularArray2.readDouble());
                                            obj2 = obj;
                                            messageSchema.setFieldPresent(i8, obj2);
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused3) {
                                            obj2 = obj;
                                            try {
                                                unknownFieldSetLiteSchema.getClass();
                                                if (unknownFieldSetLite == null) {
                                                }
                                                if (!UnknownFieldSetLiteSchema.mergeOneFieldFrom(unknownFieldSetLite, circularArray2)) {
                                                }
                                                extensionRegistryLite2 = extensionRegistryLite;
                                                messageSchema2 = messageSchema;
                                                circularArray3 = circularArray2;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                while (i3 < i2) {
                                                    messageSchema.filterMapUnknownEnumValues(obj2, iArr[i3], unknownFieldSetLite);
                                                    i3++;
                                                }
                                                if (unknownFieldSetLite != null) {
                                                    unknownFieldSetLiteSchema.getClass();
                                                    ((GeneratedMessageLite) obj2).unknownFields = unknownFieldSetLite;
                                                }
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            obj2 = obj;
                                            while (i3 < i2) {
                                            }
                                            if (unknownFieldSetLite != null) {
                                            }
                                            throw th;
                                        }
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                        break;
                                    case 1:
                                        circularArray2 = circularArray3;
                                        messageSchema = messageSchema2;
                                        UnsafeUtil.MEMORY_ACCESSOR.putFloat(obj2, offset(typeAndOffsetAt), circularArray2.readFloat());
                                        messageSchema.setFieldPresent(i, obj2);
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                                        circularArray2 = circularArray3;
                                        messageSchema = messageSchema2;
                                        UnsafeUtil.putLong(obj2, offset(typeAndOffsetAt), circularArray2.readInt64());
                                        messageSchema.setFieldPresent(i, obj2);
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                                        circularArray2 = circularArray3;
                                        messageSchema = messageSchema2;
                                        UnsafeUtil.putLong(obj2, offset(typeAndOffsetAt), circularArray2.readUInt64());
                                        messageSchema.setFieldPresent(i, obj2);
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                                        circularArray2 = circularArray3;
                                        messageSchema = messageSchema2;
                                        UnsafeUtil.putInt(obj2, offset(typeAndOffsetAt), circularArray2.readInt32());
                                        messageSchema.setFieldPresent(i, obj2);
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                                        circularArray2 = circularArray3;
                                        messageSchema = messageSchema2;
                                        UnsafeUtil.putLong(obj2, offset(typeAndOffsetAt), circularArray2.readFixed64());
                                        messageSchema.setFieldPresent(i, obj2);
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                                        circularArray2 = circularArray3;
                                        messageSchema = messageSchema2;
                                        UnsafeUtil.putInt(obj2, offset(typeAndOffsetAt), circularArray2.readFixed32());
                                        messageSchema.setFieldPresent(i, obj2);
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                                        circularArray2 = circularArray3;
                                        messageSchema = messageSchema2;
                                        UnsafeUtil.MEMORY_ACCESSOR.putBoolean(obj2, offset(typeAndOffsetAt), circularArray2.readBool());
                                        messageSchema.setFieldPresent(i, obj2);
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 8:
                                        circularArray2 = circularArray3;
                                        messageSchema = messageSchema2;
                                        messageSchema.readString(obj2, typeAndOffsetAt, circularArray2);
                                        messageSchema.setFieldPresent(i, obj2);
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 9:
                                        int i9 = i;
                                        circularArray2 = circularArray3;
                                        ExtensionRegistryLite extensionRegistryLite3 = extensionRegistryLite2;
                                        messageSchema = messageSchema2;
                                        if (messageSchema.isFieldPresent(i9, obj2)) {
                                            UnsafeUtil.putObject(offset(typeAndOffsetAt), obj2, Internal.mergeMessage(UnsafeUtil.MEMORY_ACCESSOR.getObject(offset(typeAndOffsetAt), obj2), circularArray2.readMessageBySchemaWithCheck(messageSchema.getMessageFieldSchema(i9), extensionRegistryLite3)));
                                        } else {
                                            UnsafeUtil.putObject(offset(typeAndOffsetAt), obj2, circularArray2.readMessageBySchemaWithCheck(messageSchema.getMessageFieldSchema(i9), extensionRegistryLite3));
                                            messageSchema.setFieldPresent(i9, obj2);
                                        }
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 10:
                                        circularArray2 = circularArray3;
                                        messageSchema = messageSchema2;
                                        UnsafeUtil.putObject(offset(typeAndOffsetAt), obj2, circularArray2.readBytes());
                                        messageSchema.setFieldPresent(i, obj2);
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 11:
                                        circularArray2 = circularArray3;
                                        messageSchema = messageSchema2;
                                        UnsafeUtil.putInt(obj2, offset(typeAndOffsetAt), circularArray2.readUInt32());
                                        messageSchema.setFieldPresent(i, obj2);
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 12:
                                        int i10 = i;
                                        circularArray2 = circularArray3;
                                        messageSchema = messageSchema2;
                                        int readEnum = circularArray2.readEnum();
                                        messageSchema.getEnumFieldVerifier(i10);
                                        UnsafeUtil.putInt(obj2, offset(typeAndOffsetAt), readEnum);
                                        messageSchema.setFieldPresent(i10, obj2);
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 13:
                                        circularArray2 = circularArray3;
                                        messageSchema = messageSchema2;
                                        UnsafeUtil.putInt(obj2, offset(typeAndOffsetAt), circularArray2.readSFixed32());
                                        messageSchema.setFieldPresent(i, obj2);
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 14:
                                        circularArray2 = circularArray3;
                                        messageSchema = messageSchema2;
                                        UnsafeUtil.putLong(obj2, offset(typeAndOffsetAt), circularArray2.readSFixed64());
                                        messageSchema.setFieldPresent(i, obj2);
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 15:
                                        circularArray2 = circularArray3;
                                        messageSchema = messageSchema2;
                                        UnsafeUtil.putInt(obj2, offset(typeAndOffsetAt), circularArray2.readSInt32());
                                        messageSchema.setFieldPresent(i, obj2);
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 16:
                                        circularArray2 = circularArray3;
                                        messageSchema = messageSchema2;
                                        UnsafeUtil.putLong(obj2, offset(typeAndOffsetAt), circularArray2.readSInt64());
                                        messageSchema.setFieldPresent(i, obj2);
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 17:
                                        int i11 = i;
                                        circularArray2 = circularArray3;
                                        ExtensionRegistryLite extensionRegistryLite4 = extensionRegistryLite2;
                                        messageSchema = messageSchema2;
                                        if (messageSchema.isFieldPresent(i11, obj2)) {
                                            UnsafeUtil.putObject(offset(typeAndOffsetAt), obj2, Internal.mergeMessage(UnsafeUtil.MEMORY_ACCESSOR.getObject(offset(typeAndOffsetAt), obj2), circularArray2.readGroupBySchemaWithCheck(messageSchema.getMessageFieldSchema(i11), extensionRegistryLite4)));
                                        } else {
                                            UnsafeUtil.putObject(offset(typeAndOffsetAt), obj2, circularArray2.readGroupBySchemaWithCheck(messageSchema.getMessageFieldSchema(i11), extensionRegistryLite4));
                                            messageSchema.setFieldPresent(i11, obj2);
                                        }
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 18:
                                        circularArray2 = circularArray3;
                                        messageSchema = messageSchema2;
                                        circularArray2.readDoubleList(listFieldSchema.mutableListAt(offset(typeAndOffsetAt), obj2));
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 19:
                                        circularArray2 = circularArray3;
                                        messageSchema = messageSchema2;
                                        circularArray2.readFloatList(listFieldSchema.mutableListAt(offset(typeAndOffsetAt), obj2));
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 20:
                                        circularArray2 = circularArray3;
                                        messageSchema = messageSchema2;
                                        circularArray2.readInt64List(listFieldSchema.mutableListAt(offset(typeAndOffsetAt), obj2));
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 21:
                                        circularArray2 = circularArray3;
                                        messageSchema = messageSchema2;
                                        circularArray2.readUInt64List(listFieldSchema.mutableListAt(offset(typeAndOffsetAt), obj2));
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 22:
                                        circularArray2 = circularArray3;
                                        messageSchema = messageSchema2;
                                        circularArray2.readInt32List(listFieldSchema.mutableListAt(offset(typeAndOffsetAt), obj2));
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 23:
                                        circularArray2 = circularArray3;
                                        messageSchema = messageSchema2;
                                        circularArray2.readFixed64List(listFieldSchema.mutableListAt(offset(typeAndOffsetAt), obj2));
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 24:
                                        circularArray2 = circularArray3;
                                        messageSchema = messageSchema2;
                                        circularArray2.readFixed32List(listFieldSchema.mutableListAt(offset(typeAndOffsetAt), obj2));
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 25:
                                        circularArray2 = circularArray3;
                                        messageSchema = messageSchema2;
                                        circularArray2.readBoolList(listFieldSchema.mutableListAt(offset(typeAndOffsetAt), obj2));
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 26:
                                        circularArray2 = circularArray3;
                                        messageSchema = messageSchema2;
                                        if ((536870912 & typeAndOffsetAt) != 0) {
                                            try {
                                                circularArray2.readStringListInternal(listFieldSchema.mutableListAt(typeAndOffsetAt & 1048575, obj2), true);
                                            } catch (InvalidProtocolBufferException.InvalidWireTypeException unused4) {
                                                unknownFieldSetLiteSchema.getClass();
                                                if (unknownFieldSetLite == null) {
                                                }
                                                if (!UnknownFieldSetLiteSchema.mergeOneFieldFrom(unknownFieldSetLite, circularArray2)) {
                                                }
                                                extensionRegistryLite2 = extensionRegistryLite;
                                                messageSchema2 = messageSchema;
                                                circularArray3 = circularArray2;
                                            }
                                        } else {
                                            circularArray2.readStringListInternal(listFieldSchema.mutableListAt(typeAndOffsetAt & 1048575, obj2), false);
                                        }
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                        break;
                                    case 27:
                                        try {
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused5) {
                                            messageSchema = messageSchema2;
                                            circularArray2 = circularArray3;
                                            unknownFieldSetLiteSchema.getClass();
                                            if (unknownFieldSetLite == null) {
                                                GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj2;
                                                UnknownFieldSetLite unknownFieldSetLite3 = generatedMessageLite.unknownFields;
                                                if (unknownFieldSetLite3 == unknownFieldSetLite2) {
                                                    unknownFieldSetLite3 = UnknownFieldSetLite.newInstance();
                                                    generatedMessageLite.unknownFields = unknownFieldSetLite3;
                                                }
                                                unknownFieldSetLite = unknownFieldSetLite3;
                                            }
                                            if (!UnknownFieldSetLiteSchema.mergeOneFieldFrom(unknownFieldSetLite, circularArray2)) {
                                                while (i3 < i2) {
                                                    messageSchema.filterMapUnknownEnumValues(obj2, iArr[i3], unknownFieldSetLite);
                                                    i3++;
                                                }
                                                if (unknownFieldSetLite != null) {
                                                    ((GeneratedMessageLite) obj2).unknownFields = unknownFieldSetLite;
                                                    return;
                                                }
                                                return;
                                            }
                                            extensionRegistryLite2 = extensionRegistryLite;
                                            messageSchema2 = messageSchema;
                                            circularArray3 = circularArray2;
                                        }
                                        try {
                                            messageSchema2.readMessageList(obj2, typeAndOffsetAt, circularArray3, messageSchema2.getMessageFieldSchema(i), extensionRegistryLite);
                                            messageSchema = messageSchema2;
                                            circularArray2 = circularArray3;
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused6) {
                                            messageSchema = messageSchema2;
                                            circularArray2 = circularArray3;
                                            unknownFieldSetLiteSchema.getClass();
                                            if (unknownFieldSetLite == null) {
                                            }
                                            if (!UnknownFieldSetLiteSchema.mergeOneFieldFrom(unknownFieldSetLite, circularArray2)) {
                                            }
                                            extensionRegistryLite2 = extensionRegistryLite;
                                            messageSchema2 = messageSchema;
                                            circularArray3 = circularArray2;
                                        }
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 28:
                                        circularArray3.readBytesList(listFieldSchema.mutableListAt(offset(typeAndOffsetAt), obj2));
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 29:
                                        circularArray3.readUInt32List(listFieldSchema.mutableListAt(offset(typeAndOffsetAt), obj2));
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 30:
                                        circularArray3.readEnumList(listFieldSchema.mutableListAt(offset(typeAndOffsetAt), obj2));
                                        messageSchema2.getEnumFieldVerifier(i);
                                        Class cls = SchemaUtil.GENERATED_MESSAGE_CLASS;
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 31:
                                        circularArray3.readSFixed32List(listFieldSchema.mutableListAt(offset(typeAndOffsetAt), obj2));
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 32:
                                        circularArray3.readSFixed64List(listFieldSchema.mutableListAt(offset(typeAndOffsetAt), obj2));
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 33:
                                        circularArray3.readSInt32List(listFieldSchema.mutableListAt(offset(typeAndOffsetAt), obj2));
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 34:
                                        circularArray3.readSInt64List(listFieldSchema.mutableListAt(offset(typeAndOffsetAt), obj2));
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 35:
                                        circularArray3.readDoubleList(listFieldSchema.mutableListAt(offset(typeAndOffsetAt), obj2));
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 36:
                                        circularArray3.readFloatList(listFieldSchema.mutableListAt(offset(typeAndOffsetAt), obj2));
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 37:
                                        circularArray3.readInt64List(listFieldSchema.mutableListAt(offset(typeAndOffsetAt), obj2));
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 38:
                                        circularArray3.readUInt64List(listFieldSchema.mutableListAt(offset(typeAndOffsetAt), obj2));
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 39:
                                        circularArray3.readInt32List(listFieldSchema.mutableListAt(offset(typeAndOffsetAt), obj2));
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 40:
                                        circularArray3.readFixed64List(listFieldSchema.mutableListAt(offset(typeAndOffsetAt), obj2));
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 41:
                                        circularArray3.readFixed32List(listFieldSchema.mutableListAt(typeAndOffsetAt & 1048575, obj2));
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 42:
                                        circularArray3.readBoolList(listFieldSchema.mutableListAt(typeAndOffsetAt & 1048575, obj2));
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 43:
                                        circularArray3.readUInt32List(listFieldSchema.mutableListAt(typeAndOffsetAt & 1048575, obj2));
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 44:
                                        circularArray3.readEnumList(listFieldSchema.mutableListAt(typeAndOffsetAt & 1048575, obj2));
                                        messageSchema2.getEnumFieldVerifier(i);
                                        Class cls2 = SchemaUtil.GENERATED_MESSAGE_CLASS;
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 45:
                                        circularArray3.readSFixed32List(listFieldSchema.mutableListAt(typeAndOffsetAt & 1048575, obj2));
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 46:
                                        circularArray3.readSFixed64List(listFieldSchema.mutableListAt(typeAndOffsetAt & 1048575, obj2));
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 47:
                                        circularArray3.readSInt32List(listFieldSchema.mutableListAt(typeAndOffsetAt & 1048575, obj2));
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 48:
                                        circularArray3.readSInt64List(listFieldSchema.mutableListAt(typeAndOffsetAt & 1048575, obj2));
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 49:
                                        circularArray3.readGroupList(listFieldSchema.mutableListAt(typeAndOffsetAt & 1048575, obj2), messageSchema2.getMessageFieldSchema(i), extensionRegistryLite2);
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 50:
                                        try {
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused7) {
                                            circularArray2 = circularArray;
                                            messageSchema = messageSchema2;
                                        }
                                        try {
                                            messageSchema2.mergeMap(obj2, i, messageSchema2.getMapFieldDefaultEntry(i), extensionRegistryLite2, circularArray);
                                            circularArray3 = circularArray;
                                            messageSchema = messageSchema2;
                                            circularArray2 = circularArray3;
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused8) {
                                            messageSchema = messageSchema2;
                                            circularArray2 = circularArray;
                                            unknownFieldSetLiteSchema.getClass();
                                            if (unknownFieldSetLite == null) {
                                            }
                                            if (!UnknownFieldSetLiteSchema.mergeOneFieldFrom(unknownFieldSetLite, circularArray2)) {
                                            }
                                            extensionRegistryLite2 = extensionRegistryLite;
                                            messageSchema2 = messageSchema;
                                            circularArray3 = circularArray2;
                                        }
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                        break;
                                    case 51:
                                        UnsafeUtil.putObject(typeAndOffsetAt & 1048575, obj2, Double.valueOf(circularArray3.readDouble()));
                                        messageSchema2.setOneofPresent(fieldNumber, i, obj2);
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 52:
                                        UnsafeUtil.putObject(typeAndOffsetAt & 1048575, obj2, Float.valueOf(circularArray3.readFloat()));
                                        messageSchema2.setOneofPresent(fieldNumber, i, obj2);
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 53:
                                        UnsafeUtil.putObject(typeAndOffsetAt & 1048575, obj2, Long.valueOf(circularArray3.readInt64()));
                                        messageSchema2.setOneofPresent(fieldNumber, i, obj2);
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 54:
                                        UnsafeUtil.putObject(typeAndOffsetAt & 1048575, obj2, Long.valueOf(circularArray3.readUInt64()));
                                        messageSchema2.setOneofPresent(fieldNumber, i, obj2);
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 55:
                                        UnsafeUtil.putObject(typeAndOffsetAt & 1048575, obj2, Integer.valueOf(circularArray3.readInt32()));
                                        messageSchema2.setOneofPresent(fieldNumber, i, obj2);
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 56:
                                        UnsafeUtil.putObject(typeAndOffsetAt & 1048575, obj2, Long.valueOf(circularArray3.readFixed64()));
                                        messageSchema2.setOneofPresent(fieldNumber, i, obj2);
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 57:
                                        UnsafeUtil.putObject(typeAndOffsetAt & 1048575, obj2, Integer.valueOf(circularArray3.readFixed32()));
                                        messageSchema2.setOneofPresent(fieldNumber, i, obj2);
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 58:
                                        UnsafeUtil.putObject(typeAndOffsetAt & 1048575, obj2, Boolean.valueOf(circularArray3.readBool()));
                                        messageSchema2.setOneofPresent(fieldNumber, i, obj2);
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 59:
                                        messageSchema2.readString(obj2, typeAndOffsetAt, circularArray3);
                                        messageSchema2.setOneofPresent(fieldNumber, i, obj2);
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 60:
                                        if (messageSchema2.isOneofPresent(fieldNumber, i, obj2)) {
                                            long j = typeAndOffsetAt & 1048575;
                                            UnsafeUtil.putObject(j, obj2, Internal.mergeMessage(UnsafeUtil.MEMORY_ACCESSOR.getObject(j, obj2), circularArray3.readMessageBySchemaWithCheck(messageSchema2.getMessageFieldSchema(i), extensionRegistryLite2)));
                                        } else {
                                            UnsafeUtil.putObject(typeAndOffsetAt & 1048575, obj2, circularArray3.readMessageBySchemaWithCheck(messageSchema2.getMessageFieldSchema(i), extensionRegistryLite2));
                                            messageSchema2.setFieldPresent(i, obj2);
                                        }
                                        messageSchema2.setOneofPresent(fieldNumber, i, obj2);
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 61:
                                        UnsafeUtil.putObject(typeAndOffsetAt & 1048575, obj2, circularArray3.readBytes());
                                        messageSchema2.setOneofPresent(fieldNumber, i, obj2);
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 62:
                                        UnsafeUtil.putObject(typeAndOffsetAt & 1048575, obj2, Integer.valueOf(circularArray3.readUInt32()));
                                        messageSchema2.setOneofPresent(fieldNumber, i, obj2);
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 63:
                                        int readEnum2 = circularArray3.readEnum();
                                        messageSchema2.getEnumFieldVerifier(i);
                                        UnsafeUtil.putObject(typeAndOffsetAt & 1048575, obj2, Integer.valueOf(readEnum2));
                                        messageSchema2.setOneofPresent(fieldNumber, i, obj2);
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 64:
                                        UnsafeUtil.putObject(typeAndOffsetAt & 1048575, obj2, Integer.valueOf(circularArray3.readSFixed32()));
                                        messageSchema2.setOneofPresent(fieldNumber, i, obj2);
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 65:
                                        UnsafeUtil.putObject(typeAndOffsetAt & 1048575, obj2, Long.valueOf(circularArray3.readSFixed64()));
                                        messageSchema2.setOneofPresent(fieldNumber, i, obj2);
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 66:
                                        UnsafeUtil.putObject(typeAndOffsetAt & 1048575, obj2, Integer.valueOf(circularArray3.readSInt32()));
                                        messageSchema2.setOneofPresent(fieldNumber, i, obj2);
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 67:
                                        UnsafeUtil.putObject(typeAndOffsetAt & 1048575, obj2, Long.valueOf(circularArray3.readSInt64()));
                                        messageSchema2.setOneofPresent(fieldNumber, i, obj2);
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    case 68:
                                        UnsafeUtil.putObject(typeAndOffsetAt & 1048575, obj2, circularArray3.readGroupBySchemaWithCheck(messageSchema2.getMessageFieldSchema(i), extensionRegistryLite2));
                                        messageSchema2.setOneofPresent(fieldNumber, i, obj2);
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                    default:
                                        if (unknownFieldSetLite == null) {
                                            unknownFieldSetLiteSchema.getClass();
                                            unknownFieldSetLite = UnknownFieldSetLite.newInstance();
                                        }
                                        unknownFieldSetLiteSchema.getClass();
                                        if (!UnknownFieldSetLiteSchema.mergeOneFieldFrom(unknownFieldSetLite, circularArray3)) {
                                            while (i3 < i2) {
                                                messageSchema2.filterMapUnknownEnumValues(obj2, iArr[i3], unknownFieldSetLite);
                                                i3++;
                                            }
                                            break;
                                        }
                                        messageSchema = messageSchema2;
                                        circularArray2 = circularArray3;
                                        extensionRegistryLite2 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        circularArray3 = circularArray2;
                                }
                            } else if (fieldNumber == Integer.MAX_VALUE) {
                                while (i3 < i2) {
                                    messageSchema2.filterMapUnknownEnumValues(obj2, iArr[i3], unknownFieldSetLite);
                                    i3++;
                                }
                                if (unknownFieldSetLite != null) {
                                    unknownFieldSetLiteSchema.getClass();
                                }
                            } else {
                                unknownFieldSetLiteSchema.getClass();
                                if (unknownFieldSetLite == null) {
                                    GeneratedMessageLite generatedMessageLite2 = (GeneratedMessageLite) obj2;
                                    UnknownFieldSetLite unknownFieldSetLite4 = generatedMessageLite2.unknownFields;
                                    if (unknownFieldSetLite4 == unknownFieldSetLite2) {
                                        unknownFieldSetLite4 = UnknownFieldSetLite.newInstance();
                                        generatedMessageLite2.unknownFields = unknownFieldSetLite4;
                                    }
                                    unknownFieldSetLite = unknownFieldSetLite4;
                                }
                                if (!UnknownFieldSetLiteSchema.mergeOneFieldFrom(unknownFieldSetLite, circularArray3)) {
                                    while (i3 < i2) {
                                        messageSchema2.filterMapUnknownEnumValues(obj2, iArr[i3], unknownFieldSetLite);
                                        i3++;
                                    }
                                }
                            }
                        } else if (fieldNumber < i7) {
                            length = i5 - 1;
                        } else {
                            i4 = i5 + 1;
                        }
                    }
                }
                i = -1;
                UnknownFieldSetLite unknownFieldSetLite22 = UnknownFieldSetLite.DEFAULT_INSTANCE;
                if (i < 0) {
                }
            } catch (Throwable th4) {
                th = th4;
                messageSchema = messageSchema2;
            }
        }
        ((GeneratedMessageLite) obj2).unknownFields = unknownFieldSetLite;
    }
}
