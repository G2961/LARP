package androidx.collection;

import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.datastore.preferences.protobuf.ByteString$LiteralByteString;
import androidx.datastore.preferences.protobuf.CodedInputStream$StreamDecoder;
import androidx.datastore.preferences.protobuf.ExtensionRegistryLite;
import androidx.datastore.preferences.protobuf.Internal;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.datastore.preferences.protobuf.LazyStringList;
import androidx.datastore.preferences.protobuf.Protobuf;
import androidx.datastore.preferences.protobuf.Schema;
import androidx.datastore.preferences.protobuf.Utf8;
import androidx.datastore.preferences.protobuf.WireFormat$FieldType;
import androidx.recyclerview.widget.RecyclerView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class CircularArray {
    public int capacityBitmask;
    public Object elements;
    public int head;
    public int tail;

    public CircularArray() {
        int highestOneBit = Integer.bitCount(8) != 1 ? Integer.highestOneBit(7) << 1 : 8;
        this.capacityBitmask = highestOneBit - 1;
        this.elements = new Object[highestOneBit];
    }

    public void addLast(Object obj) {
        Object[] objArr = (Object[]) this.elements;
        int i = this.tail;
        objArr[i] = obj;
        int i2 = this.capacityBitmask & (i + 1);
        this.tail = i2;
        int i3 = this.head;
        if (i2 == i3) {
            int length = objArr.length;
            int i4 = length - i3;
            int i5 = length << 1;
            if (i5 >= 0) {
                Object[] objArr2 = new Object[i5];
                ArraysKt.copyInto(objArr, objArr2, 0, i3, length);
                ArraysKt.copyInto((Object[]) this.elements, objArr2, i4, 0, this.head);
                this.elements = objArr2;
                this.head = 0;
                this.tail = length;
                this.capacityBitmask = i5 - 1;
                return;
            }
            throw new RuntimeException("Max array capacity exceeded");
        }
    }

    public void addPosition(int i, int i2) {
        if (i >= 0) {
            if (i2 >= 0) {
                int i3 = this.capacityBitmask;
                int i4 = i3 * 2;
                int[] iArr = (int[]) this.elements;
                if (iArr == null) {
                    int[] iArr2 = new int[4];
                    this.elements = iArr2;
                    Arrays.fill(iArr2, -1);
                } else if (i4 >= iArr.length) {
                    int[] iArr3 = new int[i3 * 4];
                    this.elements = iArr3;
                    System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                }
                int[] iArr4 = (int[]) this.elements;
                iArr4[i4] = i;
                iArr4[i4 + 1] = i2;
                this.capacityBitmask++;
                return;
            }
            throw new IllegalArgumentException("Pixel distance must be non-negative");
        }
        throw new IllegalArgumentException("Layout positions must be non-negative");
    }

    public void collectPrefetchPositionsFromView(RecyclerView recyclerView, boolean z) {
        this.capacityBitmask = 0;
        int[] iArr = (int[]) this.elements;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.mLayout;
        if (recyclerView.mAdapter != null && layoutManager != null && layoutManager.mItemPrefetchEnabled) {
            if (z) {
                if (!recyclerView.mAdapterHelper.hasPendingUpdates()) {
                    layoutManager.collectInitialPrefetchPositions(recyclerView.mAdapter.getItemCount(), this);
                }
            } else if (!recyclerView.hasPendingAdapterUpdates()) {
                layoutManager.collectAdjacentPrefetchPositions(this.head, this.tail, recyclerView.mState, this);
            }
            int i = this.capacityBitmask;
            if (i > layoutManager.mPrefetchMaxCountObserved) {
                layoutManager.mPrefetchMaxCountObserved = i;
                layoutManager.mPrefetchMaxObservedInInitialPrefetch = z;
                recyclerView.mRecycler.updateViewCacheSize();
            }
        }
    }

    public Object get(int i) {
        if (i >= 0 && i < size()) {
            Object obj = ((Object[]) this.elements)[this.capacityBitmask & (this.head + i)];
            Intrinsics.checkNotNull(obj);
            return obj;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public int getFieldNumber() {
        int i = this.capacityBitmask;
        if (i != 0) {
            this.head = i;
            this.capacityBitmask = 0;
        } else {
            this.head = ((CodedInputStream$StreamDecoder) this.elements).readTag();
        }
        int i2 = this.head;
        if (i2 != 0 && i2 != this.tail) {
            return i2 >>> 3;
        }
        return Integer.MAX_VALUE;
    }

    public int getTag() {
        return this.head;
    }

    public boolean readBool() {
        requireWireType$1(0);
        return ((CodedInputStream$StreamDecoder) this.elements).readBool();
    }

    public void readBoolList(List list) {
        int readTag;
        CodedInputStream$StreamDecoder codedInputStream$StreamDecoder = (CodedInputStream$StreamDecoder) this.elements;
        int i = this.head & 7;
        if (i != 0) {
            if (i == 2) {
                int totalBytesRead = codedInputStream$StreamDecoder.getTotalBytesRead() + codedInputStream$StreamDecoder.readUInt32();
                do {
                    list.add(Boolean.valueOf(codedInputStream$StreamDecoder.readBool()));
                } while (codedInputStream$StreamDecoder.getTotalBytesRead() < totalBytesRead);
                requirePosition$1(totalBytesRead);
                return;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            list.add(Boolean.valueOf(codedInputStream$StreamDecoder.readBool()));
            if (codedInputStream$StreamDecoder.isAtEnd()) {
                return;
            } else {
                readTag = codedInputStream$StreamDecoder.readTag();
            }
        } while (readTag == this.head);
        this.capacityBitmask = readTag;
    }

    public ByteString$LiteralByteString readBytes() {
        requireWireType$1(2);
        CodedInputStream$StreamDecoder codedInputStream$StreamDecoder = (CodedInputStream$StreamDecoder) this.elements;
        byte[] bArr = codedInputStream$StreamDecoder.buffer;
        int readRawVarint32 = codedInputStream$StreamDecoder.readRawVarint32();
        int i = codedInputStream$StreamDecoder.bufferSize;
        int i2 = codedInputStream$StreamDecoder.pos;
        if (readRawVarint32 <= i - i2 && readRawVarint32 > 0) {
            ByteString$LiteralByteString copyFrom = ByteString$LiteralByteString.copyFrom(bArr, i2, readRawVarint32);
            codedInputStream$StreamDecoder.pos += readRawVarint32;
            return copyFrom;
        }
        if (readRawVarint32 == 0) {
            return ByteString$LiteralByteString.EMPTY;
        }
        byte[] readRawBytesSlowPathOneChunk = codedInputStream$StreamDecoder.readRawBytesSlowPathOneChunk(readRawVarint32);
        if (readRawBytesSlowPathOneChunk != null) {
            return ByteString$LiteralByteString.copyFrom(readRawBytesSlowPathOneChunk, 0, readRawBytesSlowPathOneChunk.length);
        }
        int i3 = codedInputStream$StreamDecoder.pos;
        int i4 = codedInputStream$StreamDecoder.bufferSize;
        int i5 = i4 - i3;
        codedInputStream$StreamDecoder.totalBytesRetired += i4;
        codedInputStream$StreamDecoder.pos = 0;
        codedInputStream$StreamDecoder.bufferSize = 0;
        ArrayList readRawBytesSlowPathRemainingChunks = codedInputStream$StreamDecoder.readRawBytesSlowPathRemainingChunks(readRawVarint32 - i5);
        byte[] bArr2 = new byte[readRawVarint32];
        System.arraycopy(bArr, i3, bArr2, 0, i5);
        Iterator it = readRawBytesSlowPathRemainingChunks.iterator();
        while (it.hasNext()) {
            byte[] bArr3 = (byte[]) it.next();
            System.arraycopy(bArr3, 0, bArr2, i5, bArr3.length);
            i5 += bArr3.length;
        }
        ByteString$LiteralByteString byteString$LiteralByteString = ByteString$LiteralByteString.EMPTY;
        return new ByteString$LiteralByteString(bArr2);
    }

    public void readBytesList(List list) {
        int readTag;
        CodedInputStream$StreamDecoder codedInputStream$StreamDecoder = (CodedInputStream$StreamDecoder) this.elements;
        if ((this.head & 7) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            list.add(readBytes());
            if (codedInputStream$StreamDecoder.isAtEnd()) {
                return;
            } else {
                readTag = codedInputStream$StreamDecoder.readTag();
            }
        } while (readTag == this.head);
        this.capacityBitmask = readTag;
    }

    public double readDouble() {
        requireWireType$1(1);
        return ((CodedInputStream$StreamDecoder) this.elements).readDouble();
    }

    public void readDoubleList(List list) {
        int readTag;
        CodedInputStream$StreamDecoder codedInputStream$StreamDecoder = (CodedInputStream$StreamDecoder) this.elements;
        int i = this.head & 7;
        if (i != 1) {
            if (i == 2) {
                int readUInt32 = codedInputStream$StreamDecoder.readUInt32();
                if ((readUInt32 & 7) == 0) {
                    int totalBytesRead = codedInputStream$StreamDecoder.getTotalBytesRead() + readUInt32;
                    do {
                        list.add(Double.valueOf(codedInputStream$StreamDecoder.readDouble()));
                    } while (codedInputStream$StreamDecoder.getTotalBytesRead() < totalBytesRead);
                    return;
                }
                throw InvalidProtocolBufferException.parseFailure();
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            list.add(Double.valueOf(codedInputStream$StreamDecoder.readDouble()));
            if (codedInputStream$StreamDecoder.isAtEnd()) {
                return;
            } else {
                readTag = codedInputStream$StreamDecoder.readTag();
            }
        } while (readTag == this.head);
        this.capacityBitmask = readTag;
    }

    public int readEnum() {
        requireWireType$1(0);
        return ((CodedInputStream$StreamDecoder) this.elements).readEnum();
    }

    public void readEnumList(List list) {
        int readTag;
        CodedInputStream$StreamDecoder codedInputStream$StreamDecoder = (CodedInputStream$StreamDecoder) this.elements;
        int i = this.head & 7;
        if (i != 0) {
            if (i == 2) {
                int totalBytesRead = codedInputStream$StreamDecoder.getTotalBytesRead() + codedInputStream$StreamDecoder.readUInt32();
                do {
                    list.add(Integer.valueOf(codedInputStream$StreamDecoder.readEnum()));
                } while (codedInputStream$StreamDecoder.getTotalBytesRead() < totalBytesRead);
                requirePosition$1(totalBytesRead);
                return;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            list.add(Integer.valueOf(codedInputStream$StreamDecoder.readEnum()));
            if (codedInputStream$StreamDecoder.isAtEnd()) {
                return;
            } else {
                readTag = codedInputStream$StreamDecoder.readTag();
            }
        } while (readTag == this.head);
        this.capacityBitmask = readTag;
    }

    public Object readField$1(WireFormat$FieldType wireFormat$FieldType, Class cls, ExtensionRegistryLite extensionRegistryLite) {
        switch (wireFormat$FieldType.ordinal()) {
            case 0:
                return Double.valueOf(readDouble());
            case 1:
                return Float.valueOf(readFloat());
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                return Long.valueOf(readInt64());
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                return Long.valueOf(readUInt64());
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                return Integer.valueOf(readInt32());
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                return Long.valueOf(readFixed64());
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                return Integer.valueOf(readFixed32());
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                return Boolean.valueOf(readBool());
            case 8:
                return readStringRequireUtf8();
            case 9:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                requireWireType$1(2);
                return readMessage$1(Protobuf.INSTANCE.schemaFor(cls), extensionRegistryLite);
            case 11:
                return readBytes();
            case 12:
                return Integer.valueOf(readUInt32());
            case 13:
                return Integer.valueOf(readEnum());
            case 14:
                return Integer.valueOf(readSFixed32());
            case 15:
                return Long.valueOf(readSFixed64());
            case 16:
                return Integer.valueOf(readSInt32());
            case 17:
                return Long.valueOf(readSInt64());
        }
    }

    public int readFixed32() {
        requireWireType$1(5);
        return ((CodedInputStream$StreamDecoder) this.elements).readFixed32();
    }

    public void readFixed32List(List list) {
        int readTag;
        CodedInputStream$StreamDecoder codedInputStream$StreamDecoder = (CodedInputStream$StreamDecoder) this.elements;
        int i = this.head & 7;
        if (i != 2) {
            if (i != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(Integer.valueOf(codedInputStream$StreamDecoder.readFixed32()));
                if (!codedInputStream$StreamDecoder.isAtEnd()) {
                    readTag = codedInputStream$StreamDecoder.readTag();
                } else {
                    return;
                }
            } while (readTag == this.head);
            this.capacityBitmask = readTag;
            return;
        }
        int readUInt32 = codedInputStream$StreamDecoder.readUInt32();
        if ((readUInt32 & 3) == 0) {
            int totalBytesRead = codedInputStream$StreamDecoder.getTotalBytesRead() + readUInt32;
            do {
                list.add(Integer.valueOf(codedInputStream$StreamDecoder.readFixed32()));
            } while (codedInputStream$StreamDecoder.getTotalBytesRead() < totalBytesRead);
            return;
        }
        throw InvalidProtocolBufferException.parseFailure();
    }

    public long readFixed64() {
        requireWireType$1(1);
        return ((CodedInputStream$StreamDecoder) this.elements).readFixed64();
    }

    public void readFixed64List(List list) {
        int readTag;
        CodedInputStream$StreamDecoder codedInputStream$StreamDecoder = (CodedInputStream$StreamDecoder) this.elements;
        int i = this.head & 7;
        if (i != 1) {
            if (i == 2) {
                int readUInt32 = codedInputStream$StreamDecoder.readUInt32();
                if ((readUInt32 & 7) == 0) {
                    int totalBytesRead = codedInputStream$StreamDecoder.getTotalBytesRead() + readUInt32;
                    do {
                        list.add(Long.valueOf(codedInputStream$StreamDecoder.readFixed64()));
                    } while (codedInputStream$StreamDecoder.getTotalBytesRead() < totalBytesRead);
                    return;
                }
                throw InvalidProtocolBufferException.parseFailure();
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            list.add(Long.valueOf(codedInputStream$StreamDecoder.readFixed64()));
            if (codedInputStream$StreamDecoder.isAtEnd()) {
                return;
            } else {
                readTag = codedInputStream$StreamDecoder.readTag();
            }
        } while (readTag == this.head);
        this.capacityBitmask = readTag;
    }

    public float readFloat() {
        requireWireType$1(5);
        return ((CodedInputStream$StreamDecoder) this.elements).readFloat();
    }

    public void readFloatList(List list) {
        int readTag;
        CodedInputStream$StreamDecoder codedInputStream$StreamDecoder = (CodedInputStream$StreamDecoder) this.elements;
        int i = this.head & 7;
        if (i != 2) {
            if (i != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(Float.valueOf(codedInputStream$StreamDecoder.readFloat()));
                if (!codedInputStream$StreamDecoder.isAtEnd()) {
                    readTag = codedInputStream$StreamDecoder.readTag();
                } else {
                    return;
                }
            } while (readTag == this.head);
            this.capacityBitmask = readTag;
            return;
        }
        int readUInt32 = codedInputStream$StreamDecoder.readUInt32();
        if ((readUInt32 & 3) == 0) {
            int totalBytesRead = codedInputStream$StreamDecoder.getTotalBytesRead() + readUInt32;
            do {
                list.add(Float.valueOf(codedInputStream$StreamDecoder.readFloat()));
            } while (codedInputStream$StreamDecoder.getTotalBytesRead() < totalBytesRead);
            return;
        }
        throw InvalidProtocolBufferException.parseFailure();
    }

    public Object readGroup$1(Schema schema, ExtensionRegistryLite extensionRegistryLite) {
        int i = this.tail;
        this.tail = ((this.head >>> 3) << 3) | 4;
        try {
            Object newInstance = schema.newInstance();
            schema.mergeFrom(newInstance, this, extensionRegistryLite);
            schema.makeImmutable(newInstance);
            if (this.head == this.tail) {
                return newInstance;
            }
            throw InvalidProtocolBufferException.parseFailure();
        } finally {
            this.tail = i;
        }
    }

    public Object readGroupBySchemaWithCheck(Schema schema, ExtensionRegistryLite extensionRegistryLite) {
        requireWireType$1(3);
        return readGroup$1(schema, extensionRegistryLite);
    }

    public void readGroupList(List list, Schema schema, ExtensionRegistryLite extensionRegistryLite) {
        int readTag;
        CodedInputStream$StreamDecoder codedInputStream$StreamDecoder = (CodedInputStream$StreamDecoder) this.elements;
        int i = this.head;
        if ((i & 7) != 3) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            list.add(readGroup$1(schema, extensionRegistryLite));
            if (!codedInputStream$StreamDecoder.isAtEnd() && this.capacityBitmask == 0) {
                readTag = codedInputStream$StreamDecoder.readTag();
            } else {
                return;
            }
        } while (readTag == i);
        this.capacityBitmask = readTag;
    }

    public int readInt32() {
        requireWireType$1(0);
        return ((CodedInputStream$StreamDecoder) this.elements).readInt32();
    }

    public void readInt32List(List list) {
        int readTag;
        CodedInputStream$StreamDecoder codedInputStream$StreamDecoder = (CodedInputStream$StreamDecoder) this.elements;
        int i = this.head & 7;
        if (i != 0) {
            if (i == 2) {
                int totalBytesRead = codedInputStream$StreamDecoder.getTotalBytesRead() + codedInputStream$StreamDecoder.readUInt32();
                do {
                    list.add(Integer.valueOf(codedInputStream$StreamDecoder.readInt32()));
                } while (codedInputStream$StreamDecoder.getTotalBytesRead() < totalBytesRead);
                requirePosition$1(totalBytesRead);
                return;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            list.add(Integer.valueOf(codedInputStream$StreamDecoder.readInt32()));
            if (codedInputStream$StreamDecoder.isAtEnd()) {
                return;
            } else {
                readTag = codedInputStream$StreamDecoder.readTag();
            }
        } while (readTag == this.head);
        this.capacityBitmask = readTag;
    }

    public long readInt64() {
        requireWireType$1(0);
        return ((CodedInputStream$StreamDecoder) this.elements).readInt64();
    }

    public void readInt64List(List list) {
        int readTag;
        CodedInputStream$StreamDecoder codedInputStream$StreamDecoder = (CodedInputStream$StreamDecoder) this.elements;
        int i = this.head & 7;
        if (i != 0) {
            if (i == 2) {
                int totalBytesRead = codedInputStream$StreamDecoder.getTotalBytesRead() + codedInputStream$StreamDecoder.readUInt32();
                do {
                    list.add(Long.valueOf(codedInputStream$StreamDecoder.readInt64()));
                } while (codedInputStream$StreamDecoder.getTotalBytesRead() < totalBytesRead);
                requirePosition$1(totalBytesRead);
                return;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            list.add(Long.valueOf(codedInputStream$StreamDecoder.readInt64()));
            if (codedInputStream$StreamDecoder.isAtEnd()) {
                return;
            } else {
                readTag = codedInputStream$StreamDecoder.readTag();
            }
        } while (readTag == this.head);
        this.capacityBitmask = readTag;
    }

    public Object readMessage$1(Schema schema, ExtensionRegistryLite extensionRegistryLite) {
        CodedInputStream$StreamDecoder codedInputStream$StreamDecoder = (CodedInputStream$StreamDecoder) this.elements;
        int readUInt32 = codedInputStream$StreamDecoder.readUInt32();
        if (codedInputStream$StreamDecoder.recursionDepth < 100) {
            int pushLimit = codedInputStream$StreamDecoder.pushLimit(readUInt32);
            Object newInstance = schema.newInstance();
            codedInputStream$StreamDecoder.recursionDepth++;
            schema.mergeFrom(newInstance, this, extensionRegistryLite);
            schema.makeImmutable(newInstance);
            codedInputStream$StreamDecoder.checkLastTagWas(0);
            codedInputStream$StreamDecoder.recursionDepth--;
            codedInputStream$StreamDecoder.popLimit(pushLimit);
            return newInstance;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    public Object readMessageBySchemaWithCheck(Schema schema, ExtensionRegistryLite extensionRegistryLite) {
        requireWireType$1(2);
        return readMessage$1(schema, extensionRegistryLite);
    }

    public int readSFixed32() {
        requireWireType$1(5);
        return ((CodedInputStream$StreamDecoder) this.elements).readSFixed32();
    }

    public void readSFixed32List(List list) {
        int readTag;
        CodedInputStream$StreamDecoder codedInputStream$StreamDecoder = (CodedInputStream$StreamDecoder) this.elements;
        int i = this.head & 7;
        if (i != 2) {
            if (i != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(Integer.valueOf(codedInputStream$StreamDecoder.readSFixed32()));
                if (!codedInputStream$StreamDecoder.isAtEnd()) {
                    readTag = codedInputStream$StreamDecoder.readTag();
                } else {
                    return;
                }
            } while (readTag == this.head);
            this.capacityBitmask = readTag;
            return;
        }
        int readUInt32 = codedInputStream$StreamDecoder.readUInt32();
        if ((readUInt32 & 3) == 0) {
            int totalBytesRead = codedInputStream$StreamDecoder.getTotalBytesRead() + readUInt32;
            do {
                list.add(Integer.valueOf(codedInputStream$StreamDecoder.readSFixed32()));
            } while (codedInputStream$StreamDecoder.getTotalBytesRead() < totalBytesRead);
            return;
        }
        throw InvalidProtocolBufferException.parseFailure();
    }

    public long readSFixed64() {
        requireWireType$1(1);
        return ((CodedInputStream$StreamDecoder) this.elements).readSFixed64();
    }

    public void readSFixed64List(List list) {
        int readTag;
        CodedInputStream$StreamDecoder codedInputStream$StreamDecoder = (CodedInputStream$StreamDecoder) this.elements;
        int i = this.head & 7;
        if (i != 1) {
            if (i == 2) {
                int readUInt32 = codedInputStream$StreamDecoder.readUInt32();
                if ((readUInt32 & 7) == 0) {
                    int totalBytesRead = codedInputStream$StreamDecoder.getTotalBytesRead() + readUInt32;
                    do {
                        list.add(Long.valueOf(codedInputStream$StreamDecoder.readSFixed64()));
                    } while (codedInputStream$StreamDecoder.getTotalBytesRead() < totalBytesRead);
                    return;
                }
                throw InvalidProtocolBufferException.parseFailure();
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            list.add(Long.valueOf(codedInputStream$StreamDecoder.readSFixed64()));
            if (codedInputStream$StreamDecoder.isAtEnd()) {
                return;
            } else {
                readTag = codedInputStream$StreamDecoder.readTag();
            }
        } while (readTag == this.head);
        this.capacityBitmask = readTag;
    }

    public int readSInt32() {
        requireWireType$1(0);
        return ((CodedInputStream$StreamDecoder) this.elements).readSInt32();
    }

    public void readSInt32List(List list) {
        int readTag;
        CodedInputStream$StreamDecoder codedInputStream$StreamDecoder = (CodedInputStream$StreamDecoder) this.elements;
        int i = this.head & 7;
        if (i != 0) {
            if (i == 2) {
                int totalBytesRead = codedInputStream$StreamDecoder.getTotalBytesRead() + codedInputStream$StreamDecoder.readUInt32();
                do {
                    list.add(Integer.valueOf(codedInputStream$StreamDecoder.readSInt32()));
                } while (codedInputStream$StreamDecoder.getTotalBytesRead() < totalBytesRead);
                requirePosition$1(totalBytesRead);
                return;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            list.add(Integer.valueOf(codedInputStream$StreamDecoder.readSInt32()));
            if (codedInputStream$StreamDecoder.isAtEnd()) {
                return;
            } else {
                readTag = codedInputStream$StreamDecoder.readTag();
            }
        } while (readTag == this.head);
        this.capacityBitmask = readTag;
    }

    public long readSInt64() {
        requireWireType$1(0);
        return ((CodedInputStream$StreamDecoder) this.elements).readSInt64();
    }

    public void readSInt64List(List list) {
        int readTag;
        CodedInputStream$StreamDecoder codedInputStream$StreamDecoder = (CodedInputStream$StreamDecoder) this.elements;
        int i = this.head & 7;
        if (i != 0) {
            if (i == 2) {
                int totalBytesRead = codedInputStream$StreamDecoder.getTotalBytesRead() + codedInputStream$StreamDecoder.readUInt32();
                do {
                    list.add(Long.valueOf(codedInputStream$StreamDecoder.readSInt64()));
                } while (codedInputStream$StreamDecoder.getTotalBytesRead() < totalBytesRead);
                requirePosition$1(totalBytesRead);
                return;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            list.add(Long.valueOf(codedInputStream$StreamDecoder.readSInt64()));
            if (codedInputStream$StreamDecoder.isAtEnd()) {
                return;
            } else {
                readTag = codedInputStream$StreamDecoder.readTag();
            }
        } while (readTag == this.head);
        this.capacityBitmask = readTag;
    }

    public String readString() {
        requireWireType$1(2);
        CodedInputStream$StreamDecoder codedInputStream$StreamDecoder = (CodedInputStream$StreamDecoder) this.elements;
        byte[] bArr = codedInputStream$StreamDecoder.buffer;
        int readRawVarint32 = codedInputStream$StreamDecoder.readRawVarint32();
        if (readRawVarint32 > 0) {
            int i = codedInputStream$StreamDecoder.bufferSize;
            int i2 = codedInputStream$StreamDecoder.pos;
            if (readRawVarint32 <= i - i2) {
                String str = new String(bArr, i2, readRawVarint32, Internal.UTF_8);
                codedInputStream$StreamDecoder.pos += readRawVarint32;
                return str;
            }
        }
        if (readRawVarint32 == 0) {
            return "";
        }
        if (readRawVarint32 <= codedInputStream$StreamDecoder.bufferSize) {
            codedInputStream$StreamDecoder.refillBuffer(readRawVarint32);
            String str2 = new String(bArr, codedInputStream$StreamDecoder.pos, readRawVarint32, Internal.UTF_8);
            codedInputStream$StreamDecoder.pos += readRawVarint32;
            return str2;
        }
        return new String(codedInputStream$StreamDecoder.readRawBytesSlowPath(readRawVarint32), Internal.UTF_8);
    }

    public void readStringListInternal(List list, boolean z) {
        String readString;
        int readTag;
        int readTag2;
        CodedInputStream$StreamDecoder codedInputStream$StreamDecoder = (CodedInputStream$StreamDecoder) this.elements;
        if ((this.head & 7) == 2) {
            if ((list instanceof LazyStringList) && !z) {
                LazyStringList lazyStringList = (LazyStringList) list;
                do {
                    lazyStringList.add(readBytes());
                    if (!codedInputStream$StreamDecoder.isAtEnd()) {
                        readTag2 = codedInputStream$StreamDecoder.readTag();
                    } else {
                        return;
                    }
                } while (readTag2 == this.head);
                this.capacityBitmask = readTag2;
                return;
            }
            do {
                if (z) {
                    readString = readStringRequireUtf8();
                } else {
                    readString = readString();
                }
                list.add(readString);
                if (codedInputStream$StreamDecoder.isAtEnd()) {
                    return;
                } else {
                    readTag = codedInputStream$StreamDecoder.readTag();
                }
            } while (readTag == this.head);
            this.capacityBitmask = readTag;
            return;
        }
        throw InvalidProtocolBufferException.invalidWireType();
    }

    public String readStringRequireUtf8() {
        requireWireType$1(2);
        CodedInputStream$StreamDecoder codedInputStream$StreamDecoder = (CodedInputStream$StreamDecoder) this.elements;
        byte[] bArr = codedInputStream$StreamDecoder.buffer;
        int readRawVarint32 = codedInputStream$StreamDecoder.readRawVarint32();
        int i = codedInputStream$StreamDecoder.pos;
        int i2 = codedInputStream$StreamDecoder.bufferSize;
        if (readRawVarint32 <= i2 - i && readRawVarint32 > 0) {
            codedInputStream$StreamDecoder.pos = i + readRawVarint32;
        } else {
            if (readRawVarint32 == 0) {
                return "";
            }
            i = 0;
            if (readRawVarint32 <= i2) {
                codedInputStream$StreamDecoder.refillBuffer(readRawVarint32);
                codedInputStream$StreamDecoder.pos = readRawVarint32;
            } else {
                bArr = codedInputStream$StreamDecoder.readRawBytesSlowPath(readRawVarint32);
            }
        }
        return Utf8.processor.decodeUtf8(bArr, i, readRawVarint32);
    }

    public int readUInt32() {
        requireWireType$1(0);
        return ((CodedInputStream$StreamDecoder) this.elements).readUInt32();
    }

    public void readUInt32List(List list) {
        int readTag;
        CodedInputStream$StreamDecoder codedInputStream$StreamDecoder = (CodedInputStream$StreamDecoder) this.elements;
        int i = this.head & 7;
        if (i != 0) {
            if (i == 2) {
                int totalBytesRead = codedInputStream$StreamDecoder.getTotalBytesRead() + codedInputStream$StreamDecoder.readUInt32();
                do {
                    list.add(Integer.valueOf(codedInputStream$StreamDecoder.readUInt32()));
                } while (codedInputStream$StreamDecoder.getTotalBytesRead() < totalBytesRead);
                requirePosition$1(totalBytesRead);
                return;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            list.add(Integer.valueOf(codedInputStream$StreamDecoder.readUInt32()));
            if (codedInputStream$StreamDecoder.isAtEnd()) {
                return;
            } else {
                readTag = codedInputStream$StreamDecoder.readTag();
            }
        } while (readTag == this.head);
        this.capacityBitmask = readTag;
    }

    public long readUInt64() {
        requireWireType$1(0);
        return ((CodedInputStream$StreamDecoder) this.elements).readUInt64();
    }

    public void readUInt64List(List list) {
        int readTag;
        CodedInputStream$StreamDecoder codedInputStream$StreamDecoder = (CodedInputStream$StreamDecoder) this.elements;
        int i = this.head & 7;
        if (i != 0) {
            if (i == 2) {
                int totalBytesRead = codedInputStream$StreamDecoder.getTotalBytesRead() + codedInputStream$StreamDecoder.readUInt32();
                do {
                    list.add(Long.valueOf(codedInputStream$StreamDecoder.readUInt64()));
                } while (codedInputStream$StreamDecoder.getTotalBytesRead() < totalBytesRead);
                requirePosition$1(totalBytesRead);
                return;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            list.add(Long.valueOf(codedInputStream$StreamDecoder.readUInt64()));
            if (codedInputStream$StreamDecoder.isAtEnd()) {
                return;
            } else {
                readTag = codedInputStream$StreamDecoder.readTag();
            }
        } while (readTag == this.head);
        this.capacityBitmask = readTag;
    }

    public void requirePosition$1(int i) {
        if (((CodedInputStream$StreamDecoder) this.elements).getTotalBytesRead() == i) {
        } else {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    public void requireWireType$1(int i) {
        if ((this.head & 7) == i) {
        } else {
            throw InvalidProtocolBufferException.invalidWireType();
        }
    }

    public int size() {
        return (this.tail - this.head) & this.capacityBitmask;
    }

    public boolean skipField() {
        int i;
        CodedInputStream$StreamDecoder codedInputStream$StreamDecoder = (CodedInputStream$StreamDecoder) this.elements;
        if (!codedInputStream$StreamDecoder.isAtEnd() && (i = this.head) != this.tail) {
            return codedInputStream$StreamDecoder.skipField(i);
        }
        return false;
    }
}
