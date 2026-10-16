package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class UnsafeUtil {
    public static final long BYTE_ARRAY_BASE_OFFSET;
    public static final boolean HAS_UNSAFE_ARRAY_OPERATIONS;
    public static final boolean HAS_UNSAFE_BYTEBUFFER_OPERATIONS;
    public static final boolean IS_BIG_ENDIAN;
    public static final MemoryAccessor MEMORY_ACCESSOR;
    public static final Class MEMORY_CLASS;
    public static final Unsafe UNSAFE;
    public static final Logger logger = Logger.getLogger(UnsafeUtil.class.getName());

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: androidx.datastore.preferences.protobuf.UnsafeUtil$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements PrivilegedExceptionAction {
        @Override // java.security.PrivilegedExceptionAction
        public final /* bridge */ /* synthetic */ Object run() {
            return run();
        }

        public static Unsafe run() {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class Android32MemoryAccessor extends MemoryAccessor {
        public final /* synthetic */ int $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Android32MemoryAccessor(Unsafe unsafe, int i) {
            super(unsafe);
            this.$r8$classId = i;
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final boolean getBoolean(long j, Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    if (UnsafeUtil.IS_BIG_ENDIAN) {
                        if (UnsafeUtil.getByteBigEndian(j, obj) == 0) {
                            return false;
                        }
                    } else if (UnsafeUtil.getByteLittleEndian(j, obj) == 0) {
                        return false;
                    }
                    return true;
                default:
                    if (UnsafeUtil.IS_BIG_ENDIAN) {
                        if (UnsafeUtil.getByteBigEndian(j, obj) == 0) {
                            return false;
                        }
                    } else if (UnsafeUtil.getByteLittleEndian(j, obj) == 0) {
                        return false;
                    }
                    return true;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final byte getByte(long j, Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    if (UnsafeUtil.IS_BIG_ENDIAN) {
                        return UnsafeUtil.getByteBigEndian(j, obj);
                    }
                    return UnsafeUtil.getByteLittleEndian(j, obj);
                default:
                    if (UnsafeUtil.IS_BIG_ENDIAN) {
                        return UnsafeUtil.getByteBigEndian(j, obj);
                    }
                    return UnsafeUtil.getByteLittleEndian(j, obj);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final double getDouble(long j, Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    return Double.longBitsToDouble(getLong(j, obj));
                default:
                    return Double.longBitsToDouble(getLong(j, obj));
            }
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final float getFloat(long j, Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    return Float.intBitsToFloat(getInt(j, obj));
                default:
                    return Float.intBitsToFloat(getInt(j, obj));
            }
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final void putBoolean(Object obj, long j, boolean z) {
            switch (this.$r8$classId) {
                case 0:
                    if (UnsafeUtil.IS_BIG_ENDIAN) {
                        UnsafeUtil.putByteBigEndian(obj, j, z ? (byte) 1 : (byte) 0);
                        return;
                    } else {
                        UnsafeUtil.putByteLittleEndian(obj, j, z ? (byte) 1 : (byte) 0);
                        return;
                    }
                default:
                    if (UnsafeUtil.IS_BIG_ENDIAN) {
                        UnsafeUtil.putByteBigEndian(obj, j, z ? (byte) 1 : (byte) 0);
                        return;
                    } else {
                        UnsafeUtil.putByteLittleEndian(obj, j, z ? (byte) 1 : (byte) 0);
                        return;
                    }
            }
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final void putByte(Object obj, long j, byte b) {
            switch (this.$r8$classId) {
                case 0:
                    if (UnsafeUtil.IS_BIG_ENDIAN) {
                        UnsafeUtil.putByteBigEndian(obj, j, b);
                        return;
                    } else {
                        UnsafeUtil.putByteLittleEndian(obj, j, b);
                        return;
                    }
                default:
                    if (UnsafeUtil.IS_BIG_ENDIAN) {
                        UnsafeUtil.putByteBigEndian(obj, j, b);
                        return;
                    } else {
                        UnsafeUtil.putByteLittleEndian(obj, j, b);
                        return;
                    }
            }
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final void putDouble(Object obj, long j, double d) {
            switch (this.$r8$classId) {
                case 0:
                    putLong(obj, j, Double.doubleToLongBits(d));
                    return;
                default:
                    putLong(obj, j, Double.doubleToLongBits(d));
                    return;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final void putFloat(Object obj, long j, float f) {
            switch (this.$r8$classId) {
                case 0:
                    putInt(obj, j, Float.floatToIntBits(f));
                    return;
                default:
                    putInt(obj, j, Float.floatToIntBits(f));
                    return;
            }
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class JvmMemoryAccessor extends MemoryAccessor {
        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final boolean getBoolean(long j, Object obj) {
            return this.unsafe.getBoolean(obj, j);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final byte getByte(long j, Object obj) {
            return this.unsafe.getByte(obj, j);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final double getDouble(long j, Object obj) {
            return this.unsafe.getDouble(obj, j);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final float getFloat(long j, Object obj) {
            return this.unsafe.getFloat(obj, j);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final void putBoolean(Object obj, long j, boolean z) {
            this.unsafe.putBoolean(obj, j, z);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final void putByte(Object obj, long j, byte b) {
            this.unsafe.putByte(obj, j, b);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final void putDouble(Object obj, long j, double d) {
            this.unsafe.putDouble(obj, j, d);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final void putFloat(Object obj, long j, float f) {
            this.unsafe.putFloat(obj, j, f);
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public abstract class MemoryAccessor {
        public final Unsafe unsafe;

        public MemoryAccessor(Unsafe unsafe) {
            this.unsafe = unsafe;
        }

        public final int arrayBaseOffset(Class cls) {
            return this.unsafe.arrayBaseOffset(cls);
        }

        public final int arrayIndexScale(Class cls) {
            return this.unsafe.arrayIndexScale(cls);
        }

        public abstract boolean getBoolean(long j, Object obj);

        public abstract byte getByte(long j, Object obj);

        public abstract double getDouble(long j, Object obj);

        public abstract float getFloat(long j, Object obj);

        public final int getInt(long j, Object obj) {
            return this.unsafe.getInt(obj, j);
        }

        public final long getLong(long j, Object obj) {
            return this.unsafe.getLong(obj, j);
        }

        public final Object getObject(long j, Object obj) {
            return this.unsafe.getObject(obj, j);
        }

        public final long objectFieldOffset(Field field) {
            return this.unsafe.objectFieldOffset(field);
        }

        public abstract void putBoolean(Object obj, long j, boolean z);

        public abstract void putByte(Object obj, long j, byte b);

        public abstract void putDouble(Object obj, long j, double d);

        public abstract void putFloat(Object obj, long j, float f);

        public final void putInt(Object obj, long j, int i) {
            this.unsafe.putInt(obj, j, i);
        }

        public final void putLong(Object obj, long j, long j2) {
            this.unsafe.putLong(obj, j, j2);
        }

        public final void putObject(long j, Object obj, Object obj2) {
            this.unsafe.putObject(obj, j, obj2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        Class cls;
        Class<?> cls2;
        boolean z;
        Unsafe unsafe;
        boolean z2;
        Field bufferAddressField;
        boolean z3;
        MemoryAccessor memoryAccessor;
        Unsafe unsafe2 = getUnsafe();
        UNSAFE = unsafe2;
        MEMORY_CLASS = Android.MEMORY_CLASS;
        Class cls3 = Long.TYPE;
        boolean determineAndroidSupportByAddressSize = determineAndroidSupportByAddressSize(cls3);
        Class cls4 = Integer.TYPE;
        boolean determineAndroidSupportByAddressSize2 = determineAndroidSupportByAddressSize(cls4);
        MemoryAccessor memoryAccessor2 = null;
        if (unsafe2 != null) {
            if (Android.isOnAndroidDevice()) {
                if (determineAndroidSupportByAddressSize) {
                    memoryAccessor2 = new Android32MemoryAccessor(unsafe2, 1);
                } else if (determineAndroidSupportByAddressSize2) {
                    memoryAccessor2 = new Android32MemoryAccessor(unsafe2, 0);
                }
            } else {
                memoryAccessor2 = new MemoryAccessor(unsafe2);
            }
        }
        MEMORY_ACCESSOR = memoryAccessor2;
        Class cls5 = Byte.TYPE;
        if (unsafe2 != null) {
            try {
                cls2 = unsafe2.getClass();
                cls2.getMethod("objectFieldOffset", Field.class);
                cls2.getMethod("getLong", Object.class, cls3);
            } catch (Throwable th) {
                cls = Field.class;
                logger.log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
            }
            if (bufferAddressField() != null) {
                if (!Android.isOnAndroidDevice()) {
                    cls2.getMethod("getByte", cls3);
                    cls2.getMethod("putByte", cls3, cls5);
                    cls2.getMethod("getInt", cls3);
                    cls2.getMethod("putInt", cls3, cls4);
                    cls2.getMethod("getLong", cls3);
                    cls2.getMethod("putLong", cls3, cls3);
                    cls2.getMethod("copyMemory", cls3, cls3, cls3);
                    cls2.getMethod("copyMemory", Object.class, cls3, Object.class, cls3, cls3);
                }
                cls = Field.class;
                z = true;
                HAS_UNSAFE_BYTEBUFFER_OPERATIONS = z;
                unsafe = UNSAFE;
                if (unsafe != null) {
                    try {
                        Class<?> cls6 = unsafe.getClass();
                        cls6.getMethod("objectFieldOffset", cls);
                        cls6.getMethod("arrayBaseOffset", Class.class);
                        cls6.getMethod("arrayIndexScale", Class.class);
                        cls6.getMethod("getInt", Object.class, cls3);
                        cls6.getMethod("putInt", Object.class, cls3, cls4);
                        cls6.getMethod("getLong", Object.class, cls3);
                        cls6.getMethod("putLong", Object.class, cls3, cls3);
                        cls6.getMethod("getObject", Object.class, cls3);
                        cls6.getMethod("putObject", Object.class, cls3, Object.class);
                        if (!Android.isOnAndroidDevice()) {
                            cls6.getMethod("getByte", Object.class, cls3);
                            cls6.getMethod("putByte", Object.class, cls3, cls5);
                            cls6.getMethod("getBoolean", Object.class, cls3);
                            cls6.getMethod("putBoolean", Object.class, cls3, Boolean.TYPE);
                            cls6.getMethod("getFloat", Object.class, cls3);
                            cls6.getMethod("putFloat", Object.class, cls3, Float.TYPE);
                            cls6.getMethod("getDouble", Object.class, cls3);
                            cls6.getMethod("putDouble", Object.class, cls3, Double.TYPE);
                        }
                        z2 = true;
                    } catch (Throwable th2) {
                        logger.log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th2);
                    }
                    HAS_UNSAFE_ARRAY_OPERATIONS = z2;
                    BYTE_ARRAY_BASE_OFFSET = arrayBaseOffset(byte[].class);
                    arrayBaseOffset(boolean[].class);
                    arrayIndexScale(boolean[].class);
                    arrayBaseOffset(int[].class);
                    arrayIndexScale(int[].class);
                    arrayBaseOffset(long[].class);
                    arrayIndexScale(long[].class);
                    arrayBaseOffset(float[].class);
                    arrayIndexScale(float[].class);
                    arrayBaseOffset(double[].class);
                    arrayIndexScale(double[].class);
                    arrayBaseOffset(Object[].class);
                    arrayIndexScale(Object[].class);
                    bufferAddressField = bufferAddressField();
                    if (bufferAddressField != null && (memoryAccessor = MEMORY_ACCESSOR) != null) {
                        memoryAccessor.objectFieldOffset(bufferAddressField);
                    }
                    if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    IS_BIG_ENDIAN = z3;
                }
                z2 = false;
                HAS_UNSAFE_ARRAY_OPERATIONS = z2;
                BYTE_ARRAY_BASE_OFFSET = arrayBaseOffset(byte[].class);
                arrayBaseOffset(boolean[].class);
                arrayIndexScale(boolean[].class);
                arrayBaseOffset(int[].class);
                arrayIndexScale(int[].class);
                arrayBaseOffset(long[].class);
                arrayIndexScale(long[].class);
                arrayBaseOffset(float[].class);
                arrayIndexScale(float[].class);
                arrayBaseOffset(double[].class);
                arrayIndexScale(double[].class);
                arrayBaseOffset(Object[].class);
                arrayIndexScale(Object[].class);
                bufferAddressField = bufferAddressField();
                if (bufferAddressField != null) {
                    memoryAccessor.objectFieldOffset(bufferAddressField);
                }
                if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) {
                }
                IS_BIG_ENDIAN = z3;
            }
        }
        cls = Field.class;
        z = false;
        HAS_UNSAFE_BYTEBUFFER_OPERATIONS = z;
        unsafe = UNSAFE;
        if (unsafe != null) {
        }
        z2 = false;
        HAS_UNSAFE_ARRAY_OPERATIONS = z2;
        BYTE_ARRAY_BASE_OFFSET = arrayBaseOffset(byte[].class);
        arrayBaseOffset(boolean[].class);
        arrayIndexScale(boolean[].class);
        arrayBaseOffset(int[].class);
        arrayIndexScale(int[].class);
        arrayBaseOffset(long[].class);
        arrayIndexScale(long[].class);
        arrayBaseOffset(float[].class);
        arrayIndexScale(float[].class);
        arrayBaseOffset(double[].class);
        arrayIndexScale(double[].class);
        arrayBaseOffset(Object[].class);
        arrayIndexScale(Object[].class);
        bufferAddressField = bufferAddressField();
        if (bufferAddressField != null) {
        }
        if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) {
        }
        IS_BIG_ENDIAN = z3;
    }

    public static Object allocateInstance(Class cls) {
        try {
            return UNSAFE.allocateInstance(cls);
        } catch (InstantiationException e) {
            throw new IllegalStateException(e);
        }
    }

    public static int arrayBaseOffset(Class cls) {
        if (HAS_UNSAFE_ARRAY_OPERATIONS) {
            return MEMORY_ACCESSOR.arrayBaseOffset(cls);
        }
        return -1;
    }

    public static void arrayIndexScale(Class cls) {
        if (HAS_UNSAFE_ARRAY_OPERATIONS) {
            MEMORY_ACCESSOR.arrayIndexScale(cls);
        }
    }

    public static Field bufferAddressField() {
        Field field;
        Field field2;
        if (Android.isOnAndroidDevice()) {
            try {
                field2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                field2 = null;
            }
            if (field2 != null) {
                return field2;
            }
        }
        try {
            field = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            field = null;
        }
        if (field == null || field.getType() != Long.TYPE) {
            return null;
        }
        return field;
    }

    public static boolean determineAndroidSupportByAddressSize(Class cls) {
        if (!Android.isOnAndroidDevice()) {
            return false;
        }
        try {
            Class cls2 = MEMORY_CLASS;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static byte getByte(byte[] bArr, long j) {
        return MEMORY_ACCESSOR.getByte(BYTE_ARRAY_BASE_OFFSET + j, bArr);
    }

    public static byte getByteBigEndian(long j, Object obj) {
        return (byte) ((MEMORY_ACCESSOR.getInt((-4) & j, obj) >>> ((int) (((~j) & 3) << 3))) & 255);
    }

    public static byte getByteLittleEndian(long j, Object obj) {
        return (byte) ((MEMORY_ACCESSOR.getInt((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & 255);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.security.PrivilegedExceptionAction] */
    public static Unsafe getUnsafe() {
        try {
            return (Unsafe) AccessController.doPrivileged((PrivilegedExceptionAction) new Object());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void putByte(byte[] bArr, long j, byte b) {
        MEMORY_ACCESSOR.putByte(bArr, BYTE_ARRAY_BASE_OFFSET + j, b);
    }

    public static void putByteBigEndian(Object obj, long j, byte b) {
        long j2 = (-4) & j;
        int i = MEMORY_ACCESSOR.getInt(j2, obj);
        int i2 = ((~((int) j)) & 3) << 3;
        putInt(obj, j2, ((255 & b) << i2) | (i & (~(255 << i2))));
    }

    public static void putByteLittleEndian(Object obj, long j, byte b) {
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        putInt(obj, j2, ((255 & b) << i) | (MEMORY_ACCESSOR.getInt(j2, obj) & (~(255 << i))));
    }

    public static void putInt(Object obj, long j, int i) {
        MEMORY_ACCESSOR.putInt(obj, j, i);
    }

    public static void putLong(Object obj, long j, long j2) {
        MEMORY_ACCESSOR.putLong(obj, j, j2);
    }

    public static void putObject(long j, Object obj, Object obj2) {
        MEMORY_ACCESSOR.putObject(j, obj, obj2);
    }
}
