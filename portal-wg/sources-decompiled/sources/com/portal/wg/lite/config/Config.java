package com.portal.wg.lite.config;

import androidx.datastore.preferences.PreferencesProto$Value;
import com.portal.wg.lite.config.BadConfigException;
import com.portal.wg.lite.config.Interface;
import com.portal.wg.lite.crypto.Key;
import com.portal.wg.lite.crypto.KeyPair;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class Config {
    public final Interface interfaze;
    public final List peers;

    public Config(KeyPair keyPair) {
        Interface r0 = (Interface) keyPair.publicKey;
        Objects.requireNonNull(r0, "An [Interface] section is required");
        this.interfaze = r0;
        this.peers = Collections.unmodifiableList(new ArrayList((ArrayList) keyPair.privateKey));
    }

    public static Config parse(InputStream inputStream) {
        return parse(new BufferedReader(new InputStreamReader(inputStream)));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Config)) {
            return false;
        }
        Config config = (Config) obj;
        if (!this.interfaze.equals(config.interfaze) || !this.peers.equals(config.peers)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.peers.hashCode() + (this.interfaze.hashCode() * 31);
    }

    public final String toAwgQuickString() {
        StringBuilder sb = new StringBuilder("[Interface]\n");
        Interface r1 = this.interfaze;
        Set set = r1.includedApplications;
        Set set2 = r1.excludedApplications;
        Set set3 = r1.dnsServers;
        StringBuilder sb2 = new StringBuilder();
        Set set4 = r1.addresses;
        if (!set4.isEmpty()) {
            sb2.append("Address = ");
            sb2.append(Attribute.join(set4));
            sb2.append('\n');
        }
        if (!set3.isEmpty()) {
            List list = (List) set3.stream().map(new Peer$$ExternalSyntheticLambda4(1)).collect(Collectors.toList());
            list.addAll(r1.dnsSearchDomains);
            sb2.append("DNS = ");
            sb2.append(Attribute.join(list));
            sb2.append('\n');
        }
        if (!set2.isEmpty()) {
            sb2.append("ExcludedApplications = ");
            sb2.append(Attribute.join(set2));
            sb2.append('\n');
        }
        if (!set.isEmpty()) {
            sb2.append("IncludedApplications = ");
            sb2.append(Attribute.join(set));
            sb2.append('\n');
        }
        r1.listenPort.ifPresent(new Interface$$ExternalSyntheticLambda2(sb2, 20));
        r1.mtu.ifPresent(new Interface$$ExternalSyntheticLambda2(sb2, 21));
        r1.junkPacketCount.ifPresent(new Interface$$ExternalSyntheticLambda2(sb2, 22));
        r1.junkPacketMinSize.ifPresent(new Interface$$ExternalSyntheticLambda2(sb2, 23));
        r1.junkPacketMaxSize.ifPresent(new Interface$$ExternalSyntheticLambda2(sb2, 24));
        r1.initPacketJunkSize.ifPresent(new Interface$$ExternalSyntheticLambda2(sb2, 25));
        r1.responsePacketJunkSize.ifPresent(new Interface$$ExternalSyntheticLambda2(sb2, 26));
        r1.cookieReplyPacketJunkSize.ifPresent(new Interface$$ExternalSyntheticLambda2(sb2, 27));
        r1.transportPacketJunkSize.ifPresent(new Interface$$ExternalSyntheticLambda2(sb2, 28));
        r1.initPacketMagicHeader.ifPresent(new Interface$$ExternalSyntheticLambda2(sb2, 11));
        r1.responsePacketMagicHeader.ifPresent(new Interface$$ExternalSyntheticLambda2(sb2, 12));
        r1.underloadPacketMagicHeader.ifPresent(new Interface$$ExternalSyntheticLambda2(sb2, 13));
        r1.transportPacketMagicHeader.ifPresent(new Interface$$ExternalSyntheticLambda2(sb2, 14));
        r1.specialJunkI1.ifPresent(new Interface$$ExternalSyntheticLambda2(sb2, 15));
        r1.specialJunkI2.ifPresent(new Interface$$ExternalSyntheticLambda2(sb2, 16));
        r1.specialJunkI3.ifPresent(new Interface$$ExternalSyntheticLambda2(sb2, 17));
        r1.specialJunkI4.ifPresent(new Interface$$ExternalSyntheticLambda2(sb2, 18));
        r1.specialJunkI5.ifPresent(new Interface$$ExternalSyntheticLambda2(sb2, 19));
        sb2.append("PrivateKey = ");
        sb2.append(((Key) r1.keyPair.privateKey).toBase64());
        sb2.append('\n');
        sb.append(sb2.toString());
        for (Peer peer : this.peers) {
            sb.append("\n[Peer]\n");
            StringBuilder sb3 = new StringBuilder();
            Set set5 = peer.allowedIps;
            if (!set5.isEmpty()) {
                sb3.append("AllowedIPs = ");
                sb3.append(Attribute.join(set5));
                sb3.append('\n');
            }
            peer.endpoint.ifPresent(new Peer$$ExternalSyntheticLambda1(sb3, 0));
            peer.persistentKeepalive.ifPresent(new Peer$$ExternalSyntheticLambda1(sb3, 7));
            peer.preSharedKey.ifPresent(new Peer$$ExternalSyntheticLambda1(sb3, 8));
            sb3.append("PublicKey = ");
            sb3.append(peer.publicKey.toBase64());
            sb3.append('\n');
            sb.append(sb3.toString());
        }
        return sb.toString();
    }

    public final String toString() {
        return "(Config " + this.interfaze + " (" + this.peers.size() + " peers))";
    }

    public static Config parse(BufferedReader bufferedReader) {
        char c;
        KeyPair keyPair = new KeyPair(29);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        boolean z = false;
        boolean z2 = false;
        while (true) {
            boolean z3 = z2;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    if (z) {
                        keyPair.parsePeer(arrayList2);
                    }
                    if (z2) {
                        Interface.Builder builder = new Interface.Builder();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            CharSequence charSequence = (CharSequence) it.next();
                            Attribute attribute = (Attribute) Attribute.parse(charSequence).orElseThrow(new Peer$$ExternalSyntheticLambda0(1, charSequence));
                            String str = attribute.key;
                            String str2 = attribute.value;
                            String lowerCase = str.toLowerCase(Locale.ENGLISH);
                            lowerCase.getClass();
                            switch (lowerCase.hashCode()) {
                                case -2018040851:
                                    if (lowerCase.equals("excludedapplications")) {
                                        c = 0;
                                        break;
                                    }
                                    break;
                                case -1876040196:
                                    if (lowerCase.equals("privatekey")) {
                                        c = 1;
                                        break;
                                    }
                                    break;
                                case -1147692044:
                                    if (lowerCase.equals("address")) {
                                        c = 2;
                                        break;
                                    }
                                    break;
                                case 3273:
                                    if (lowerCase.equals("h1")) {
                                        c = 3;
                                        break;
                                    }
                                    break;
                                case 3274:
                                    if (lowerCase.equals("h2")) {
                                        c = 4;
                                        break;
                                    }
                                    break;
                                case 3275:
                                    if (lowerCase.equals("h3")) {
                                        c = 5;
                                        break;
                                    }
                                    break;
                                case 3276:
                                    if (lowerCase.equals("h4")) {
                                        c = 6;
                                        break;
                                    }
                                    break;
                                case 3304:
                                    if (lowerCase.equals("i1")) {
                                        c = 7;
                                        break;
                                    }
                                    break;
                                case 3305:
                                    if (lowerCase.equals("i2")) {
                                        c = '\b';
                                        break;
                                    }
                                    break;
                                case 3306:
                                    if (lowerCase.equals("i3")) {
                                        c = '\t';
                                        break;
                                    }
                                    break;
                                case 3307:
                                    if (lowerCase.equals("i4")) {
                                        c = '\n';
                                        break;
                                    }
                                    break;
                                case 3308:
                                    if (lowerCase.equals("i5")) {
                                        c = 11;
                                        break;
                                    }
                                    break;
                                case 3385:
                                    if (lowerCase.equals("jc")) {
                                        c = '\f';
                                        break;
                                    }
                                    break;
                                case 3614:
                                    if (lowerCase.equals("s1")) {
                                        c = '\r';
                                        break;
                                    }
                                    break;
                                case 3615:
                                    if (lowerCase.equals("s2")) {
                                        c = 14;
                                        break;
                                    }
                                    break;
                                case 3616:
                                    if (lowerCase.equals("s3")) {
                                        c = 15;
                                        break;
                                    }
                                    break;
                                case 3617:
                                    if (lowerCase.equals("s4")) {
                                        c = 16;
                                        break;
                                    }
                                    break;
                                case 99625:
                                    if (lowerCase.equals("dns")) {
                                        c = 17;
                                        break;
                                    }
                                    break;
                                case 108462:
                                    if (lowerCase.equals("mtu")) {
                                        c = 18;
                                        break;
                                    }
                                    break;
                                case 3265722:
                                    if (lowerCase.equals("jmax")) {
                                        c = 19;
                                        break;
                                    }
                                    break;
                                case 3265960:
                                    if (lowerCase.equals("jmin")) {
                                        c = 20;
                                        break;
                                    }
                                    break;
                                case 496413663:
                                    if (lowerCase.equals("includedapplications")) {
                                        c = 21;
                                        break;
                                    }
                                    break;
                                case 874736328:
                                    if (lowerCase.equals("listenport")) {
                                        c = 22;
                                        break;
                                    }
                                    break;
                            }
                            c = 65535;
                            switch (c) {
                                case 0:
                                    String[] split = Attribute.LIST_SEPARATOR.split(str2);
                                    ArrayList arrayList3 = new ArrayList(split.length);
                                    for (String str3 : split) {
                                        Objects.requireNonNull(str3);
                                        arrayList3.add(str3);
                                    }
                                    builder.excludedApplications.addAll(Collections.unmodifiableList(arrayList3));
                                    break;
                                case 1:
                                    builder.parsePrivateKey(str2);
                                    break;
                                case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                                    builder.parseAddresses(str2);
                                    break;
                                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                                    if (str2 != null && !str2.trim().isEmpty()) {
                                        builder.initPacketMagicHeader = Optional.of(str2.trim());
                                        break;
                                    } else {
                                        builder.initPacketMagicHeader = Optional.empty();
                                        break;
                                    }
                                    break;
                                case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                                    if (str2 != null && !str2.trim().isEmpty()) {
                                        builder.responsePacketMagicHeader = Optional.of(str2.trim());
                                        break;
                                    } else {
                                        builder.responsePacketMagicHeader = Optional.empty();
                                        break;
                                    }
                                    break;
                                case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                                    if (str2 != null && !str2.trim().isEmpty()) {
                                        builder.underloadPacketMagicHeader = Optional.of(str2.trim());
                                        break;
                                    } else {
                                        builder.underloadPacketMagicHeader = Optional.empty();
                                        break;
                                    }
                                    break;
                                case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                                    if (str2 != null && !str2.trim().isEmpty()) {
                                        builder.transportPacketMagicHeader = Optional.of(str2.trim());
                                        break;
                                    } else {
                                        builder.transportPacketMagicHeader = Optional.empty();
                                        break;
                                    }
                                    break;
                                case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                                    if (str2 != null && !str2.trim().isEmpty()) {
                                        builder.specialJunkI1 = Optional.of(str2.trim());
                                        break;
                                    } else {
                                        builder.specialJunkI1 = Optional.empty();
                                        break;
                                    }
                                case '\b':
                                    if (str2 != null && !str2.trim().isEmpty()) {
                                        builder.specialJunkI2 = Optional.of(str2.trim());
                                        break;
                                    } else {
                                        builder.specialJunkI2 = Optional.empty();
                                        break;
                                    }
                                case '\t':
                                    if (str2 != null && !str2.trim().isEmpty()) {
                                        builder.specialJunkI3 = Optional.of(str2.trim());
                                        break;
                                    } else {
                                        builder.specialJunkI3 = Optional.empty();
                                        break;
                                    }
                                case '\n':
                                    if (str2 != null && !str2.trim().isEmpty()) {
                                        builder.specialJunkI4 = Optional.of(str2.trim());
                                        break;
                                    } else {
                                        builder.specialJunkI4 = Optional.empty();
                                        break;
                                    }
                                case 11:
                                    if (str2 != null && !str2.trim().isEmpty()) {
                                        builder.specialJunkI5 = Optional.of(str2.trim());
                                        break;
                                    } else {
                                        builder.specialJunkI5 = Optional.empty();
                                        break;
                                    }
                                case '\f':
                                    builder.parseJunkPacketCount(str2);
                                    break;
                                case '\r':
                                    builder.parseInitPacketJunkSize(str2);
                                    break;
                                case 14:
                                    builder.parseResponsePacketJunkSize(str2);
                                    break;
                                case 15:
                                    builder.parseCookieReplyPacketJunkSize(str2);
                                    break;
                                case 16:
                                    builder.parseTransportPacketJunkSize(str2);
                                    break;
                                case 17:
                                    builder.parseDnsServers(str2);
                                    break;
                                case 18:
                                    builder.parseMtu(str2);
                                    break;
                                case 19:
                                    builder.parseJunkPacketMaxSize(str2);
                                    break;
                                case 20:
                                    builder.parseJunkPacketMinSize(str2);
                                    break;
                                case 21:
                                    String[] split2 = Attribute.LIST_SEPARATOR.split(str2);
                                    ArrayList arrayList4 = new ArrayList(split2.length);
                                    for (String str4 : split2) {
                                        Objects.requireNonNull(str4);
                                        arrayList4.add(str4);
                                    }
                                    builder.includedApplications.addAll(Collections.unmodifiableList(arrayList4));
                                    break;
                                case 22:
                                    builder.parseListenPort(str2);
                                    break;
                                default:
                                    throw new BadConfigException(2, 1, BadConfigException.Reason.UNKNOWN_ATTRIBUTE, attribute.key, null);
                            }
                        }
                        keyPair.publicKey = builder.build();
                        return new Config(keyPair);
                    }
                    throw new BadConfigException(1, 1, BadConfigException.Reason.MISSING_SECTION, null, null);
                }
                int indexOf = readLine.indexOf(35);
                if (indexOf != -1) {
                    readLine = readLine.substring(0, indexOf);
                }
                String trim = readLine.trim();
                if (!trim.isEmpty()) {
                    boolean startsWith = trim.startsWith("[");
                    BadConfigException.Reason reason = BadConfigException.Reason.UNKNOWN_SECTION;
                    if (startsWith) {
                        if (z) {
                            keyPair.parsePeer(arrayList2);
                            arrayList2.clear();
                        }
                        if ("[Interface]".equalsIgnoreCase(trim)) {
                            break;
                        }
                        if (!"[Peer]".equalsIgnoreCase(trim)) {
                            throw new BadConfigException(1, 1, reason, trim, null);
                        }
                        z3 = false;
                        z = true;
                    } else if (z3) {
                        arrayList.add(trim);
                    } else if (z) {
                        arrayList2.add(trim);
                    } else {
                        throw new BadConfigException(1, 1, reason, trim, null);
                    }
                }
            }
            z = false;
            z2 = true;
        }
    }
}
