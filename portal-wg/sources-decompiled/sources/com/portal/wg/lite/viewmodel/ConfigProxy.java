package com.portal.wg.lite.viewmodel;

import android.os.BadParcelableException;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.os.ParcelCompat$Api29Impl;
import androidx.core.os.ParcelCompat$Api33Impl;
import androidx.core.provider.FontRequest;
import androidx.databinding.ObservableArrayList;
import androidx.fragment.app.FragmentState;
import com.portal.wg.lite.config.BadConfigException;
import com.portal.wg.lite.config.Config;
import com.portal.wg.lite.config.Interface;
import com.portal.wg.lite.config.Peer;
import com.portal.wg.lite.crypto.Key;
import com.portal.wg.lite.crypto.KeyFormatException;
import com.portal.wg.lite.crypto.KeyPair;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ConfigProxy implements Parcelable {
    public static final Parcelable.Creator CREATOR = new FragmentState.AnonymousClass1(25);

    /* renamed from: interface, reason: not valid java name */
    public final InterfaceProxy f0interface;
    public final ObservableArrayList peers;

    public ConfigProxy(Parcel parcel) {
        Parcelable parcelable;
        List readParcelableList;
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.peers = observableArrayList;
        ClassLoader classLoader = InterfaceProxy.class.getClassLoader();
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            parcelable = ParcelCompat$Api33Impl.readParcelable(parcel, classLoader, InterfaceProxy.class);
        } else {
            Parcelable readParcelable = parcel.readParcelable(classLoader);
            if (readParcelable != null && !InterfaceProxy.class.isInstance(readParcelable)) {
                throw new BadParcelableException("Parcelable " + readParcelable.getClass() + " is not a subclass of required class " + InterfaceProxy.class.getName() + " provided in the parameter");
            }
            parcelable = readParcelable;
        }
        InterfaceProxy interfaceProxy = (InterfaceProxy) parcelable;
        this.f0interface = interfaceProxy == null ? new InterfaceProxy() : interfaceProxy;
        if (i >= 29) {
            ClassLoader classLoader2 = PeerProxy.class.getClassLoader();
            if (i >= 34) {
                readParcelableList = ParcelCompat$Api33Impl.readParcelableList(parcel, observableArrayList, classLoader2, PeerProxy.class);
            } else {
                readParcelableList = ParcelCompat$Api29Impl.readParcelableList(parcel, observableArrayList, classLoader2);
            }
            Intrinsics.checkNotNull(readParcelableList);
        } else {
            parcel.readTypedList(observableArrayList, PeerProxy.CREATOR);
        }
        Iterator it = observableArrayList.iterator();
        while (it.hasNext()) {
            ((PeerProxy) it.next()).bind(this);
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final Config resolve() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.peers.iterator();
        while (it.hasNext()) {
            PeerProxy peerProxy = (PeerProxy) it.next();
            peerProxy.getClass();
            FontRequest fontRequest = new FontRequest();
            if (peerProxy.allowedIps.length() > 0) {
                fontRequest.parseAllowedIPs(peerProxy.allowedIps);
            }
            if (peerProxy.endpoint.length() > 0) {
                fontRequest.parseEndpoint(peerProxy.endpoint);
            }
            if (peerProxy.persistentKeepalive.length() > 0) {
                fontRequest.parsePersistentKeepalive(peerProxy.persistentKeepalive);
            }
            if (peerProxy.preSharedKey.length() > 0) {
                try {
                    fontRequest.mIdentifier = Optional.of(Key.fromBase64(peerProxy.preSharedKey));
                } catch (KeyFormatException e) {
                    throw new BadConfigException(3, 11, e);
                }
            }
            if (peerProxy.publicKey.length() > 0) {
                try {
                    fontRequest.mCertificates = Key.fromBase64(peerProxy.publicKey);
                } catch (KeyFormatException e2) {
                    throw new BadConfigException(3, 13, e2);
                }
            }
            if (((Key) fontRequest.mCertificates) != null) {
                arrayList.add(new Peer(fontRequest));
            } else {
                throw new BadConfigException(3, 13, BadConfigException.Reason.MISSING_ATTRIBUTE, null, null);
            }
        }
        KeyPair keyPair = new KeyPair(29);
        InterfaceProxy interfaceProxy = this.f0interface;
        ObservableArrayList observableArrayList = interfaceProxy.includedApplications;
        ObservableArrayList observableArrayList2 = interfaceProxy.excludedApplications;
        Interface.Builder builder = new Interface.Builder();
        if (interfaceProxy.addresses.length() > 0) {
            builder.parseAddresses(interfaceProxy.addresses);
        }
        if (interfaceProxy.dnsServers.length() > 0) {
            builder.parseDnsServers(interfaceProxy.dnsServers);
        }
        if (!observableArrayList2.isEmpty()) {
            builder.excludedApplications.addAll(observableArrayList2);
        }
        if (!observableArrayList.isEmpty()) {
            builder.includedApplications.addAll(observableArrayList);
        }
        if (interfaceProxy.listenPort.length() > 0) {
            builder.parseListenPort(interfaceProxy.listenPort);
        }
        if (interfaceProxy.mtu.length() > 0) {
            builder.parseMtu(interfaceProxy.mtu);
        }
        if (interfaceProxy.junkPacketCount.length() > 0) {
            builder.parseJunkPacketCount(interfaceProxy.junkPacketCount);
        }
        if (interfaceProxy.junkPacketMinSize.length() > 0) {
            builder.parseJunkPacketMinSize(interfaceProxy.junkPacketMinSize);
        }
        if (interfaceProxy.junkPacketMaxSize.length() > 0) {
            builder.parseJunkPacketMaxSize(interfaceProxy.junkPacketMaxSize);
        }
        if (interfaceProxy.initPacketJunkSize.length() > 0) {
            builder.parseInitPacketJunkSize(interfaceProxy.initPacketJunkSize);
        }
        if (interfaceProxy.responsePacketJunkSize.length() > 0) {
            builder.parseResponsePacketJunkSize(interfaceProxy.responsePacketJunkSize);
        }
        if (interfaceProxy.cookieReplyPacketJunkSize.length() > 0) {
            builder.parseCookieReplyPacketJunkSize(interfaceProxy.cookieReplyPacketJunkSize);
        }
        if (interfaceProxy.transportPacketJunkSize.length() > 0) {
            builder.parseTransportPacketJunkSize(interfaceProxy.transportPacketJunkSize);
        }
        if (interfaceProxy.initPacketMagicHeader.length() > 0) {
            String str = interfaceProxy.initPacketMagicHeader;
            if (str != null && !str.trim().isEmpty()) {
                builder.initPacketMagicHeader = Optional.of(str.trim());
            } else {
                builder.initPacketMagicHeader = Optional.empty();
            }
        }
        if (interfaceProxy.responsePacketMagicHeader.length() > 0) {
            String str2 = interfaceProxy.responsePacketMagicHeader;
            if (str2 != null && !str2.trim().isEmpty()) {
                builder.responsePacketMagicHeader = Optional.of(str2.trim());
            } else {
                builder.responsePacketMagicHeader = Optional.empty();
            }
        }
        if (interfaceProxy.underloadPacketMagicHeader.length() > 0) {
            String str3 = interfaceProxy.underloadPacketMagicHeader;
            if (str3 != null && !str3.trim().isEmpty()) {
                builder.underloadPacketMagicHeader = Optional.of(str3.trim());
            } else {
                builder.underloadPacketMagicHeader = Optional.empty();
            }
        }
        if (interfaceProxy.transportPacketMagicHeader.length() > 0) {
            String str4 = interfaceProxy.transportPacketMagicHeader;
            if (str4 != null && !str4.trim().isEmpty()) {
                builder.transportPacketMagicHeader = Optional.of(str4.trim());
            } else {
                builder.transportPacketMagicHeader = Optional.empty();
            }
        }
        if (interfaceProxy.specialJunkI1.length() > 0) {
            String str5 = interfaceProxy.specialJunkI1;
            if (str5 != null && !str5.trim().isEmpty()) {
                builder.specialJunkI1 = Optional.of(str5.trim());
            } else {
                builder.specialJunkI1 = Optional.empty();
            }
        }
        if (interfaceProxy.specialJunkI2.length() > 0) {
            String str6 = interfaceProxy.specialJunkI2;
            if (str6 != null && !str6.trim().isEmpty()) {
                builder.specialJunkI2 = Optional.of(str6.trim());
            } else {
                builder.specialJunkI2 = Optional.empty();
            }
        }
        if (interfaceProxy.specialJunkI3.length() > 0) {
            String str7 = interfaceProxy.specialJunkI3;
            if (str7 != null && !str7.trim().isEmpty()) {
                builder.specialJunkI3 = Optional.of(str7.trim());
            } else {
                builder.specialJunkI3 = Optional.empty();
            }
        }
        if (interfaceProxy.specialJunkI4.length() > 0) {
            String str8 = interfaceProxy.specialJunkI4;
            if (str8 != null && !str8.trim().isEmpty()) {
                builder.specialJunkI4 = Optional.of(str8.trim());
            } else {
                builder.specialJunkI4 = Optional.empty();
            }
        }
        if (interfaceProxy.specialJunkI5.length() > 0) {
            String str9 = interfaceProxy.specialJunkI5;
            if (str9 != null && !str9.trim().isEmpty()) {
                builder.specialJunkI5 = Optional.of(str9.trim());
            } else {
                builder.specialJunkI5 = Optional.empty();
            }
        }
        if (interfaceProxy.privateKey.length() > 0) {
            builder.parsePrivateKey(interfaceProxy.privateKey);
        }
        keyPair.publicKey = builder.build();
        ((ArrayList) keyPair.privateKey).addAll(arrayList);
        if (((Interface) keyPair.publicKey) != null) {
            return new Config(keyPair);
        }
        throw new IllegalArgumentException("An [Interface] section is required");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.f0interface, i);
        int i2 = Build.VERSION.SDK_INT;
        ObservableArrayList observableArrayList = this.peers;
        if (i2 >= 29) {
            dest.writeParcelableList(observableArrayList, i);
        } else {
            dest.writeTypedList(observableArrayList);
        }
    }

    public ConfigProxy(Config other) {
        Intrinsics.checkNotNullParameter(other, "other");
        this.peers = new ObservableArrayList();
        Interface r1 = other.interfaze;
        Intrinsics.checkNotNullExpressionValue(r1, "getInterface(...)");
        this.f0interface = new InterfaceProxy(r1);
        List<Peer> list = other.peers;
        Intrinsics.checkNotNullExpressionValue(list, "getPeers(...)");
        for (Peer peer : list) {
            Intrinsics.checkNotNull(peer);
            PeerProxy peerProxy = new PeerProxy(peer);
            this.peers.add(peerProxy);
            peerProxy.bind(this);
        }
    }

    public ConfigProxy() {
        this.peers = new ObservableArrayList();
        this.f0interface = new InterfaceProxy();
    }
}
