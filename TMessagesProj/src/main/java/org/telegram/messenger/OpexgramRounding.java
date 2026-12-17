package org.telegram.messenger;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * Opexgram unified rounding.
 *
 * <p>Stores the user's corner-rounding preferences and exposes helpers that map
 * pixel sizes to rounded pixel sizes. The preference file and keys match the
 * original Opexgram implementation so backups stay compatible.</p>
 */
public final class OpexgramRounding {

    public static final int CATEGORY_AVATARS = 0;
    public static final int CATEGORY_FIELDS = 1;
    public static final int CATEGORY_INPUT = 2;
    public static final int CATEGORY_HEADER = 3;
    public static final int CATEGORY_SHEETS = 4;
    public static final int CATEGORY_BUTTONS = 5;
    public static final int CATEGORY_COUNT = 6;

    public static final int MODE_PERCENT = 0;
    public static final int MODE_DP = 1;

    /** Preset values for the percent mode: Square, Soft, Squircle, Round. */
    private static final int[] PRESETS_PERCENT = {0, 25, 45, 100};
    /** Preset values for the absolute mode: Square, Soft, Squircle, Round. */
    private static final int[] PRESETS_DP = {0, 8, 14, 32};

    public static final int PRESET_CUSTOM = 4;

    private static final String PREFS_NAME = "opexgram_rounding";
    private static final String KEY_ENABLED = "enabled";
    private static final String KEY_MODE = "mode";
    private static final String KEY_GLOBAL = "global";
    private static final String KEY_CAT_FOLLOW = "cat_follow_";
    private static final String KEY_CAT_VALUE = "cat_value_";

    private static SharedPreferences prefs;
    private static boolean loaded;

    private static boolean enabled;
    private static boolean absolute;
    private static int globalValue = 45;
    private static final boolean[] follow = new boolean[CATEGORY_COUNT];
    private static final int[] categoryValues = new int[CATEGORY_COUNT];
    private static final int[] resolved = new int[CATEGORY_COUNT];

    private OpexgramRounding() {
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

    public static void load() {
        if (loaded) {
            return;
        }
        synchronized (OpexgramRounding.class) {
            if (loaded) {
                return;
            }
            SharedPreferences p = getPrefs();
            if (p == null) {
                resetInMemory();
                return;
            }
            enabled = p.getBoolean(KEY_ENABLED, false);
            absolute = p.getInt(KEY_MODE, MODE_PERCENT) == MODE_DP;
            final int max = maxForMode(absolute);
            final int defaultGlobal = absolute ? 14 : 45;
            globalValue = Math.max(0, Math.min(max, p.getInt(KEY_GLOBAL, defaultGlobal)));
            for (int i = 0; i < CATEGORY_COUNT; i++) {
                follow[i] = p.getBoolean(KEY_CAT_FOLLOW + i, true);
                categoryValues[i] = Math.max(0, Math.min(max, p.getInt(KEY_CAT_VALUE + i, globalValue)));
            }
            resolve();
            loaded = true;
        }
    }

    private static void resetInMemory() {
        enabled = false;
        absolute = false;
        globalValue = 45;
        for (int i = 0; i < CATEGORY_COUNT; i++) {
            follow[i] = true;
            categoryValues[i] = globalValue;
        }
        resolve();
    }

    private static void resolve() {
        for (int i = 0; i < CATEGORY_COUNT; i++) {
            resolved[i] = follow[i] ? globalValue : categoryValues[i];
        }
    }

    public static int maxForMode(boolean absoluteMode) {
        return absoluteMode ? 32 : 100;
    }

    public static int clamp(int value) {
        load();
        return clampInternal(value);
    }

    private static int clampInternal(int value) {
        final int max = maxForMode(absolute);
        return Math.max(0, Math.min(max, value));
    }

    private static SharedPreferences.Editor edit() {
        SharedPreferences p = getPrefs();
        return p == null ? null : p.edit();
    }

    private static void persistAll(SharedPreferences.Editor editor) {
        if (editor == null) {
            return;
        }
        editor.putInt(KEY_MODE, absolute ? MODE_DP : MODE_PERCENT);
        editor.putInt(KEY_GLOBAL, globalValue);
        for (int i = 0; i < CATEGORY_COUNT; i++) {
            editor.putBoolean(KEY_CAT_FOLLOW + i, follow[i]);
            editor.putInt(KEY_CAT_VALUE + i, categoryValues[i]);
        }
        editor.apply();
    }

    public static boolean isEnabled() {
        load();
        return enabled;
    }

    public static void setEnabled(boolean value) {
        load();
        if (enabled == value) {
            return;
        }
        enabled = value;
        SharedPreferences.Editor editor = edit();
        if (editor != null) {
            editor.putBoolean(KEY_ENABLED, value).apply();
        }
        resolve();
    }

    public static boolean isAbsoluteMode() {
        load();
        return absolute;
    }

    public static int getGlobalValue() {
        load();
        return globalValue;
    }

    public static int getMaxValue() {
        load();
        return maxForMode(absolute);
    }

    public static void setGlobalValue(int value) {
        load();
        value = clampInternal(value);
        if (globalValue == value) {
            return;
        }
        globalValue = value;
        SharedPreferences.Editor editor = edit();
        if (editor != null) {
            editor.putInt(KEY_GLOBAL, value).apply();
        }
        resolve();
    }

    public static int getPresetIndex() {
        load();
        for (int i = 0; i < CATEGORY_COUNT; i++) {
            if (!follow[i]) {
                return PRESET_CUSTOM;
            }
        }
        final int[] presets = absolute ? PRESETS_DP : PRESETS_PERCENT;
        for (int i = 0; i < presets.length; i++) {
            if (presets[i] == globalValue) {
                return i;
            }
        }
        return PRESET_CUSTOM;
    }

    public static int getPresetValue(int index) {
        load();
        final int[] presets = absolute ? PRESETS_DP : PRESETS_PERCENT;
        index = Math.max(0, Math.min(presets.length - 1, index));
        return presets[index];
    }

    /** Applies one of the 4 shape presets to every category. */
    public static void setPreset(int index) {
        load();
        final int[] presets = absolute ? PRESETS_DP : PRESETS_PERCENT;
        if (index < 0 || index >= presets.length) {
            return;
        }
        globalValue = clampInternal(presets[index]);
        SharedPreferences.Editor editor = edit();
        if (editor != null) {
            editor.putInt(KEY_GLOBAL, globalValue);
        }
        for (int i = 0; i < CATEGORY_COUNT; i++) {
            follow[i] = true;
            categoryValues[i] = globalValue;
            if (editor != null) {
                editor.putBoolean(KEY_CAT_FOLLOW + i, true);
                editor.putInt(KEY_CAT_VALUE + i, globalValue);
            }
        }
        if (editor != null) {
            editor.apply();
        }
        resolve();
    }

    public static void setAbsoluteMode(boolean absoluteMode) {
        load();
        if (absolute == absoluteMode) {
            return;
        }
        final int oldMax = maxForMode(absolute);
        final int newMax = maxForMode(absoluteMode);
        absolute = absoluteMode;
        globalValue = clampInternal(Math.round(globalValue * (float) newMax / oldMax));
        for (int i = 0; i < CATEGORY_COUNT; i++) {
            categoryValues[i] = clampInternal(Math.round(categoryValues[i] * (float) newMax / oldMax));
        }
        persistAll(edit());
        resolve();
    }

    public static boolean isFollowing(int category) {
        load();
        if (category < 0 || category >= CATEGORY_COUNT) {
            return true;
        }
        return follow[category];
    }

    public static void setFollow(int category) {
        load();
        if (category < 0 || category >= CATEGORY_COUNT || follow[category]) {
            return;
        }
        follow[category] = true;
        SharedPreferences.Editor editor = edit();
        if (editor != null) {
            editor.putBoolean(KEY_CAT_FOLLOW + category, true).apply();
        }
        resolve();
    }

    public static int getCategoryValue(int category) {
        load();
        if (category < 0 || category >= CATEGORY_COUNT) {
            return globalValue;
        }
        return resolved[category];
    }

    public static void setCategoryValue(int category, int value) {
        load();
        if (category < 0 || category >= CATEGORY_COUNT) {
            return;
        }
        value = clampInternal(value);
        if (!follow[category] || categoryValues[category] != value) {
            follow[category] = false;
            categoryValues[category] = value;
            SharedPreferences.Editor editor = edit();
            if (editor != null) {
                editor.putBoolean(KEY_CAT_FOLLOW + category, false);
                editor.putInt(KEY_CAT_VALUE + category, value);
                editor.apply();
            }
            resolve();
        }
    }

    public static void reset() {
        load();
        absolute = false;
        globalValue = 45;
        for (int i = 0; i < CATEGORY_COUNT; i++) {
            follow[i] = true;
            categoryValues[i] = globalValue;
        }
        persistAll(edit());
        resolve();
    }

    /**
     * Rounds a size given in pixels according to the category settings.
     * This is the equivalent of the original {@code xl4.b(float, int)}.
     */
    public static float apply(float valuePx, int category) {
        load();
        if (!enabled || valuePx <= 0 || category < 0 || category >= CATEGORY_COUNT) {
            return valuePx;
        }
        final int value = resolved[category];
        if (absolute) {
            final float maxPx = AndroidUtilities.dpf2(value);
            if (category == CATEGORY_AVATARS && value < 32) {
                return Math.min(maxPx, valuePx * 0.75f);
            }
            return Math.min(valuePx, maxPx);
        }
        return valuePx * value / 100f;
    }

    /** Rounds an integer pixel size. Equivalent of {@code xl4.a(int, int)}. */
    public static int apply(int valuePx, int category) {
        load();
        if (!enabled || valuePx <= 0 || category < 0 || category >= CATEGORY_COUNT) {
            return valuePx;
        }
        return Math.round(apply((float) valuePx, category));
    }

    public static int applyDp(int dpValue, int category) {
        return apply(AndroidUtilities.dp(dpValue), category);
    }

    public static float applyDpf(float dpValue, int category) {
        return apply(AndroidUtilities.dpf2(dpValue), category);
    }
}
