package org.telegram.ui.Opexgram;

import android.content.SharedPreferences;

import org.telegram.messenger.ApplicationLoader;

public final class OpexgramQuickReactions {

    private static SharedPreferences prefs;

    private static synchronized SharedPreferences getPrefs() {
        if (prefs == null) {
            prefs = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_quick_reactions", 0);
        }
        return prefs;
    }

    public static boolean isEnabled() {
        return getPrefs().getBoolean("enabled", true);
    }

    public static void setEnabled(boolean value) {
        getPrefs().edit().putBoolean("enabled", value).apply();
    }
}
