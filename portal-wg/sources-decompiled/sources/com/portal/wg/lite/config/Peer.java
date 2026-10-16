package com.portal.wg.lite.config;

import androidx.core.provider.FontRequest;
import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import com.portal.wg.lite.crypto.Key;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class Peer {
    public final Set allowedIps;
    public final Optional endpoint;
    public final Optional persistentKeepalive;
    public final Optional preSharedKey;
    public final Key publicKey;

    public Peer(FontRequest fontRequest) {
        this.allowedIps = Collections.unmodifiableSet(new LinkedHashSet((LinkedHashSet) fontRequest.mProviderAuthority));
        this.endpoint = (Optional) fontRequest.mProviderPackage;
        this.persistentKeepalive = (Optional) fontRequest.mQuery;
        this.preSharedKey = (Optional) fontRequest.mIdentifier;
        Key key = (Key) fontRequest.mCertificates;
        Objects.requireNonNull(key, "Peers must have a public key");
        this.publicKey = key;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Peer)) {
            return false;
        }
        Peer peer = (Peer) obj;
        if (!this.allowedIps.equals(peer.allowedIps) || !this.endpoint.equals(peer.endpoint) || !this.persistentKeepalive.equals(peer.persistentKeepalive) || !this.preSharedKey.equals(peer.preSharedKey) || !this.publicKey.equals(peer.publicKey)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.publicKey.hashCode() + Fragment$$ExternalSyntheticOutline0.m(this.preSharedKey, Fragment$$ExternalSyntheticOutline0.m(this.persistentKeepalive, Fragment$$ExternalSyntheticOutline0.m(this.endpoint, (this.allowedIps.hashCode() + 31) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(Peer ");
        sb.append(this.publicKey.toBase64());
        this.endpoint.ifPresent(new Peer$$ExternalSyntheticLambda1(sb, 12));
        sb.append(')');
        return sb.toString();
    }
}
