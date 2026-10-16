package androidx.datastore.preferences.protobuf;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class Utf8 {
    public static final ByteOutput processor;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class SafeProcessor extends ByteOutput {
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ SafeProcessor(int i) {
            this.$r8$classId = i;
        }

        public static int unsafeIncompleteStateFor(byte[] bArr, int i, long j, int i2) {
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        return Utf8.incompleteStateFor(i, UnsafeUtil.getByte(bArr, j), UnsafeUtil.getByte(bArr, j + 1));
                    }
                    throw new AssertionError();
                }
                return Utf8.incompleteStateFor(i, UnsafeUtil.getByte(bArr, j));
            }
            ByteOutput byteOutput = Utf8.processor;
            if (i > -12) {
                return -1;
            }
            return i;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0028  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x00f1  */
        @Override // androidx.datastore.preferences.protobuf.ByteOutput
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final String decodeUtf8(byte[] bArr, int i, int i2) {
            switch (this.$r8$classId) {
                case 0:
                    if ((i | i2 | ((bArr.length - i) - i2)) >= 0) {
                        int i3 = i + i2;
                        char[] cArr = new char[i2];
                        int i4 = 0;
                        while (i < i3) {
                            byte b = bArr[i];
                            if (b >= 0) {
                                i++;
                                cArr[i4] = (char) b;
                                i4++;
                            } else {
                                int i5 = i4;
                                while (i < i3) {
                                    int i6 = i + 1;
                                    byte b2 = bArr[i];
                                    if (b2 >= 0) {
                                        int i7 = i5 + 1;
                                        cArr[i5] = (char) b2;
                                        int i8 = i6;
                                        while (i8 < i3) {
                                            byte b3 = bArr[i8];
                                            if (b3 >= 0) {
                                                i8++;
                                                cArr[i7] = (char) b3;
                                                i7++;
                                            } else {
                                                i5 = i7;
                                                i = i8;
                                            }
                                        }
                                        i5 = i7;
                                        i = i8;
                                    } else if (b2 < -32) {
                                        if (i6 < i3) {
                                            i += 2;
                                            ByteOutput.access$700(b2, bArr[i6], cArr, i5);
                                            i5++;
                                        } else {
                                            throw InvalidProtocolBufferException.invalidUtf8();
                                        }
                                    } else if (b2 < -16) {
                                        if (i6 < i3 - 1) {
                                            int i9 = i + 2;
                                            i += 3;
                                            ByteOutput.access$900(b2, bArr[i6], bArr[i9], cArr, i5);
                                            i5++;
                                        } else {
                                            throw InvalidProtocolBufferException.invalidUtf8();
                                        }
                                    } else if (i6 < i3 - 2) {
                                        byte b4 = bArr[i6];
                                        int i10 = i + 3;
                                        byte b5 = bArr[i + 2];
                                        i += 4;
                                        ByteOutput.access$1000(b2, b4, b5, bArr[i10], cArr, i5);
                                        i5 += 2;
                                    } else {
                                        throw InvalidProtocolBufferException.invalidUtf8();
                                    }
                                }
                                return new String(cArr, 0, i5);
                            }
                        }
                        int i52 = i4;
                        while (i < i3) {
                        }
                        return new String(cArr, 0, i52);
                    }
                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
                default:
                    if ((i | i2 | ((bArr.length - i) - i2)) >= 0) {
                        int i11 = i + i2;
                        char[] cArr2 = new char[i2];
                        int i12 = 0;
                        while (i < i11) {
                            byte b6 = UnsafeUtil.getByte(bArr, i);
                            if (b6 >= 0) {
                                i++;
                                cArr2[i12] = (char) b6;
                                i12++;
                            } else {
                                int i13 = i12;
                                while (i < i11) {
                                    int i14 = i + 1;
                                    byte b7 = UnsafeUtil.getByte(bArr, i);
                                    if (b7 >= 0) {
                                        int i15 = i13 + 1;
                                        cArr2[i13] = (char) b7;
                                        while (i14 < i11) {
                                            byte b8 = UnsafeUtil.getByte(bArr, i14);
                                            if (b8 >= 0) {
                                                i14++;
                                                cArr2[i15] = (char) b8;
                                                i15++;
                                            } else {
                                                i13 = i15;
                                                i = i14;
                                            }
                                        }
                                        i13 = i15;
                                        i = i14;
                                    } else if (b7 < -32) {
                                        if (i14 < i11) {
                                            i += 2;
                                            ByteOutput.access$700(b7, UnsafeUtil.getByte(bArr, i14), cArr2, i13);
                                            i13++;
                                        } else {
                                            throw InvalidProtocolBufferException.invalidUtf8();
                                        }
                                    } else if (b7 < -16) {
                                        if (i14 < i11 - 1) {
                                            int i16 = i + 2;
                                            i += 3;
                                            ByteOutput.access$900(b7, UnsafeUtil.getByte(bArr, i14), UnsafeUtil.getByte(bArr, i16), cArr2, i13);
                                            i13++;
                                        } else {
                                            throw InvalidProtocolBufferException.invalidUtf8();
                                        }
                                    } else if (i14 < i11 - 2) {
                                        byte b9 = UnsafeUtil.getByte(bArr, i14);
                                        int i17 = i + 3;
                                        byte b10 = UnsafeUtil.getByte(bArr, i + 2);
                                        i += 4;
                                        ByteOutput.access$1000(b7, b9, b10, UnsafeUtil.getByte(bArr, i17), cArr2, i13);
                                        i13 += 2;
                                    } else {
                                        throw InvalidProtocolBufferException.invalidUtf8();
                                    }
                                }
                                return new String(cArr2, 0, i13);
                            }
                        }
                        int i132 = i12;
                        while (i < i11) {
                        }
                        return new String(cArr2, 0, i132);
                    }
                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:82:?, code lost:
        
            return r27 + r3;
         */
        @Override // androidx.datastore.preferences.protobuf.ByteOutput
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final int encodeUtf8(String str, byte[] bArr, int i, int i2) {
            int i3;
            int i4;
            char charAt;
            long j;
            char c;
            long j2;
            long j3;
            char c2;
            int i5;
            char charAt2;
            switch (this.$r8$classId) {
                case 0:
                    int length = str.length();
                    int i6 = i2 + i;
                    int i7 = 0;
                    while (i7 < length && (i4 = i7 + i) < i6 && (charAt = str.charAt(i7)) < 128) {
                        bArr[i4] = (byte) charAt;
                        i7++;
                    }
                    int i8 = i + i7;
                    while (i7 < length) {
                        char charAt3 = str.charAt(i7);
                        if (charAt3 < 128 && i8 < i6) {
                            bArr[i8] = (byte) charAt3;
                            i8++;
                        } else if (charAt3 < 2048 && i8 <= i6 - 2) {
                            int i9 = i8 + 1;
                            bArr[i8] = (byte) ((charAt3 >>> 6) | 960);
                            i8 += 2;
                            bArr[i9] = (byte) ((charAt3 & '?') | 128);
                        } else if ((charAt3 < 55296 || 57343 < charAt3) && i8 <= i6 - 3) {
                            bArr[i8] = (byte) ((charAt3 >>> '\f') | 480);
                            int i10 = i8 + 2;
                            bArr[i8 + 1] = (byte) (((charAt3 >>> 6) & 63) | 128);
                            i8 += 3;
                            bArr[i10] = (byte) ((charAt3 & '?') | 128);
                        } else {
                            if (i8 <= i6 - 4) {
                                int i11 = i7 + 1;
                                if (i11 != str.length()) {
                                    char charAt4 = str.charAt(i11);
                                    if (Character.isSurrogatePair(charAt3, charAt4)) {
                                        int codePoint = Character.toCodePoint(charAt3, charAt4);
                                        bArr[i8] = (byte) ((codePoint >>> 18) | 240);
                                        bArr[i8 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                        int i12 = i8 + 3;
                                        bArr[i8 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                        i8 += 4;
                                        bArr[i12] = (byte) ((codePoint & 63) | 128);
                                        i7 = i11;
                                    } else {
                                        i7 = i11;
                                    }
                                }
                                throw new UnpairedSurrogateException(i7 - 1, length);
                            }
                            if (55296 <= charAt3 && charAt3 <= 57343 && ((i3 = i7 + 1) == str.length() || !Character.isSurrogatePair(charAt3, str.charAt(i3)))) {
                                throw new UnpairedSurrogateException(i7, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + charAt3 + " at index " + i8);
                        }
                        i7++;
                    }
                    return i8;
                default:
                    long j4 = i;
                    long j5 = i2 + j4;
                    int length2 = str.length();
                    if (length2 <= i2 && bArr.length - i2 >= i) {
                        int i13 = 0;
                        while (true) {
                            j = 1;
                            c = 128;
                            if (i13 < length2 && (charAt2 = str.charAt(i13)) < 128) {
                                UnsafeUtil.putByte(bArr, j4, (byte) charAt2);
                                i13++;
                                j4 = 1 + j4;
                            }
                        }
                        if (i13 == length2) {
                            return (int) j4;
                        }
                        while (i13 < length2) {
                            char charAt5 = str.charAt(i13);
                            if (charAt5 < c && j4 < j5) {
                                UnsafeUtil.putByte(bArr, j4, (byte) charAt5);
                                c2 = c;
                                j2 = j;
                                j3 = j4 + j;
                            } else if (charAt5 < 2048 && j4 <= j5 - 2) {
                                j2 = j;
                                UnsafeUtil.putByte(bArr, j4, (byte) ((charAt5 >>> 6) | 960));
                                UnsafeUtil.putByte(bArr, j4 + j2, (byte) ((charAt5 & '?') | c));
                                j3 = j4 + 2;
                                c2 = c;
                            } else {
                                j2 = j;
                                if ((charAt5 >= 55296 && 57343 >= charAt5) || j4 > j5 - 3) {
                                    long j6 = j4;
                                    if (j6 <= j5 - 4) {
                                        int i14 = i13 + 1;
                                        if (i14 != length2) {
                                            char charAt6 = str.charAt(i14);
                                            if (Character.isSurrogatePair(charAt5, charAt6)) {
                                                int codePoint2 = Character.toCodePoint(charAt5, charAt6);
                                                UnsafeUtil.putByte(bArr, j6, (byte) ((codePoint2 >>> 18) | 240));
                                                c2 = 128;
                                                UnsafeUtil.putByte(bArr, j6 + j2, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                                UnsafeUtil.putByte(bArr, j6 + 2, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                                UnsafeUtil.putByte(bArr, j6 + 3, (byte) ((codePoint2 & 63) | 128));
                                                j3 = j6 + 4;
                                                i13 = i14;
                                            } else {
                                                i13 = i14;
                                            }
                                        }
                                        throw new UnpairedSurrogateException(i13 - 1, length2);
                                    }
                                    if (55296 <= charAt5 && charAt5 <= 57343 && ((i5 = i13 + 1) == length2 || !Character.isSurrogatePair(charAt5, str.charAt(i5)))) {
                                        throw new UnpairedSurrogateException(i13, length2);
                                    }
                                    throw new ArrayIndexOutOfBoundsException("Failed writing " + charAt5 + " at index " + j6);
                                }
                                UnsafeUtil.putByte(bArr, j4, (byte) ((charAt5 >>> '\f') | 480));
                                long j7 = j4;
                                UnsafeUtil.putByte(bArr, j4 + j2, (byte) (((charAt5 >>> 6) & 63) | 128));
                                j3 = j7 + 3;
                                UnsafeUtil.putByte(bArr, j7 + 2, (byte) ((charAt5 & '?') | 128));
                                c2 = 128;
                            }
                            i13++;
                            c = c2;
                            j4 = j3;
                            j = j2;
                        }
                        return (int) j4;
                    }
                    throw new ArrayIndexOutOfBoundsException("Failed writing " + str.charAt(length2 - 1) + " at index " + (i + i2));
            }
        }

        @Override // androidx.datastore.preferences.protobuf.ByteOutput
        public final int partialIsValidUtf8(byte[] bArr, int i, int i2) {
            int i3;
            long j;
            int i4 = i;
            switch (this.$r8$classId) {
                case 0:
                    break;
                default:
                    if ((i4 | i2 | (bArr.length - i2)) >= 0) {
                        long j2 = i4;
                        int i5 = (int) (i2 - j2);
                        long j3 = 1;
                        if (i5 < 16) {
                            i3 = 0;
                        } else {
                            long j4 = j2;
                            i3 = 0;
                            while (true) {
                                if (i3 < i5) {
                                    long j5 = j4 + 1;
                                    if (UnsafeUtil.getByte(bArr, j4) >= 0) {
                                        i3++;
                                        j4 = j5;
                                    }
                                } else {
                                    i3 = i5;
                                }
                            }
                        }
                        int i6 = i5 - i3;
                        long j6 = j2 + i3;
                        while (true) {
                            byte b = 0;
                            while (true) {
                                if (i6 > 0) {
                                    long j7 = j6 + j3;
                                    b = UnsafeUtil.getByte(bArr, j6);
                                    if (b >= 0) {
                                        i6--;
                                        j6 = j7;
                                    } else {
                                        j6 = j7;
                                    }
                                }
                            }
                            if (i6 == 0) {
                                return 0;
                            }
                            int i7 = i6 - 1;
                            if (b < -32) {
                                if (i7 == 0) {
                                    return b;
                                }
                                i6 -= 2;
                                if (b >= -62) {
                                    long j8 = j6 + j3;
                                    if (UnsafeUtil.getByte(bArr, j6) <= -65) {
                                        j = j3;
                                        j6 = j8;
                                        j3 = j;
                                    }
                                }
                            } else if (b < -16) {
                                if (i7 < 2) {
                                    return unsafeIncompleteStateFor(bArr, b, j6, i7);
                                }
                                i6 -= 3;
                                j = j3;
                                long j9 = j6 + j;
                                byte b2 = UnsafeUtil.getByte(bArr, j6);
                                if (b2 <= -65 && ((b != -32 || b2 >= -96) && (b != -19 || b2 < -96))) {
                                    j6 += 2;
                                    if (UnsafeUtil.getByte(bArr, j9) <= -65) {
                                        j3 = j;
                                    }
                                }
                            } else {
                                j = j3;
                                if (i7 < 3) {
                                    return unsafeIncompleteStateFor(bArr, b, j6, i7);
                                }
                                i6 -= 4;
                                long j10 = j6 + j;
                                byte b3 = UnsafeUtil.getByte(bArr, j6);
                                if (b3 <= -65) {
                                    if ((((b3 + 112) + (b << 28)) >> 30) == 0) {
                                        long j11 = 2 + j6;
                                        if (UnsafeUtil.getByte(bArr, j10) <= -65) {
                                            j6 += 3;
                                            if (UnsafeUtil.getByte(bArr, j11) <= -65) {
                                                j3 = j;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return -1;
                    }
                    throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i4), Integer.valueOf(i2)));
            }
            while (i4 < i2 && bArr[i4] >= 0) {
                i4++;
            }
            if (i4 < i2) {
                while (i4 < i2) {
                    int i8 = i4 + 1;
                    byte b4 = bArr[i4];
                    if (b4 < 0) {
                        if (b4 < -32) {
                            if (i8 >= i2) {
                                return b4;
                            }
                            if (b4 >= -62) {
                                i4 += 2;
                                if (bArr[i8] > -65) {
                                }
                            }
                            return -1;
                        }
                        if (b4 < -16) {
                            if (i8 >= i2 - 1) {
                                return Utf8.access$1100(bArr, i8, i2);
                            }
                            int i9 = i4 + 2;
                            byte b5 = bArr[i8];
                            if (b5 <= -65 && ((b4 != -32 || b5 >= -96) && (b4 != -19 || b5 < -96))) {
                                i4 += 3;
                                if (bArr[i9] > -65) {
                                }
                            }
                            return -1;
                        }
                        if (i8 >= i2 - 2) {
                            return Utf8.access$1100(bArr, i8, i2);
                        }
                        int i10 = i4 + 2;
                        byte b6 = bArr[i8];
                        if (b6 <= -65) {
                            if ((((b6 + 112) + (b4 << 28)) >> 30) == 0) {
                                int i11 = i4 + 3;
                                if (bArr[i10] <= -65) {
                                    i4 += 4;
                                    if (bArr[i11] > -65) {
                                    }
                                }
                            }
                        }
                        return -1;
                    }
                    i4 = i8;
                }
            }
            return 0;
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class UnpairedSurrogateException extends IllegalArgumentException {
        public UnpairedSurrogateException(int i, int i2) {
            super("Unpaired surrogate at index " + i + " of " + i2);
        }
    }

    static {
        SafeProcessor safeProcessor;
        if (UnsafeUtil.HAS_UNSAFE_ARRAY_OPERATIONS && UnsafeUtil.HAS_UNSAFE_BYTEBUFFER_OPERATIONS && !Android.isOnAndroidDevice()) {
            safeProcessor = new SafeProcessor(1);
        } else {
            safeProcessor = new SafeProcessor(0);
        }
        processor = safeProcessor;
    }

    public static int access$1100(byte[] bArr, int i, int i2) {
        byte b = bArr[i - 1];
        int i3 = i2 - i;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    return incompleteStateFor(b, bArr[i], bArr[i + 1]);
                }
                throw new AssertionError();
            }
            return incompleteStateFor(b, bArr[i]);
        }
        if (b > -12) {
            return -1;
        }
        return b;
    }

    public static int encodedLength(String str) {
        int length = str.length();
        int i = 0;
        int i2 = 0;
        while (i2 < length && str.charAt(i2) < 128) {
            i2++;
        }
        int i3 = length;
        while (true) {
            if (i2 >= length) {
                break;
            }
            char charAt = str.charAt(i2);
            if (charAt < 2048) {
                i3 += (127 - charAt) >>> 31;
                i2++;
            } else {
                int length2 = str.length();
                while (i2 < length2) {
                    char charAt2 = str.charAt(i2);
                    if (charAt2 < 2048) {
                        i += (127 - charAt2) >>> 31;
                    } else {
                        i += 2;
                        if (55296 <= charAt2 && charAt2 <= 57343) {
                            if (Character.codePointAt(str, i2) >= 65536) {
                                i2++;
                            } else {
                                throw new UnpairedSurrogateException(i2, length2);
                            }
                        }
                    }
                    i2++;
                }
                i3 += i;
            }
        }
        if (i3 >= length) {
            return i3;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (i3 + 4294967296L));
    }

    public static int incompleteStateFor(int i, int i2) {
        if (i > -12 || i2 > -65) {
            return -1;
        }
        return i ^ (i2 << 8);
    }

    public static int incompleteStateFor(int i, int i2, int i3) {
        if (i > -12 || i2 > -65 || i3 > -65) {
            return -1;
        }
        return (i ^ (i2 << 8)) ^ (i3 << 16);
    }
}
