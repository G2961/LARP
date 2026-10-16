package androidx.datastore.preferences.protobuf;

import androidx.collection.CircularArray;
import java.io.IOException;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class UnknownFieldSetLiteSchema {
    public static boolean mergeOneFieldFrom(Object obj, CircularArray circularArray) {
        int tag = circularArray.getTag();
        int i = tag >>> 3;
        int i2 = tag & 7;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            return false;
                        }
                        if (i2 == 5) {
                            ((UnknownFieldSetLite) obj).storeField((i << 3) | 5, Integer.valueOf(circularArray.readFixed32()));
                            return true;
                        }
                        throw InvalidProtocolBufferException.invalidWireType();
                    }
                    UnknownFieldSetLite newInstance = UnknownFieldSetLite.newInstance();
                    int i3 = i << 3;
                    int i4 = i3 | 4;
                    while (circularArray.getFieldNumber() != Integer.MAX_VALUE && mergeOneFieldFrom(newInstance, circularArray)) {
                    }
                    if (i4 == circularArray.getTag()) {
                        newInstance.isMutable = false;
                        ((UnknownFieldSetLite) obj).storeField(i3 | 3, newInstance);
                        return true;
                    }
                    throw new IOException("Protocol message end-group tag did not match expected tag.");
                }
                ((UnknownFieldSetLite) obj).storeField((i << 3) | 2, circularArray.readBytes());
                return true;
            }
            ((UnknownFieldSetLite) obj).storeField((i << 3) | 1, Long.valueOf(circularArray.readFixed64()));
            return true;
        }
        ((UnknownFieldSetLite) obj).storeField(i << 3, Long.valueOf(circularArray.readInt64()));
        return true;
    }
}
