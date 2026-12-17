package org.telegram.ui.Opexgram;

import android.content.SharedPreferences;

import org.telegram.messenger.ApplicationLoader;

/** Port of to4.java (opexgram_stories). */
public final class OpexgramStories {

    private static SharedPreferences prefs;
    private static volatile boolean loaded;
    public static boolean hideList;
    public static boolean hideProfile;
    public static boolean hidePosting;

    public static void ensureLoaded() {
        if (loaded) {
            return;
        }
        synchronized (OpexgramStories.class) {
            if (loaded) {
                return;
            }
            try {
                SharedPreferences p = getPrefs();
                hideList = p.getBoolean("hide_list", false);
                hideProfile = p.getBoolean("hide_profile", false);
                hidePosting = p.getBoolean("hide_posting", false);
            } catch (Throwable ignore) {
            }
            loaded = true;
        }
    }

    public static boolean isHideList() {
        ensureLoaded();
        return hideList;
    }

    public static boolean isHideProfile() {
        ensureLoaded();
        return hideProfile;
    }

    public static boolean isHidePosting() {
        ensureLoaded();
        return hidePosting;
    }

    public static synchronized SharedPreferences getPrefs() {
        if (prefs == null) {
            prefs = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_stories", 0);
        }
        return prefs;
    }

    public static void setBool(String key, boolean value) {
        ensureLoaded();
        if ("hide_list".equals(key)) {
            hideList = value;
        } else if ("hide_profile".equals(key)) {
            hideProfile = value;
        } else if ("hide_posting".equals(key)) {
            hidePosting = value;
        }
        try {
            getPrefs().edit().putBoolean(key, value).apply();
        } catch (Throwable ignore) {
        }
    }
}
