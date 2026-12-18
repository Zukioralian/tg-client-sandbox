package org.telegram.ui.Opexgram;

import android.content.SharedPreferences;

import org.telegram.messenger.ApplicationLoader;

/** Port of xe4.java (opexgram_chat_box). */
public final class OpexgramChatBox {

    private static SharedPreferences prefs;
    private static boolean loaded;
    public static boolean enabled = false;
    public static int style = 0;
    public static boolean animations = true;
    public static int motion = 0;
    public static int contrast = 40;

    private static int clamp(int val, int min, int max) {
        return Math.max(min, Math.min(max, val));
    }

    public static synchronized void ensureLoaded() {
        if (loaded) {
            return;
        }
        loaded = true;
        try {
            SharedPreferences p = getPrefs();
            enabled = p.getBoolean("enabled", false);
            style = clamp(p.getInt("style", 0), 0, 1);
            animations = p.getBoolean("animations", true);
            motion = clamp(p.getInt("motion", 0), 0, 1);
            contrast = clamp(p.getInt("contrast", 40), 5, 100);
        } catch (Throwable ignore) {
        }
    }

    public static synchronized SharedPreferences getPrefs() {
        if (prefs == null) {
            prefs = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_chat_box", 0);
        }
        return prefs;
    }

    public static boolean isEnabled() {
        ensureLoaded();
        return enabled;
    }

    /** Port of xe4.a(): chat box enabled in the island/prominent style. */
    public static boolean isProminent() {
        ensureLoaded();
        return enabled && style == 1;
    }

    public static boolean isAnimationsEnabled() {
        ensureLoaded();
        return animations;
    }

    public static int getMotion() {
        ensureLoaded();
        return motion;
    }

    public static int getContrast() {
        ensureLoaded();
        return contrast;
    }

    public static int getStyleValue() {
        ensureLoaded();
        return style;
    }

    public static int getEffectiveStyle() {
        ensureLoaded();
        if (!enabled) {
            return 0;
        }
        return style == 1 ? 2 : 1;
    }

    public static synchronized void setEnabled(boolean value) {
        ensureLoaded();
        enabled = value;
        getPrefs().edit().putBoolean("enabled", value).apply();
    }

    public static synchronized void setStyle(int value) {
        ensureLoaded();
        int clamped = clamp(value, 0, 1);
        if (style == clamped) {
            return;
        }
        style = clamped;
        getPrefs().edit().putInt("style", clamped).apply();
    }

    public static synchronized void setAnimations(boolean value) {
        ensureLoaded();
        animations = value;
        getPrefs().edit().putBoolean("animations", value).apply();
    }

    public static synchronized void setMotion(int value) {
        ensureLoaded();
        motion = clamp(value, 0, 1);
        getPrefs().edit().putInt("motion", motion).apply();
    }

    public static synchronized void setContrast(int value) {
        ensureLoaded();
        contrast = clamp(value, 5, 100);
        getPrefs().edit().putInt("contrast", contrast).apply();
    }

    public static synchronized void reset() {
        ensureLoaded();
        enabled = false;
        style = 0;
        animations = true;
        motion = 0;
        contrast = 40;
        getPrefs().edit().clear().apply();
    }
}
