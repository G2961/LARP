package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.datastore.preferences.protobuf.MapEntryLite;
import androidx.datastore.preferences.protobuf.WireFormat$FieldType;
import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import java.util.Map;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class MapFieldSchemaLite {
    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x004f. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:18:0x0135. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:16:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0138 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int getSerializedSize(Object obj, int i, Object obj2) {
        int computeUInt64SizeNoTag;
        int size;
        int computeUInt32SizeNoTag;
        WireFormat$FieldType wireFormat$FieldType;
        int size2;
        int computeUInt32SizeNoTag2;
        MapFieldLite mapFieldLite = (MapFieldLite) obj;
        MapEntryLite mapEntryLite = (MapEntryLite) obj2;
        int i2 = 0;
        if (mapFieldLite.isEmpty()) {
            return 0;
        }
        for (Map.Entry entry : mapFieldLite.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            mapEntryLite.getClass();
            int computeTagSize = CodedOutputStream$OutputStreamEncoder.computeTagSize(i);
            MapEntryLite.Metadata metadata = mapEntryLite.metadata;
            WireFormat$FieldType wireFormat$FieldType2 = metadata.keyType;
            int i3 = FieldSet.$r8$clinit;
            int i4 = 1;
            int computeTagSize2 = CodedOutputStream$OutputStreamEncoder.computeTagSize(1);
            WireFormat$FieldType.AnonymousClass2 anonymousClass2 = WireFormat$FieldType.GROUP;
            if (wireFormat$FieldType2 == anonymousClass2) {
                computeTagSize2 *= 2;
            }
            switch (wireFormat$FieldType2.ordinal()) {
                case 0:
                    ((Double) key).getClass();
                    computeUInt64SizeNoTag = 8;
                    int i5 = computeUInt64SizeNoTag + computeTagSize2;
                    wireFormat$FieldType = metadata.valueType;
                    int computeTagSize3 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                    if (wireFormat$FieldType == anonymousClass2) {
                        computeTagSize3 *= 2;
                    }
                    switch (wireFormat$FieldType.ordinal()) {
                        case 0:
                            ((Double) value).getClass();
                            i4 = 8;
                            int i6 = i4 + computeTagSize3 + i5;
                            i2 = Fragment$$ExternalSyntheticOutline0.m(i6, i6, computeTagSize, i2);
                        case 1:
                            ((Float) value).getClass();
                            i4 = 4;
                            int i62 = i4 + computeTagSize3 + i5;
                            i2 = Fragment$$ExternalSyntheticOutline0.m(i62, i62, computeTagSize, i2);
                        case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                            i4 = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag(((Long) value).longValue());
                            int i622 = i4 + computeTagSize3 + i5;
                            i2 = Fragment$$ExternalSyntheticOutline0.m(i622, i622, computeTagSize, i2);
                        case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                            i4 = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag(((Long) value).longValue());
                            int i6222 = i4 + computeTagSize3 + i5;
                            i2 = Fragment$$ExternalSyntheticOutline0.m(i6222, i6222, computeTagSize, i2);
                        case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                            i4 = CodedOutputStream$OutputStreamEncoder.computeInt32SizeNoTag(((Integer) value).intValue());
                            int i62222 = i4 + computeTagSize3 + i5;
                            i2 = Fragment$$ExternalSyntheticOutline0.m(i62222, i62222, computeTagSize, i2);
                        case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                            ((Long) value).getClass();
                            i4 = 8;
                            int i622222 = i4 + computeTagSize3 + i5;
                            i2 = Fragment$$ExternalSyntheticOutline0.m(i622222, i622222, computeTagSize, i2);
                        case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                            ((Integer) value).getClass();
                            i4 = 4;
                            int i6222222 = i4 + computeTagSize3 + i5;
                            i2 = Fragment$$ExternalSyntheticOutline0.m(i6222222, i6222222, computeTagSize, i2);
                        case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                            ((Boolean) value).getClass();
                            int i62222222 = i4 + computeTagSize3 + i5;
                            i2 = Fragment$$ExternalSyntheticOutline0.m(i62222222, i62222222, computeTagSize, i2);
                        case 8:
                            if (value instanceof ByteString$LiteralByteString) {
                                size2 = ((ByteString$LiteralByteString) value).size();
                                computeUInt32SizeNoTag2 = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(size2);
                                i4 = computeUInt32SizeNoTag2 + size2;
                                int i622222222 = i4 + computeTagSize3 + i5;
                                i2 = Fragment$$ExternalSyntheticOutline0.m(i622222222, i622222222, computeTagSize, i2);
                            } else {
                                i4 = CodedOutputStream$OutputStreamEncoder.computeStringSizeNoTag((String) value);
                                int i6222222222 = i4 + computeTagSize3 + i5;
                                i2 = Fragment$$ExternalSyntheticOutline0.m(i6222222222, i6222222222, computeTagSize, i2);
                            }
                        case 9:
                            i4 = ((AbstractMessageLite) value).getSerializedSize();
                            int i62222222222 = i4 + computeTagSize3 + i5;
                            i2 = Fragment$$ExternalSyntheticOutline0.m(i62222222222, i62222222222, computeTagSize, i2);
                        case 10:
                            size2 = ((AbstractMessageLite) value).getSerializedSize();
                            computeUInt32SizeNoTag2 = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(size2);
                            i4 = computeUInt32SizeNoTag2 + size2;
                            int i622222222222 = i4 + computeTagSize3 + i5;
                            i2 = Fragment$$ExternalSyntheticOutline0.m(i622222222222, i622222222222, computeTagSize, i2);
                        case 11:
                            if (value instanceof ByteString$LiteralByteString) {
                                size2 = ((ByteString$LiteralByteString) value).size();
                                computeUInt32SizeNoTag2 = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(size2);
                            } else {
                                size2 = ((byte[]) value).length;
                                computeUInt32SizeNoTag2 = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(size2);
                            }
                            i4 = computeUInt32SizeNoTag2 + size2;
                            int i6222222222222 = i4 + computeTagSize3 + i5;
                            i2 = Fragment$$ExternalSyntheticOutline0.m(i6222222222222, i6222222222222, computeTagSize, i2);
                        case 12:
                            i4 = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(((Integer) value).intValue());
                            int i62222222222222 = i4 + computeTagSize3 + i5;
                            i2 = Fragment$$ExternalSyntheticOutline0.m(i62222222222222, i62222222222222, computeTagSize, i2);
                        case 13:
                            i4 = CodedOutputStream$OutputStreamEncoder.computeInt32SizeNoTag(((Integer) value).intValue());
                            int i622222222222222 = i4 + computeTagSize3 + i5;
                            i2 = Fragment$$ExternalSyntheticOutline0.m(i622222222222222, i622222222222222, computeTagSize, i2);
                        case 14:
                            ((Integer) value).getClass();
                            i4 = 4;
                            int i6222222222222222 = i4 + computeTagSize3 + i5;
                            i2 = Fragment$$ExternalSyntheticOutline0.m(i6222222222222222, i6222222222222222, computeTagSize, i2);
                        case 15:
                            ((Long) value).getClass();
                            i4 = 8;
                            int i62222222222222222 = i4 + computeTagSize3 + i5;
                            i2 = Fragment$$ExternalSyntheticOutline0.m(i62222222222222222, i62222222222222222, computeTagSize, i2);
                        case 16:
                            int intValue = ((Integer) value).intValue();
                            i4 = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag((intValue >> 31) ^ (intValue << 1));
                            int i622222222222222222 = i4 + computeTagSize3 + i5;
                            i2 = Fragment$$ExternalSyntheticOutline0.m(i622222222222222222, i622222222222222222, computeTagSize, i2);
                        case 17:
                            long longValue = ((Long) value).longValue();
                            i4 = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag((longValue >> 63) ^ (longValue << 1));
                            int i6222222222222222222 = i4 + computeTagSize3 + i5;
                            i2 = Fragment$$ExternalSyntheticOutline0.m(i6222222222222222222, i6222222222222222222, computeTagSize, i2);
                        default:
                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                    }
                case 1:
                    ((Float) key).getClass();
                    computeUInt64SizeNoTag = 4;
                    int i52 = computeUInt64SizeNoTag + computeTagSize2;
                    wireFormat$FieldType = metadata.valueType;
                    int computeTagSize32 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                    if (wireFormat$FieldType == anonymousClass2) {
                    }
                    switch (wireFormat$FieldType.ordinal()) {
                    }
                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                    computeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag(((Long) key).longValue());
                    int i522 = computeUInt64SizeNoTag + computeTagSize2;
                    wireFormat$FieldType = metadata.valueType;
                    int computeTagSize322 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                    if (wireFormat$FieldType == anonymousClass2) {
                    }
                    switch (wireFormat$FieldType.ordinal()) {
                    }
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    computeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag(((Long) key).longValue());
                    int i5222 = computeUInt64SizeNoTag + computeTagSize2;
                    wireFormat$FieldType = metadata.valueType;
                    int computeTagSize3222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                    if (wireFormat$FieldType == anonymousClass2) {
                    }
                    switch (wireFormat$FieldType.ordinal()) {
                    }
                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                    computeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeInt32SizeNoTag(((Integer) key).intValue());
                    int i52222 = computeUInt64SizeNoTag + computeTagSize2;
                    wireFormat$FieldType = metadata.valueType;
                    int computeTagSize32222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                    if (wireFormat$FieldType == anonymousClass2) {
                    }
                    switch (wireFormat$FieldType.ordinal()) {
                    }
                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                    ((Long) key).getClass();
                    computeUInt64SizeNoTag = 8;
                    int i522222 = computeUInt64SizeNoTag + computeTagSize2;
                    wireFormat$FieldType = metadata.valueType;
                    int computeTagSize322222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                    if (wireFormat$FieldType == anonymousClass2) {
                    }
                    switch (wireFormat$FieldType.ordinal()) {
                    }
                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                    ((Integer) key).getClass();
                    computeUInt64SizeNoTag = 4;
                    int i5222222 = computeUInt64SizeNoTag + computeTagSize2;
                    wireFormat$FieldType = metadata.valueType;
                    int computeTagSize3222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                    if (wireFormat$FieldType == anonymousClass2) {
                    }
                    switch (wireFormat$FieldType.ordinal()) {
                    }
                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                    ((Boolean) key).getClass();
                    computeUInt64SizeNoTag = 1;
                    int i52222222 = computeUInt64SizeNoTag + computeTagSize2;
                    wireFormat$FieldType = metadata.valueType;
                    int computeTagSize32222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                    if (wireFormat$FieldType == anonymousClass2) {
                    }
                    switch (wireFormat$FieldType.ordinal()) {
                    }
                case 8:
                    if (key instanceof ByteString$LiteralByteString) {
                        size = ((ByteString$LiteralByteString) key).size();
                        computeUInt32SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(size);
                        computeUInt64SizeNoTag = size + computeUInt32SizeNoTag;
                        int i522222222 = computeUInt64SizeNoTag + computeTagSize2;
                        wireFormat$FieldType = metadata.valueType;
                        int computeTagSize322222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                        if (wireFormat$FieldType == anonymousClass2) {
                        }
                        switch (wireFormat$FieldType.ordinal()) {
                        }
                    } else {
                        computeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeStringSizeNoTag((String) key);
                        int i5222222222 = computeUInt64SizeNoTag + computeTagSize2;
                        wireFormat$FieldType = metadata.valueType;
                        int computeTagSize3222222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                        if (wireFormat$FieldType == anonymousClass2) {
                        }
                        switch (wireFormat$FieldType.ordinal()) {
                        }
                    }
                case 9:
                    computeUInt64SizeNoTag = ((AbstractMessageLite) key).getSerializedSize();
                    int i52222222222 = computeUInt64SizeNoTag + computeTagSize2;
                    wireFormat$FieldType = metadata.valueType;
                    int computeTagSize32222222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                    if (wireFormat$FieldType == anonymousClass2) {
                    }
                    switch (wireFormat$FieldType.ordinal()) {
                    }
                case 10:
                    size = ((AbstractMessageLite) key).getSerializedSize();
                    computeUInt32SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(size);
                    computeUInt64SizeNoTag = size + computeUInt32SizeNoTag;
                    int i522222222222 = computeUInt64SizeNoTag + computeTagSize2;
                    wireFormat$FieldType = metadata.valueType;
                    int computeTagSize322222222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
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
                    int i5222222222222 = computeUInt64SizeNoTag + computeTagSize2;
                    wireFormat$FieldType = metadata.valueType;
                    int computeTagSize3222222222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                    if (wireFormat$FieldType == anonymousClass2) {
                    }
                    switch (wireFormat$FieldType.ordinal()) {
                    }
                case 12:
                    computeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag(((Integer) key).intValue());
                    int i52222222222222 = computeUInt64SizeNoTag + computeTagSize2;
                    wireFormat$FieldType = metadata.valueType;
                    int computeTagSize32222222222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                    if (wireFormat$FieldType == anonymousClass2) {
                    }
                    switch (wireFormat$FieldType.ordinal()) {
                    }
                case 13:
                    computeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeInt32SizeNoTag(((Integer) key).intValue());
                    int i522222222222222 = computeUInt64SizeNoTag + computeTagSize2;
                    wireFormat$FieldType = metadata.valueType;
                    int computeTagSize322222222222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                    if (wireFormat$FieldType == anonymousClass2) {
                    }
                    switch (wireFormat$FieldType.ordinal()) {
                    }
                case 14:
                    ((Integer) key).getClass();
                    computeUInt64SizeNoTag = 4;
                    int i5222222222222222 = computeUInt64SizeNoTag + computeTagSize2;
                    wireFormat$FieldType = metadata.valueType;
                    int computeTagSize3222222222222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                    if (wireFormat$FieldType == anonymousClass2) {
                    }
                    switch (wireFormat$FieldType.ordinal()) {
                    }
                case 15:
                    ((Long) key).getClass();
                    computeUInt64SizeNoTag = 8;
                    int i52222222222222222 = computeUInt64SizeNoTag + computeTagSize2;
                    wireFormat$FieldType = metadata.valueType;
                    int computeTagSize32222222222222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                    if (wireFormat$FieldType == anonymousClass2) {
                    }
                    switch (wireFormat$FieldType.ordinal()) {
                    }
                case 16:
                    int intValue2 = ((Integer) key).intValue();
                    computeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt32SizeNoTag((intValue2 >> 31) ^ (intValue2 << 1));
                    int i522222222222222222 = computeUInt64SizeNoTag + computeTagSize2;
                    wireFormat$FieldType = metadata.valueType;
                    int computeTagSize322222222222222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                    if (wireFormat$FieldType == anonymousClass2) {
                    }
                    switch (wireFormat$FieldType.ordinal()) {
                    }
                case 17:
                    long longValue2 = ((Long) key).longValue();
                    computeUInt64SizeNoTag = CodedOutputStream$OutputStreamEncoder.computeUInt64SizeNoTag((longValue2 << 1) ^ (longValue2 >> 63));
                    int i5222222222222222222 = computeUInt64SizeNoTag + computeTagSize2;
                    wireFormat$FieldType = metadata.valueType;
                    int computeTagSize3222222222222222222 = CodedOutputStream$OutputStreamEncoder.computeTagSize(2);
                    if (wireFormat$FieldType == anonymousClass2) {
                    }
                    switch (wireFormat$FieldType.ordinal()) {
                    }
                default:
                    throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
            }
        }
        return i2;
    }

    public static MapFieldLite mergeFrom(Object obj, Object obj2) {
        MapFieldLite mapFieldLite = (MapFieldLite) obj;
        MapFieldLite mapFieldLite2 = (MapFieldLite) obj2;
        if (!mapFieldLite2.isEmpty()) {
            if (!mapFieldLite.isMutable) {
                mapFieldLite = mapFieldLite.mutableCopy();
            }
            mapFieldLite.ensureMutable();
            if (!mapFieldLite2.isEmpty()) {
                mapFieldLite.putAll(mapFieldLite2);
            }
        }
        return mapFieldLite;
    }
}
