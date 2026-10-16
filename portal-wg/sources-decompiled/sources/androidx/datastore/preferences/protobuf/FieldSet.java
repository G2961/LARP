package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.PreferencesProto$Value;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class FieldSet {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final SmallSortedMap$1 fields = new SmallSortedMap$1(16);
    public boolean isImmutable;

    static {
        new FieldSet(0);
    }

    public FieldSet() {
    }

    public static void writeElement(CodedOutputStream$OutputStreamEncoder codedOutputStream$OutputStreamEncoder, WireFormat$FieldType wireFormat$FieldType, int i, Object obj) {
        if (wireFormat$FieldType == WireFormat$FieldType.GROUP) {
            codedOutputStream$OutputStreamEncoder.writeTag(i, 3);
            ((AbstractMessageLite) obj).writeTo(codedOutputStream$OutputStreamEncoder);
            codedOutputStream$OutputStreamEncoder.writeTag(i, 4);
            return;
        }
        codedOutputStream$OutputStreamEncoder.writeTag(i, wireFormat$FieldType.wireType);
        switch (wireFormat$FieldType.ordinal()) {
            case 0:
                codedOutputStream$OutputStreamEncoder.writeFixed64NoTag(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                return;
            case 1:
                codedOutputStream$OutputStreamEncoder.writeFixed32NoTag(Float.floatToRawIntBits(((Float) obj).floatValue()));
                return;
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                codedOutputStream$OutputStreamEncoder.writeUInt64NoTag(((Long) obj).longValue());
                return;
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                codedOutputStream$OutputStreamEncoder.writeUInt64NoTag(((Long) obj).longValue());
                return;
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                codedOutputStream$OutputStreamEncoder.writeInt32NoTag(((Integer) obj).intValue());
                return;
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                codedOutputStream$OutputStreamEncoder.writeFixed64NoTag(((Long) obj).longValue());
                return;
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                codedOutputStream$OutputStreamEncoder.writeFixed32NoTag(((Integer) obj).intValue());
                return;
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                codedOutputStream$OutputStreamEncoder.write(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                return;
            case 8:
                if (obj instanceof ByteString$LiteralByteString) {
                    codedOutputStream$OutputStreamEncoder.writeBytesNoTag((ByteString$LiteralByteString) obj);
                    return;
                } else {
                    codedOutputStream$OutputStreamEncoder.writeStringNoTag((String) obj);
                    return;
                }
            case 9:
                ((AbstractMessageLite) obj).writeTo(codedOutputStream$OutputStreamEncoder);
                return;
            case 10:
                AbstractMessageLite abstractMessageLite = (AbstractMessageLite) obj;
                codedOutputStream$OutputStreamEncoder.getClass();
                codedOutputStream$OutputStreamEncoder.writeUInt32NoTag(abstractMessageLite.getSerializedSize());
                abstractMessageLite.writeTo(codedOutputStream$OutputStreamEncoder);
                return;
            case 11:
                if (obj instanceof ByteString$LiteralByteString) {
                    codedOutputStream$OutputStreamEncoder.writeBytesNoTag((ByteString$LiteralByteString) obj);
                    return;
                }
                byte[] bArr = (byte[]) obj;
                int length = bArr.length;
                codedOutputStream$OutputStreamEncoder.writeUInt32NoTag(length);
                codedOutputStream$OutputStreamEncoder.write(bArr, 0, length);
                return;
            case 12:
                codedOutputStream$OutputStreamEncoder.writeUInt32NoTag(((Integer) obj).intValue());
                return;
            case 13:
                codedOutputStream$OutputStreamEncoder.writeInt32NoTag(((Integer) obj).intValue());
                return;
            case 14:
                codedOutputStream$OutputStreamEncoder.writeFixed32NoTag(((Integer) obj).intValue());
                return;
            case 15:
                codedOutputStream$OutputStreamEncoder.writeFixed64NoTag(((Long) obj).longValue());
                return;
            case 16:
                int intValue = ((Integer) obj).intValue();
                codedOutputStream$OutputStreamEncoder.writeUInt32NoTag((intValue >> 31) ^ (intValue << 1));
                return;
            case 17:
                long longValue = ((Long) obj).longValue();
                codedOutputStream$OutputStreamEncoder.writeUInt64NoTag((longValue >> 63) ^ (longValue << 1));
                return;
            default:
                return;
        }
    }

    public final Object clone() {
        FieldSet fieldSet = new FieldSet();
        SmallSortedMap$1 smallSortedMap$1 = this.fields;
        if (smallSortedMap$1.entryList.size() <= 0) {
            Iterator it = smallSortedMap$1.getOverflowEntries().iterator();
            if (!it.hasNext()) {
                return fieldSet;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() == null) {
                entry.getValue();
                throw null;
            }
            throw new ClassCastException();
        }
        Map.Entry arrayEntryAt = smallSortedMap$1.getArrayEntryAt(0);
        if (arrayEntryAt.getKey() == null) {
            arrayEntryAt.getValue();
            throw null;
        }
        throw new ClassCastException();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FieldSet)) {
            return false;
        }
        return this.fields.equals(((FieldSet) obj).fields);
    }

    public final int hashCode() {
        return this.fields.hashCode();
    }

    public final void makeImmutable() {
        Map unmodifiableMap;
        Map unmodifiableMap2;
        if (this.isImmutable) {
            return;
        }
        SmallSortedMap$1 smallSortedMap$1 = this.fields;
        if (!smallSortedMap$1.isImmutable) {
            if (smallSortedMap$1.entryList.size() <= 0) {
                Iterator it = smallSortedMap$1.getOverflowEntries().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    throw new ClassCastException();
                }
            } else {
                smallSortedMap$1.getArrayEntryAt(0).getKey().getClass();
                throw new ClassCastException();
            }
        }
        if (!smallSortedMap$1.isImmutable) {
            if (smallSortedMap$1.overflowEntries.isEmpty()) {
                unmodifiableMap = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap = Collections.unmodifiableMap(smallSortedMap$1.overflowEntries);
            }
            smallSortedMap$1.overflowEntries = unmodifiableMap;
            if (smallSortedMap$1.overflowEntriesDescending.isEmpty()) {
                unmodifiableMap2 = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap2 = Collections.unmodifiableMap(smallSortedMap$1.overflowEntriesDescending);
            }
            smallSortedMap$1.overflowEntriesDescending = unmodifiableMap2;
            smallSortedMap$1.isImmutable = true;
        }
        this.isImmutable = true;
    }

    public FieldSet(int i) {
        makeImmutable();
        makeImmutable();
    }
}
