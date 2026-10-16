package com.portal.wg.lite.util;

import androidx.datastore.preferences.core.Preferences$Key;
import androidx.fragment.app.FragmentKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class UserKnobs {
    public static final Preferences$Key ENABLE_KERNEL_MODULE = FragmentKt.booleanKey("enable_kernel_module");
    public static final Preferences$Key MULTIPLE_TUNNELS = FragmentKt.booleanKey("multiple_tunnels");
    public static final Preferences$Key APP_THEME = FragmentKt.stringKey("app_theme");
    public static final Preferences$Key ALLOW_REMOTE_CONTROL_INTENTS = FragmentKt.booleanKey("allow_remote_control_intents");
    public static final Preferences$Key RESTORE_ON_BOOT = FragmentKt.booleanKey("restore_on_boot");
    public static final Preferences$Key LAST_USED_TUNNEL = FragmentKt.stringKey("last_used_tunnel");
    public static final Preferences$Key HIDE_WARP_FAB = FragmentKt.booleanKey("hide_warp_fab");
    public static final Preferences$Key VPN_NOTIFICATION_ENABLED = FragmentKt.booleanKey("vpn_notification_enabled");
    public static final Preferences$Key RUNNING_TUNNELS = new Preferences$Key("enabled_configs");
}
