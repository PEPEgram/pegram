package org.telegram.messenger;

import android.content.SharedPreferences;

public class GhostMode {
    private static SharedPreferences prefs;

    public static void init(android.content.Context ctx) {
        prefs = ctx.getSharedPreferences("ghost_mode", 0);
    }

    public static boolean isEnabled() { return prefs != null && prefs.getBoolean("enabled", false); }
    public static boolean hideOnline() { return isEnabled() && prefs.getBoolean("hide_online", true); }
    public static boolean hideTyping() { return isEnabled() && prefs.getBoolean("hide_typing", true); }
    public static boolean hideRead() { return isEnabled() && prefs.getBoolean("hide_read", true); }
    public static void setEnabled(boolean v) { prefs.edit().putBoolean("enabled", v).apply(); }
    public static void setHideOnline(boolean v) { prefs.edit().putBoolean("hide_online", v).apply(); }
    public static void setHideTyping(boolean v) { prefs.edit().putBoolean("hide_typing", v).apply(); }
    public static void setHideRead(boolean v) { prefs.edit().putBoolean("hide_read", v).apply(); }
}
