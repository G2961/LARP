package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class UnknownFieldSetLite {
    public static final UnknownFieldSetLite DEFAULT_INSTANCE = new UnknownFieldSetLite(0, new int[0], new Object[0], false);
    public int count;
    public boolean isMutable;
    public int memoizedSerializedSize = -1;
    public Object[] objects;
    public int[] tags;

    public UnknownFieldSetLite(int i, int[] iArr, Object[] objArr, boolean z) {
        this.count = i;
        this.tags = iArr;
        this.objects = objArr;
        this.isMutable = z;
    }

    public static UnknownFieldSetLite newInstance() {
        return new UnknownFieldSetLite(0, new int[8], new Object[8], true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof UnknownFieldSetLite)) {
            return false;
        }
        UnknownFieldSetLite unknownFieldSetLite = (UnknownFieldSetLite) obj;
        int i = this.count;
        if (i == unknownFieldSetLite.count) {
            int[] iArr = this.tags;
            int[] iArr2 = unknownFieldSetLite.tags;
            int i2 = 0;
            while (true) {
                if (i2 < i) {
                    if (iArr[i2] != iArr2[i2]) {
                        break;
                    }
                    i2++;
                } else {
                    Object[] objArr = this.objects;
                    Object[] objArr2 = unknownFieldSetLite.objects;
                    int i3 = this.count;
                    for (int i4 = 0; i4 < i3; i4++) {
                        if (objArr[i4].equals(objArr2[i4])) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final int getSerializedSize() {
        int computeTagSize;
        int computeUInt64SizeNoTag;
        int computeFixed64Size;
        int i = this.memoizedSerializedSize;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.count; i3++) {
            int i4 = this.tags[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 == 5) {
                                ((Integer) this.objects[i3]).getClass();
                                computeFixed64Size = CodedOutputStream$OutputStreamEncoder.computeFixed32Size(i5);
                            } else {
                                throw new IllegalStateException(InvalidProtocolBufferException.invalidWireType());
                            }
                        } else {
                            computeTagSize = CodedOutputStream$OutputStreamEncoder.computeTagSize(i5) * 2;
                            computeUInt64SizeNoTag = ((UnknownFieldSetLite) this.objects[i3]).getSerializedSize();
                        }
                    } else {
                        computeFixed64Size = CodedOutputStream$OutputStreamEncoder.computeBytesSize(i5, (ByteString$LiteralByteString) this.objects[i3]);
                    }
                } else {
                    ((Long) this.objects[i3]).getClass();
                    computeFixed64Size = CodedOutputStream$OutputStreamEncoder.computeFixed64Size(i5);
                }
                i2 = computeFixed64Size + i2;
            } else {
                long longValue = ((Long) this.objects[i3]).longValue();
                computeTagSize = CodedOutputStream$OutputStreamEncoder.computeTagSize(i5);
                computeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag(longValue);
            }
            i2 = computeUInt64SizeNoTag + computeTagSize + i2;
        }
        this.memoizedSerializedSize = i2;
        return i2;
    }

    public final int hashCode() {
        int i = this.count;
        int i2 = (527 + i) * 31;
        int[] iArr = this.tags;
        int i3 = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = (i2 + i4) * 31;
        Object[] objArr = this.objects;
        int i7 = this.count;
        for (int i8 = 0; i8 < i7; i8++) {
            i3 = (i3 * 31) + objArr[i8].hashCode();
        }
        return i6 + i3;
    }

    public final void storeField(int i, Object obj) {
        int i2;
        if (this.isMutable) {
            int i3 = this.count;
            int[] iArr = this.tags;
            if (i3 == iArr.length) {
                if (i3 < 4) {
                    i2 = 8;
                } else {
                    i2 = i3 >> 1;
                }
                int i4 = i3 + i2;
                this.tags = Arrays.copyOf(iArr, i4);
                this.objects = Arrays.copyOf(this.objects, i4);
            }
            int[] iArr2 = this.tags;
            int i5 = this.count;
            iArr2[i5] = i;
            this.objects[i5] = obj;
            this.count = i5 + 1;
            return;
        }
        throw new UnsupportedOperationException();
    }

    public final void writeTo(ManifestSchemaFactory manifestSchemaFactory) {
        if (this.count != 0) {
            manifestSchemaFactory.getClass();
            CodedOutputStream$OutputStreamEncoder codedOutputStream$OutputStreamEncoder = (CodedOutputStream$OutputStreamEncoder) manifestSchemaFactory.messageInfoFactory;
            for (int i = 0; i < this.count; i++) {
                int i2 = this.tags[i];
                Object obj = this.objects[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            if (i4 != 3) {
                                if (i4 == 5) {
                                    codedOutputStream$OutputStreamEncoder.writeFixed32(i3, ((Integer) obj).intValue());
                                } else {
                                    throw new RuntimeException(InvalidProtocolBufferException.invalidWireType());
                                }
                            } else {
                                codedOutputStream$OutputStreamEncoder.writeTag(i3, 3);
                                ((UnknownFieldSetLite) obj).writeTo(manifestSchemaFactory);
                                codedOutputStream$OutputStreamEncoder.writeTag(i3, 4);
                            }
                        } else {
                            manifestSchemaFactory.writeBytes(i3, (ByteString$LiteralByteString) obj);
                        }
                    } else {
                        codedOutputStream$OutputStreamEncoder.writeFixed64(i3, ((Long) obj).longValue());
                    }
                } else {
                    codedOutputStream$OutputStreamEncoder.writeUInt64(i3, ((Long) obj).longValue());
                }
            }
        }
    }
}
