package androidx.datastore.preferences.protobuf;

import androidx.collection.CircularArray;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public interface Schema {
    boolean equals(GeneratedMessageLite generatedMessageLite, GeneratedMessageLite generatedMessageLite2);

    int getSerializedSize(AbstractMessageLite abstractMessageLite);

    int hashCode(GeneratedMessageLite generatedMessageLite);

    boolean isInitialized(Object obj);

    void makeImmutable(Object obj);

    void mergeFrom(GeneratedMessageLite generatedMessageLite, GeneratedMessageLite generatedMessageLite2);

    void mergeFrom(Object obj, CircularArray circularArray, ExtensionRegistryLite extensionRegistryLite);

    Object newInstance();

    void writeTo(Object obj, ManifestSchemaFactory manifestSchemaFactory);
}
