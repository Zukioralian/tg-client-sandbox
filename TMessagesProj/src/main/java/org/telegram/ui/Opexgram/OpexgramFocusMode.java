package org.telegram.ui.Opexgram;

import android.content.SharedPreferences;

import org.telegram.messenger.ApplicationLoader;

public final class OpexgramFocusMode {

    private static SharedPreferences prefs;

    private static synchronized SharedPreferences getPrefs() {
        if (prefs == null) {
            prefs = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_focus_mode", 0);
        }
        return prefs;
    }

    public static boolean isEnabled() {
        return getPrefs().getBoolean("enabled", false);
    }

    public static void setEnabled(boolean value) {
        getPrefs().edit().putBoolean("enabled", value).apply();
    }

    public static boolean isBlurEnabled() {
        return getPrefs().getBoolean("blur", true);
    }

    public static void setBlurEnabled(boolean value) {
        getPrefs().edit().putBoolean("blur", value).apply();
    }
}
