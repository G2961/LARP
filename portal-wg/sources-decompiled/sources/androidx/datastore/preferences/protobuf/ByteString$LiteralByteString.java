package androidx.datastore.preferences.protobuf;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class ByteString$LiteralByteString implements Iterable, Serializable {
    public static final ByteString$LiteralByteString EMPTY = new ByteString$LiteralByteString(Internal.EMPTY_BYTE_ARRAY);
    public static final ByteString$ArraysByteArrayCopier byteArrayCopier;
    public final byte[] bytes;
    public int hash = 0;

    static {
        ByteString$ArraysByteArrayCopier byteString$ArraysByteArrayCopier;
        if (Android.isOnAndroidDevice()) {
            byteString$ArraysByteArrayCopier = new ByteString$ArraysByteArrayCopier(1);
        } else {
            byteString$ArraysByteArrayCopier = new ByteString$ArraysByteArrayCopier(0);
        }
        byteArrayCopier = byteString$ArraysByteArrayCopier;
    }

    public ByteString$LiteralByteString(byte[] bArr) {
        bArr.getClass();
        this.bytes = bArr;
    }

    public static ByteString$LiteralByteString copyFrom(byte[] bArr, int i, int i2) {
        byte[] copyOfRange;
        int i3 = i + i2;
        int length = bArr.length;
        if (((i3 - i) | i | i3 | (length - i3)) < 0) {
            if (i >= 0) {
                if (i3 < i) {
                    throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i + ", " + i3);
                }
                throw new IndexOutOfBoundsException("End index: " + i3 + " >= " + length);
            }
            throw new IndexOutOfBoundsException("Beginning index: " + i + " < 0");
        }
        switch (byteArrayCopier.$r8$classId) {
            case 0:
                copyOfRange = Arrays.copyOfRange(bArr, i, i2 + i);
                break;
            default:
                copyOfRange = new byte[i2];
                System.arraycopy(bArr, i, copyOfRange, 0, i2);
                break;
        }
        return new ByteString$LiteralByteString(copyOfRange);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof ByteString$LiteralByteString) && size() == ((ByteString$LiteralByteString) obj).size()) {
                if (size() != 0) {
                    if (obj instanceof ByteString$LiteralByteString) {
                        ByteString$LiteralByteString byteString$LiteralByteString = (ByteString$LiteralByteString) obj;
                        int i = this.hash;
                        int i2 = byteString$LiteralByteString.hash;
                        if (i == 0 || i2 == 0 || i == i2) {
                            int size = size();
                            if (size <= byteString$LiteralByteString.size()) {
                                if (size <= byteString$LiteralByteString.size()) {
                                    byte[] bArr = byteString$LiteralByteString.bytes;
                                    int offsetIntoBytes = getOffsetIntoBytes() + size;
                                    int offsetIntoBytes2 = getOffsetIntoBytes();
                                    int offsetIntoBytes3 = byteString$LiteralByteString.getOffsetIntoBytes();
                                    while (offsetIntoBytes2 < offsetIntoBytes) {
                                        if (this.bytes[offsetIntoBytes2] != bArr[offsetIntoBytes3]) {
                                            return false;
                                        }
                                        offsetIntoBytes2++;
                                        offsetIntoBytes3++;
                                    }
                                    return true;
                                }
                                throw new IllegalArgumentException("Ran off end of other: 0, " + size + ", " + byteString$LiteralByteString.size());
                            }
                            throw new IllegalArgumentException("Length too large: " + size + size());
                        }
                        return false;
                    }
                    return obj.equals(this);
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public int getOffsetIntoBytes() {
        return 0;
    }

    public final int hashCode() {
        int i = this.hash;
        if (i == 0) {
            int size = size();
            int offsetIntoBytes = getOffsetIntoBytes();
            int i2 = size;
            for (int i3 = offsetIntoBytes; i3 < offsetIntoBytes + size; i3++) {
                i2 = (i2 * 31) + this.bytes[i3];
            }
            if (i2 == 0) {
                i2 = 1;
            }
            this.hash = i2;
            return i2;
        }
        return i;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new Iterator() { // from class: androidx.datastore.preferences.protobuf.ByteString$1
            public final int limit;
            public int position = 0;

            {
                this.limit = ByteString$LiteralByteString.this.size();
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                if (this.position < this.limit) {
                    return true;
                }
                return false;
            }

            @Override // java.util.Iterator
            public final Object next() {
                int i = this.position;
                if (i < this.limit) {
                    this.position = i + 1;
                    return Byte.valueOf(ByteString$LiteralByteString.this.bytes[i]);
                }
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public final void remove() {
                throw new UnsupportedOperationException();
            }
        };
    }

    public int size() {
        return this.bytes.length;
    }

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }
}
