package com.portal.wg.lite.util;

import android.content.res.Resources;
import android.os.RemoteException;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import com.google.zxing.ChecksumException;
import com.google.zxing.NotFoundException;
import com.portal.wg.lite.Application;
import com.portal.wg.lite.R;
import com.portal.wg.lite.backend.BackendException;
import com.portal.wg.lite.config.BadConfigException;
import com.portal.wg.lite.config.InetEndpoint;
import com.portal.wg.lite.config.InetNetwork;
import com.portal.wg.lite.config.ParseException;
import com.portal.wg.lite.crypto.Key;
import com.portal.wg.lite.crypto.KeyFormatException;
import com.portal.wg.lite.util.RootShell;
import java.net.InetAddress;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class ErrorMessages {
    public static final Object BCE_REASON_MAP = MapsKt__MapsKt.mapOf(new Pair(BadConfigException.Reason.INVALID_KEY, Integer.valueOf(R.string.bad_config_reason_invalid_key)), new Pair(BadConfigException.Reason.INVALID_NUMBER, Integer.valueOf(R.string.bad_config_reason_invalid_number)), new Pair(BadConfigException.Reason.INVALID_VALUE, Integer.valueOf(R.string.bad_config_reason_invalid_value)), new Pair(BadConfigException.Reason.MISSING_ATTRIBUTE, Integer.valueOf(R.string.bad_config_reason_missing_attribute)), new Pair(BadConfigException.Reason.MISSING_SECTION, Integer.valueOf(R.string.bad_config_reason_missing_section)), new Pair(BadConfigException.Reason.SYNTAX_ERROR, Integer.valueOf(R.string.bad_config_reason_syntax_error)), new Pair(BadConfigException.Reason.UNKNOWN_ATTRIBUTE, Integer.valueOf(R.string.bad_config_reason_unknown_attribute)), new Pair(BadConfigException.Reason.UNKNOWN_SECTION, Integer.valueOf(R.string.bad_config_reason_unknown_section)));
    public static final Object BE_REASON_MAP = MapsKt__MapsKt.mapOf(new Pair(BackendException.Reason.UNKNOWN_KERNEL_MODULE_NAME, Integer.valueOf(R.string.module_version_error)), new Pair(BackendException.Reason.AWG_QUICK_CONFIG_ERROR_CODE, Integer.valueOf(R.string.tunnel_config_error)), new Pair(BackendException.Reason.TUNNEL_MISSING_CONFIG, Integer.valueOf(R.string.no_config_error)), new Pair(BackendException.Reason.VPN_NOT_AUTHORIZED, Integer.valueOf(R.string.vpn_not_authorized_error)), new Pair(BackendException.Reason.UNABLE_TO_START_VPN, Integer.valueOf(R.string.vpn_start_error)), new Pair(BackendException.Reason.TUN_CREATION_ERROR, Integer.valueOf(R.string.tun_create_error)), new Pair(BackendException.Reason.GO_ACTIVATION_ERROR_CODE, Integer.valueOf(R.string.tunnel_on_error)), new Pair(BackendException.Reason.DNS_RESOLUTION_FAILURE, Integer.valueOf(R.string.tunnel_dns_failure)));
    public static final Object KFE_FORMAT_MAP = MapsKt__MapsKt.mapOf(new Pair(Key.Format.BASE64, Integer.valueOf(R.string.key_length_explanation_base64)), new Pair(Key.Format.BINARY, Integer.valueOf(R.string.key_length_explanation_binary)), new Pair(Key.Format.HEX, Integer.valueOf(R.string.key_length_explanation_hex)));
    public static final Object KFE_TYPE_MAP = MapsKt__MapsKt.mapOf(new Pair(KeyFormatException.Type.CONTENTS, Integer.valueOf(R.string.key_contents_error)), new Pair(KeyFormatException.Type.LENGTH, Integer.valueOf(R.string.key_length_error)));
    public static final Object PE_CLASS_MAP = MapsKt__MapsKt.mapOf(new Pair(InetAddress.class, Integer.valueOf(R.string.parse_error_inet_address)), new Pair(InetEndpoint.class, Integer.valueOf(R.string.parse_error_inet_endpoint)), new Pair(InetNetwork.class, Integer.valueOf(R.string.parse_error_inet_network)), new Pair(Integer.TYPE, Integer.valueOf(R.string.parse_error_integer)));
    public static final Object RSE_REASON_MAP = MapsKt__MapsKt.mapOf(new Pair(RootShell.RootShellException.Reason.NO_ROOT_ACCESS, Integer.valueOf(R.string.error_root)), new Pair(RootShell.RootShellException.Reason.SHELL_MARKER_COUNT_ERROR, Integer.valueOf(R.string.shell_marker_count_error)), new Pair(RootShell.RootShellException.Reason.SHELL_EXIT_STATUS_READ_ERROR, Integer.valueOf(R.string.shell_exit_status_read_error)), new Pair(RootShell.RootShellException.Reason.SHELL_START_ERROR, Integer.valueOf(R.string.shell_start_error)), new Pair(RootShell.RootShellException.Reason.CREATE_BIN_DIR_ERROR, Integer.valueOf(R.string.create_bin_dir_error)), new Pair(RootShell.RootShellException.Reason.CREATE_TEMP_DIR_ERROR, Integer.valueOf(R.string.create_temp_dir_error)));

    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v50, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.Map, java.lang.Object] */
    public static String get(Throwable th) {
        String string;
        Integer valueOf;
        String str;
        String string2;
        String str2 = Application.USER_AGENT;
        Resources resources = ResultKt.get().getResources();
        if (th == null) {
            String string3 = resources.getString(R.string.unknown_error);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        while (th.getCause() != null && !(th instanceof BadConfigException) && !(th instanceof BackendException) && !(th instanceof RootShell.RootShellException)) {
            Throwable cause = th.getCause();
            Intrinsics.checkNotNull(cause);
            if (cause instanceof RemoteException) {
                break;
            }
            th = cause;
        }
        if (th instanceof BadConfigException) {
            Intrinsics.checkNotNull(resources);
            BadConfigException badConfigException = (BadConfigException) th;
            int i = badConfigException.section;
            int i2 = badConfigException.location;
            if (badConfigException.getCause() instanceof KeyFormatException) {
                KeyFormatException keyFormatException = (KeyFormatException) badConfigException.getCause();
                Intrinsics.checkNotNull(keyFormatException);
                string = resources.getString(((Number) MapsKt__MapsKt.getValue(KFE_TYPE_MAP, keyFormatException.type)).intValue());
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else if (badConfigException.getCause() instanceof ParseException) {
                ParseException parseException = (ParseException) badConfigException.getCause();
                Intrinsics.checkNotNull(parseException);
                Class cls = parseException.parsingClass;
                ?? r6 = PE_CLASS_MAP;
                if (r6.containsKey(cls)) {
                    valueOf = (Integer) r6.get(cls);
                } else {
                    valueOf = Integer.valueOf(R.string.parse_error_generic);
                }
                Intrinsics.checkNotNull(valueOf);
                String string4 = resources.getString(valueOf.intValue());
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                string = resources.getString(R.string.parse_error_reason, string4, parseException.text);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else {
                string = resources.getString(((Number) MapsKt__MapsKt.getValue(BCE_REASON_MAP, badConfigException.reason)).intValue(), badConfigException.text);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            String str3 = "";
            if (i2 == 1) {
                string2 = resources.getString(R.string.bad_config_context_top_level, Fragment$$ExternalSyntheticOutline0.getName$1(i));
            } else {
                String name$1 = Fragment$$ExternalSyntheticOutline0.getName$1(i);
                switch (i2) {
                    case 1:
                        str = "";
                        break;
                    case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                        str = "Address";
                        break;
                    case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                        str = "AllowedIPs";
                        break;
                    case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                        str = "DNS";
                        break;
                    case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                        str = "Endpoint";
                        break;
                    case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                        str = "ExcludedApplications";
                        break;
                    case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                        str = "IncludedApplications";
                        break;
                    case 8:
                        str = "ListenPort";
                        break;
                    case 9:
                        str = "MTU";
                        break;
                    case 10:
                        str = "PersistentKeepalive";
                        break;
                    case 11:
                        str = "PresharedKey";
                        break;
                    case 12:
                        str = "PrivateKey";
                        break;
                    case 13:
                        str = "PublicKey";
                        break;
                    case 14:
                        str = "JunkPacketCount";
                        break;
                    case 15:
                        str = "JunkPacketMinSize";
                        break;
                    case 16:
                        str = "JunkPacketMaxSize";
                        break;
                    case 17:
                        str = "InitPacketJunkSize";
                        break;
                    case 18:
                        str = "ResponsePacketJunkSize";
                        break;
                    case 19:
                        str = "CookieReplyPacketJunkSize";
                        break;
                    case 20:
                        str = "TransportPacketJunkSize";
                        break;
                    case 21:
                        str = "InitPacketMagicHeader";
                        break;
                    case 22:
                        str = "ResponsePacketMagicHeader";
                        break;
                    case 23:
                        str = "UnderloadPacketMagicHeader";
                        break;
                    case 24:
                        str = "TransportPacketMagicHeader";
                        break;
                    case 25:
                        str = "SpecialJunkI1";
                        break;
                    case 26:
                        str = "SpecialJunkI2";
                        break;
                    case 27:
                        str = "SpecialJunkI3";
                        break;
                    case 28:
                        str = "SpecialJunkI4";
                        break;
                    case 29:
                        str = "SpecialJunkI5";
                        break;
                    default:
                        throw null;
                }
                string2 = resources.getString(R.string.bad_config_context, name$1, str);
            }
            Intrinsics.checkNotNull(string2);
            if (badConfigException.getCause() instanceof KeyFormatException) {
                KeyFormatException keyFormatException2 = (KeyFormatException) badConfigException.getCause();
                Intrinsics.checkNotNull(keyFormatException2);
                if (keyFormatException2.type == KeyFormatException.Type.LENGTH) {
                    str3 = resources.getString(((Number) MapsKt__MapsKt.getValue(KFE_FORMAT_MAP, keyFormatException2.format)).intValue());
                    Intrinsics.checkNotNullExpressionValue(str3, "getString(...)");
                }
            } else if (badConfigException.getCause() instanceof ParseException) {
                ParseException parseException2 = (ParseException) badConfigException.getCause();
                Intrinsics.checkNotNull(parseException2);
                if (parseException2.getLocalizedMessage() != null) {
                    str3 = ": " + parseException2.getLocalizedMessage();
                }
            } else if (i2 == 8) {
                str3 = resources.getString(R.string.bad_config_explanation_udp_port);
                Intrinsics.checkNotNullExpressionValue(str3, "getString(...)");
            } else if (i2 == 9) {
                str3 = resources.getString(R.string.bad_config_explanation_positive_number);
                Intrinsics.checkNotNullExpressionValue(str3, "getString(...)");
            } else if (i2 == 10) {
                str3 = resources.getString(R.string.bad_config_explanation_pka);
                Intrinsics.checkNotNullExpressionValue(str3, "getString(...)");
            }
            return Fragment$$ExternalSyntheticOutline0.m(resources.getString(R.string.bad_config_error, string, string2), str3);
        }
        if (th instanceof BackendException) {
            BackendException backendException = (BackendException) th;
            int intValue = ((Number) MapsKt__MapsKt.getValue(BE_REASON_MAP, backendException.reason)).intValue();
            Object[] objArr = backendException.format;
            String string5 = resources.getString(intValue, Arrays.copyOf(objArr, objArr.length));
            Intrinsics.checkNotNull(string5);
            return string5;
        }
        if (th instanceof RootShell.RootShellException) {
            RootShell.RootShellException rootShellException = (RootShell.RootShellException) th;
            int intValue2 = ((Number) MapsKt__MapsKt.getValue(RSE_REASON_MAP, rootShellException.reason)).intValue();
            Object[] objArr2 = rootShellException.format;
            String string6 = resources.getString(intValue2, Arrays.copyOf(objArr2, objArr2.length));
            Intrinsics.checkNotNull(string6);
            return string6;
        }
        if (th instanceof NotFoundException) {
            String string7 = resources.getString(R.string.error_no_qr_found);
            Intrinsics.checkNotNull(string7);
            return string7;
        }
        if (th instanceof ChecksumException) {
            String string8 = resources.getString(R.string.error_qr_checksum);
            Intrinsics.checkNotNull(string8);
            return string8;
        }
        if (th.getLocalizedMessage() != null) {
            String localizedMessage = th.getLocalizedMessage();
            Intrinsics.checkNotNull(localizedMessage);
            return localizedMessage;
        }
        String string9 = resources.getString(R.string.generic_error, th.getClass().getSimpleName());
        Intrinsics.checkNotNull(string9);
        return string9;
    }
}
