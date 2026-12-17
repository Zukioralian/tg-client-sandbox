package org.telegram.ui.Opexgram;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONObject;
import org.telegram.messenger.ApplicationLoader;

import java.util.Map;

/** Exports and restores Opexgram SharedPreferences as JSON. */
public final class OpexgramBackup {

    private static final String[] PREF_NAMES = {
            "opexgram_settings",
            "opexgram_rounding",
            "opexgram_swipe_actions",
            "opexgram_haptics",
            "opexgram_double_tap",
            "opexgram_badges"
    };

    public static String exportJson() {
        try {
            JSONObject root = new JSONObject();
            Context ctx = ApplicationLoader.applicationContext;
            for (String name : PREF_NAMES) {
                SharedPreferences prefs = ctx.getSharedPreferences(name, 0);
                JSONObject obj = new JSONObject();
                for (Map.Entry<String, ?> entry : prefs.getAll().entrySet()) {
                    obj.put(entry.getKey(), entry.getValue());
                }
                root.put(name, obj);
            }
            return root.toString(2);
        } catch (Throwable e) {
            return null;
        }
    }

    public static boolean importJson(String jsonStr) {
        try {
            JSONObject root = new JSONObject(jsonStr);
            Context ctx = ApplicationLoader.applicationContext;
            for (String name : PREF_NAMES) {
                JSONObject obj = root.optJSONObject(name);
                if (obj == null) {
                    continue;
                }
                SharedPreferences.Editor editor = ctx.getSharedPreferences(name, 0).edit();
                editor.clear();
                java.util.Iterator<String> keys = obj.keys();
                while (keys.hasNext()) {
                    String key = keys.next();
                    Object val = obj.get(key);
                    if (val instanceof Boolean) {
                        editor.putBoolean(key, (Boolean) val);
                    } else if (val instanceof Integer) {
                        editor.putInt(key, (Integer) val);
                    } else if (val instanceof Long) {
                        editor.putLong(key, (Long) val);
                    } else if (val instanceof Float || val instanceof Double) {
                        editor.putFloat(key, ((Number) val).floatValue());
                    } else if (val instanceof String) {
                        editor.putString(key, (String) val);
                    }
                }
                editor.apply();
            }
            return true;
        } catch (Throwable e) {
            return false;
        }
    }
}
