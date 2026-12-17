package org.telegram.messenger;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * Opexgram settings preferences.
 *
 * <p>Stores simple Opexgram feature options in the {@code "opexgram_settings"}
 * SharedPreferences file, keeping the file and key names compatible with the
 * original Opexgram implementation.</p>
 */
public final class OpexgramSettings {

    private static final String PREFS_NAME = "opexgram_settings";
    private static final String KEY_DELETE_EFFECT = "delete_effect";

    public static final int DELETE_EFFECT_MAX = 3;

    private static SharedPreferences prefs;

    private OpexgramSettings() {
    }

    private static SharedPreferences getPrefs() {
        if (prefs == null) {
            Context context = ApplicationLoader.applicationContext;
            if (context == null) {
                return null;
            }
            prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        }
        return prefs;
    }

    /** Returns the currently selected delete effect style, clamped to [0, {@link #DELETE_EFFECT_MAX}]. */
    public static int getDeleteEffect() {
        SharedPreferences p = getPrefs();
        if (p == null) {
            return 0;
        }
        int value = p.getInt(KEY_DELETE_EFFECT, 0);
        if (value < 0) {
            return 0;
        }
        if (value > DELETE_EFFECT_MAX) {
            return DELETE_EFFECT_MAX;
        }
        return value;
    }

    public static void setDeleteEffect(int style) {
        SharedPreferences p = getPrefs();
        if (p == null) {
            return;
        }
        p.edit().putInt(KEY_DELETE_EFFECT, style).apply();
    }
}
