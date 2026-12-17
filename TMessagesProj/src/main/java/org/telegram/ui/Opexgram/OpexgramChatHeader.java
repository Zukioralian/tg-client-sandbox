package org.telegram.ui.Opexgram;

import android.content.SharedPreferences;

import org.telegram.messenger.ApplicationLoader;

/** Port of ef4.java (opexgram_chat_header). */
public final class OpexgramChatHeader {

    private static SharedPreferences prefs;
    private static volatile boolean loaded;
    public static boolean expressive;

    public static void ensureLoaded() {
        if (loaded) {
            return;
        }
        synchronized (OpexgramChatHeader.class) {
            if (loaded) {
                return;
            }
            try {
                expressive = getPrefs().getBoolean("expressive", false);
            } catch (Throwable ignore) {
            }
            loaded = true;
        }
    }

    public static boolean isExpressive() {
        ensureLoaded();
        return expressive;
    }

    public static void setExpressive(boolean value) {
        ensureLoaded();
        expressive = value;
        getPrefs().edit().putBoolean("expressive", value).apply();
    }

    public static synchronized SharedPreferences getPrefs() {
        if (prefs == null) {
            prefs = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_chat_header", 0);
        }
        return prefs;
    }
}
