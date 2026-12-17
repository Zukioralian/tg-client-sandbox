package org.telegram.ui.Opexgram;

import android.content.SharedPreferences;
import android.text.TextUtils;

import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.R;

/** Port of ff4.java (opexgram_chats_header). */
public final class OpexgramChatsHeader {

    private static SharedPreferences prefs;
    private static volatile boolean loaded;
    public static String title = "";
    public static boolean centered = false;
    public static int snow = 1;
    public static int hat = 1;
    public static boolean searchInHeader = false;

    public static void ensureLoaded() {
        if (loaded) {
            return;
        }
        synchronized (OpexgramChatsHeader.class) {
            if (loaded) {
                return;
            }
            try {
                SharedPreferences p = getPrefs();
                String t = p.getString("title", "");
                title = t != null ? t : "";
                centered = p.getBoolean("centered", false);
                int s = p.getInt("snow", 1);
                snow = (s >= 0 && s <= 2) ? s : 1;
                int h = p.getInt("hat", 1);
                hat = (h >= 0 && h <= 2) ? h : 1;
                searchInHeader = p.getBoolean("search_in_header", false);
            } catch (Throwable ignore) {
            }
            loaded = true;
        }
    }

    public static synchronized SharedPreferences getPrefs() {
        if (prefs == null) {
            prefs = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_chats_header", 0);
        }
        return prefs;
    }

    public static boolean isCentered() {
        ensureLoaded();
        return centered;
    }

    public static String getTitle() {
        ensureLoaded();
        return TextUtils.isEmpty(title) ? ApplicationLoader.applicationContext.getResources().getString(R.string.AppName) : title;
    }

    public static void setBool(String key, boolean value) {
        ensureLoaded();
        if ("centered".equals(key)) {
            centered = value;
        } else if ("search_in_header".equals(key)) {
            searchInHeader = value;
        }
        getPrefs().edit().putBoolean(key, value).apply();
    }

    public static boolean setInt(String key, int value) {
        if (value < 0 || value > 2) {
            return false;
        }
        ensureLoaded();
        if ("snow".equals(key)) {
            snow = value;
        } else if ("hat".equals(key)) {
            hat = value;
        }
        try {
            getPrefs().edit().putInt(key, value).apply();
        } catch (Throwable ignore) {
        }
        return true;
    }
}
