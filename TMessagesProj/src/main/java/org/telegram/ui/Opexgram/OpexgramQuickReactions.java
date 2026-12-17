package org.telegram.ui.Opexgram;

import android.content.SharedPreferences;
import android.text.TextUtils;

import org.telegram.messenger.ApplicationLoader;

import java.util.ArrayList;

/** Port of jl4.java (opexgram_quick_reactions). */
public final class OpexgramQuickReactions {

    private static SharedPreferences prefs;
    private static final ArrayList<String> reactions = new ArrayList<>();
    private static boolean enabled = true;
    private static boolean loaded = false;

    private static synchronized SharedPreferences getPrefs() {
        if (prefs == null) {
            prefs = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_quick_reactions", 0);
        }
        return prefs;
    }

    private static synchronized void ensureLoaded() {
        if (loaded) {
            return;
        }
        loaded = true;
        String raw = "";
        try {
            SharedPreferences p = getPrefs();
            enabled = p.getBoolean("enabled", true);
            raw = p.getString("reactions", "");
        } catch (Throwable ignore) {
        }
        if (TextUtils.isEmpty(raw)) {
            return;
        }
        for (String line : raw.split("\n")) {
            String trimmed = line.trim();
            if (!trimmed.isEmpty() && !reactions.contains(trimmed) && reactions.size() < 12) {
                reactions.add(trimmed);
            }
        }
    }

    private static synchronized void save() {
        try {
            getPrefs().edit()
                    .putBoolean("enabled", enabled)
                    .putString("reactions", TextUtils.join("\n", reactions))
                    .apply();
        } catch (Throwable ignore) {
        }
    }

    public static synchronized boolean isEnabled() {
        ensureLoaded();
        return enabled;
    }

    public static synchronized void setEnabled(boolean value) {
        ensureLoaded();
        enabled = value;
        save();
    }

    public static synchronized boolean contains(String reaction) {
        ensureLoaded();
        return reactions.contains(reaction);
    }

    public static synchronized int count() {
        ensureLoaded();
        return reactions.size();
    }

    public static synchronized ArrayList<String> getReactions() {
        ensureLoaded();
        return new ArrayList<>(reactions);
    }

    public static synchronized void reset() {
        ensureLoaded();
        if (reactions.isEmpty() && enabled) {
            return;
        }
        reactions.clear();
        enabled = true;
        save();
    }
}
