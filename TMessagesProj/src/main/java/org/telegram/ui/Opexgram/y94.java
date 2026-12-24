package org.telegram.ui.Opexgram;

import android.content.SharedPreferences;

import org.telegram.messenger.ApplicationLoader;

import java.util.concurrent.atomic.AtomicLong;

public abstract class y94 {
    public static SharedPreferences a;
    public static SharedPreferences.Editor b;
    public static volatile boolean c;
    public static final AtomicLong d = new AtomicLong(1);
    public static String e = "";
    public static final wq2 f = new wq2((byte) 24);

    public static int a(String key) {
        try {
            return c().getInt("count_" + key, 0);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static void b() {
        Exception e = null;
        if (!c) {
            synchronized (y94.class) {
                if (c) {
                    return;
                }
                try {
                    String string = c().getString("key", "");
                    if (string == null) {
                        string = "";
                    }
                    e = string;
                    c = true;
                } catch (Throwable ignored) {
                }
            }
        }
    }

    public static synchronized SharedPreferences c() {
        SharedPreferences prefs = a;
        if (prefs == null) {
            prefs = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_y94", 0);
            a = prefs;
        }
        return prefs;
    }

    public static void d(int val, String key) {
        try {
            SharedPreferences.Editor editor = c().edit();
            if (val <= 0) {
                editor.remove("count_" + key);
            } else {
                editor.putInt("count_" + key, val);
            }
            editor.commit();
        } catch (Throwable ignored) {
        }
    }

    public static void e(String key) {
        try {
            SharedPreferences.Editor editor = c().edit();
            if (key == null) {
                editor.remove("key");
                editor.remove("time");
            } else {
                editor.putString("key", key);
                editor.putLong("time", System.currentTimeMillis());
            }
            editor.commit();
        } catch (Throwable ignored) {
        }
    }
}
