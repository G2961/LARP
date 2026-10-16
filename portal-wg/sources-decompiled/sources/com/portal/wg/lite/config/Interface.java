package com.portal.wg.lite.config;

import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import com.portal.wg.lite.config.BadConfigException;
import com.portal.wg.lite.crypto.Key;
import com.portal.wg.lite.crypto.KeyFormatException;
import com.portal.wg.lite.crypto.KeyPair;
import java.net.InetAddress;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class Interface {
    public final Set addresses;
    public final Optional cookieReplyPacketJunkSize;
    public final Set dnsSearchDomains;
    public final Set dnsServers;
    public final Set excludedApplications;
    public final Set includedApplications;
    public final Optional initPacketJunkSize;
    public final Optional initPacketMagicHeader;
    public final Optional junkPacketCount;
    public final Optional junkPacketMaxSize;
    public final Optional junkPacketMinSize;
    public final KeyPair keyPair;
    public final Optional listenPort;
    public final Optional mtu;
    public final Optional responsePacketJunkSize;
    public final Optional responsePacketMagicHeader;
    public final Optional specialJunkI1;
    public final Optional specialJunkI2;
    public final Optional specialJunkI3;
    public final Optional specialJunkI4;
    public final Optional specialJunkI5;
    public final Optional transportPacketJunkSize;
    public final Optional transportPacketMagicHeader;
    public final Optional underloadPacketMagicHeader;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class Builder {
        public KeyPair keyPair;
        public final LinkedHashSet addresses = new LinkedHashSet();
        public final LinkedHashSet dnsServers = new LinkedHashSet();
        public final LinkedHashSet dnsSearchDomains = new LinkedHashSet();
        public final LinkedHashSet excludedApplications = new LinkedHashSet();
        public final LinkedHashSet includedApplications = new LinkedHashSet();
        public Optional listenPort = Optional.empty();
        public Optional mtu = Optional.empty();
        public Optional junkPacketCount = Optional.empty();
        public Optional junkPacketMinSize = Optional.empty();
        public Optional junkPacketMaxSize = Optional.empty();
        public Optional initPacketJunkSize = Optional.empty();
        public Optional responsePacketJunkSize = Optional.empty();
        public Optional cookieReplyPacketJunkSize = Optional.empty();
        public Optional transportPacketJunkSize = Optional.empty();
        public Optional initPacketMagicHeader = Optional.empty();
        public Optional responsePacketMagicHeader = Optional.empty();
        public Optional underloadPacketMagicHeader = Optional.empty();
        public Optional transportPacketMagicHeader = Optional.empty();
        public Optional specialJunkI1 = Optional.empty();
        public Optional specialJunkI2 = Optional.empty();
        public Optional specialJunkI3 = Optional.empty();
        public Optional specialJunkI4 = Optional.empty();
        public Optional specialJunkI5 = Optional.empty();

        public final Interface build() {
            if (this.keyPair != null) {
                if (!this.includedApplications.isEmpty() && !this.excludedApplications.isEmpty()) {
                    throw new BadConfigException(2, 7, BadConfigException.Reason.INVALID_KEY, null, null);
                }
                return new Interface(this);
            }
            throw new BadConfigException(2, 12, BadConfigException.Reason.MISSING_ATTRIBUTE, null, null);
        }

        public final void parseAddresses(CharSequence charSequence) {
            try {
                for (String str : Attribute.LIST_SEPARATOR.split(charSequence)) {
                    this.addresses.add(InetNetwork.parse(str));
                }
            } catch (ParseException e) {
                throw new BadConfigException(2, 2, BadConfigException.Reason.INVALID_VALUE, e.text, e);
            }
        }

        public final void parseCookieReplyPacketJunkSize(String str) {
            Optional of;
            try {
                int parseInt = Integer.parseInt(str);
                if (parseInt >= 0) {
                    if (parseInt == 0) {
                        of = Optional.empty();
                    } else {
                        of = Optional.of(Integer.valueOf(parseInt));
                    }
                    this.cookieReplyPacketJunkSize = of;
                    return;
                }
                throw new BadConfigException(2, 19, BadConfigException.Reason.INVALID_VALUE, String.valueOf(parseInt), null);
            } catch (NumberFormatException e) {
                throw new BadConfigException(2, 19, str, e);
            }
        }

        public final void parseDnsServers(CharSequence charSequence) {
            try {
                for (String str : Attribute.LIST_SEPARATOR.split(charSequence)) {
                    try {
                        this.dnsServers.add(InetAddresses.parse(str));
                    } catch (ParseException e) {
                        if (e.parsingClass == InetAddress.class && InetAddresses.VALID_HOSTNAME.matcher(str).matches()) {
                            this.dnsSearchDomains.add(str);
                        } else {
                            throw e;
                        }
                    }
                }
            } catch (ParseException e2) {
                throw new BadConfigException(2, 4, BadConfigException.Reason.INVALID_VALUE, e2.text, e2);
            }
        }

        public final void parseInitPacketJunkSize(String str) {
            Optional of;
            try {
                int parseInt = Integer.parseInt(str);
                if (parseInt >= 0) {
                    if (parseInt == 0) {
                        of = Optional.empty();
                    } else {
                        of = Optional.of(Integer.valueOf(parseInt));
                    }
                    this.initPacketJunkSize = of;
                    return;
                }
                throw new BadConfigException(2, 17, BadConfigException.Reason.INVALID_VALUE, String.valueOf(parseInt), null);
            } catch (NumberFormatException e) {
                throw new BadConfigException(2, 17, str, e);
            }
        }

        public final void parseJunkPacketCount(String str) {
            Optional of;
            try {
                int parseInt = Integer.parseInt(str);
                if (parseInt >= 0) {
                    if (parseInt == 0) {
                        of = Optional.empty();
                    } else {
                        of = Optional.of(Integer.valueOf(parseInt));
                    }
                    this.junkPacketCount = of;
                    return;
                }
                throw new BadConfigException(2, 14, BadConfigException.Reason.INVALID_VALUE, String.valueOf(parseInt), null);
            } catch (NumberFormatException e) {
                throw new BadConfigException(2, 14, str, e);
            }
        }

        public final void parseJunkPacketMaxSize(String str) {
            Optional of;
            try {
                int parseInt = Integer.parseInt(str);
                if (parseInt >= 0) {
                    if (parseInt == 0) {
                        of = Optional.empty();
                    } else {
                        of = Optional.of(Integer.valueOf(parseInt));
                    }
                    this.junkPacketMaxSize = of;
                    return;
                }
                throw new BadConfigException(2, 16, BadConfigException.Reason.INVALID_VALUE, String.valueOf(parseInt), null);
            } catch (NumberFormatException e) {
                throw new BadConfigException(2, 16, str, e);
            }
        }

        public final void parseJunkPacketMinSize(String str) {
            Optional of;
            try {
                int parseInt = Integer.parseInt(str);
                if (parseInt >= 0) {
                    if (parseInt == 0) {
                        of = Optional.empty();
                    } else {
                        of = Optional.of(Integer.valueOf(parseInt));
                    }
                    this.junkPacketMinSize = of;
                    return;
                }
                throw new BadConfigException(2, 15, BadConfigException.Reason.INVALID_VALUE, String.valueOf(parseInt), null);
            } catch (NumberFormatException e) {
                throw new BadConfigException(2, 15, str, e);
            }
        }

        public final void parseListenPort(String str) {
            Optional of;
            try {
                int parseInt = Integer.parseInt(str);
                if (parseInt >= 0 && parseInt <= 65535) {
                    if (parseInt == 0) {
                        of = Optional.empty();
                    } else {
                        of = Optional.of(Integer.valueOf(parseInt));
                    }
                    this.listenPort = of;
                    return;
                }
                throw new BadConfigException(2, 8, BadConfigException.Reason.INVALID_VALUE, String.valueOf(parseInt), null);
            } catch (NumberFormatException e) {
                throw new BadConfigException(2, 8, str, e);
            }
        }

        public final void parseMtu(String str) {
            Optional of;
            try {
                int parseInt = Integer.parseInt(str);
                if (parseInt >= 0) {
                    if (parseInt == 0) {
                        of = Optional.empty();
                    } else {
                        of = Optional.of(Integer.valueOf(parseInt));
                    }
                    this.mtu = of;
                    return;
                }
                throw new BadConfigException(2, 9, BadConfigException.Reason.INVALID_VALUE, String.valueOf(parseInt), null);
            } catch (NumberFormatException e) {
                throw new BadConfigException(2, 9, str, e);
            }
        }

        public final void parsePrivateKey(String str) {
            try {
                this.keyPair = new KeyPair(Key.fromBase64(str));
            } catch (KeyFormatException e) {
                throw new BadConfigException(2, 12, e);
            }
        }

        public final void parseResponsePacketJunkSize(String str) {
            Optional of;
            try {
                int parseInt = Integer.parseInt(str);
                if (parseInt >= 0) {
                    if (parseInt == 0) {
                        of = Optional.empty();
                    } else {
                        of = Optional.of(Integer.valueOf(parseInt));
                    }
                    this.responsePacketJunkSize = of;
                    return;
                }
                throw new BadConfigException(2, 18, BadConfigException.Reason.INVALID_VALUE, String.valueOf(parseInt), null);
            } catch (NumberFormatException e) {
                throw new BadConfigException(2, 18, str, e);
            }
        }

        public final void parseTransportPacketJunkSize(String str) {
            Optional of;
            try {
                int parseInt = Integer.parseInt(str);
                if (parseInt >= 0) {
                    if (parseInt == 0) {
                        of = Optional.empty();
                    } else {
                        of = Optional.of(Integer.valueOf(parseInt));
                    }
                    this.transportPacketJunkSize = of;
                    return;
                }
                throw new BadConfigException(2, 20, BadConfigException.Reason.INVALID_VALUE, String.valueOf(parseInt), null);
            } catch (NumberFormatException e) {
                throw new BadConfigException(2, 20, str, e);
            }
        }
    }

    public Interface(Builder builder) {
        this.addresses = Collections.unmodifiableSet(new LinkedHashSet(builder.addresses));
        this.dnsServers = Collections.unmodifiableSet(new LinkedHashSet(builder.dnsServers));
        this.dnsSearchDomains = Collections.unmodifiableSet(new LinkedHashSet(builder.dnsSearchDomains));
        this.excludedApplications = Collections.unmodifiableSet(new LinkedHashSet(builder.excludedApplications));
        this.includedApplications = Collections.unmodifiableSet(new LinkedHashSet(builder.includedApplications));
        KeyPair keyPair = builder.keyPair;
        Objects.requireNonNull(keyPair, "Interfaces must have a private key");
        this.keyPair = keyPair;
        this.listenPort = builder.listenPort;
        this.mtu = builder.mtu;
        this.junkPacketCount = builder.junkPacketCount;
        this.junkPacketMinSize = builder.junkPacketMinSize;
        this.junkPacketMaxSize = builder.junkPacketMaxSize;
        this.initPacketJunkSize = builder.initPacketJunkSize;
        this.responsePacketJunkSize = builder.responsePacketJunkSize;
        this.cookieReplyPacketJunkSize = builder.cookieReplyPacketJunkSize;
        this.transportPacketJunkSize = builder.transportPacketJunkSize;
        this.initPacketMagicHeader = builder.initPacketMagicHeader;
        this.responsePacketMagicHeader = builder.responsePacketMagicHeader;
        this.underloadPacketMagicHeader = builder.underloadPacketMagicHeader;
        this.transportPacketMagicHeader = builder.transportPacketMagicHeader;
        this.specialJunkI1 = builder.specialJunkI1;
        this.specialJunkI2 = builder.specialJunkI2;
        this.specialJunkI3 = builder.specialJunkI3;
        this.specialJunkI4 = builder.specialJunkI4;
        this.specialJunkI5 = builder.specialJunkI5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Interface)) {
            return false;
        }
        Interface r4 = (Interface) obj;
        if (!this.addresses.equals(r4.addresses) || !this.dnsServers.equals(r4.dnsServers) || !this.dnsSearchDomains.equals(r4.dnsSearchDomains) || !this.excludedApplications.equals(r4.excludedApplications) || !this.includedApplications.equals(r4.includedApplications) || !this.keyPair.equals(r4.keyPair) || !this.listenPort.equals(r4.listenPort) || !this.mtu.equals(r4.mtu) || !this.junkPacketCount.equals(r4.junkPacketCount) || !this.junkPacketMinSize.equals(r4.junkPacketMinSize) || !this.junkPacketMaxSize.equals(r4.junkPacketMaxSize) || !this.initPacketJunkSize.equals(r4.initPacketJunkSize) || !this.responsePacketJunkSize.equals(r4.responsePacketJunkSize) || !this.cookieReplyPacketJunkSize.equals(r4.cookieReplyPacketJunkSize) || !this.transportPacketJunkSize.equals(r4.transportPacketJunkSize) || !this.initPacketMagicHeader.equals(r4.initPacketMagicHeader) || !this.responsePacketMagicHeader.equals(r4.responsePacketMagicHeader) || !this.underloadPacketMagicHeader.equals(r4.underloadPacketMagicHeader) || !this.transportPacketMagicHeader.equals(r4.transportPacketMagicHeader) || !this.specialJunkI1.equals(r4.specialJunkI1) || !this.specialJunkI2.equals(r4.specialJunkI2) || !this.specialJunkI3.equals(r4.specialJunkI3) || !this.specialJunkI4.equals(r4.specialJunkI4) || !this.specialJunkI5.equals(r4.specialJunkI5)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.specialJunkI5.hashCode() + Fragment$$ExternalSyntheticOutline0.m(this.specialJunkI4, Fragment$$ExternalSyntheticOutline0.m(this.specialJunkI3, Fragment$$ExternalSyntheticOutline0.m(this.specialJunkI2, Fragment$$ExternalSyntheticOutline0.m(this.specialJunkI1, Fragment$$ExternalSyntheticOutline0.m(this.transportPacketMagicHeader, Fragment$$ExternalSyntheticOutline0.m(this.underloadPacketMagicHeader, Fragment$$ExternalSyntheticOutline0.m(this.responsePacketMagicHeader, Fragment$$ExternalSyntheticOutline0.m(this.initPacketMagicHeader, Fragment$$ExternalSyntheticOutline0.m(this.transportPacketJunkSize, Fragment$$ExternalSyntheticOutline0.m(this.cookieReplyPacketJunkSize, Fragment$$ExternalSyntheticOutline0.m(this.responsePacketJunkSize, Fragment$$ExternalSyntheticOutline0.m(this.initPacketJunkSize, Fragment$$ExternalSyntheticOutline0.m(this.junkPacketMaxSize, Fragment$$ExternalSyntheticOutline0.m(this.junkPacketMinSize, Fragment$$ExternalSyntheticOutline0.m(this.junkPacketCount, Fragment$$ExternalSyntheticOutline0.m(this.mtu, Fragment$$ExternalSyntheticOutline0.m(this.listenPort, (this.keyPair.hashCode() + ((this.includedApplications.hashCode() + ((this.excludedApplications.hashCode() + ((this.dnsServers.hashCode() + ((this.addresses.hashCode() + 31) * 31)) * 31)) * 31)) * 31)) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(Interface ");
        sb.append(((Key) this.keyPair.publicKey).toBase64());
        this.listenPort.ifPresent(new Interface$$ExternalSyntheticLambda2(sb, 0));
        sb.append(')');
        return sb.toString();
    }
}
