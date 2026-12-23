package org.telegram.ui.Opexgram;

import android.content.SharedPreferences;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;

public abstract class w94 {
    public static SharedPreferences a;
    public static SharedPreferences.Editor b;
    public static volatile boolean c;
    public static boolean d;
    public static int e;
    public static final wq2 f = new wq2((byte) 21);

    public static synchronized SharedPreferences.Editor a() {
        SharedPreferences.Editor editor = b;
        if (editor == null) {
            editor = c().edit();
            b = editor;
        }
        return editor;
    }

    public static void b() {
        if (!c) {
            synchronized (w94.class) {
                if (c) {
                    return;
                }
                try {
                    SharedPreferences prefs = c();
                    d = prefs.getBoolean("enabled", true);
                    e = prefs.getInt(li7.a(-0x626578721628L), 1);
                } catch (Throwable ignored) {
                }
                c = true;
            }
        }
    }

    public static synchronized SharedPreferences c() {
        SharedPreferences prefs = a;
        if (prefs == null) {
            prefs = ApplicationLoader.applicationContext.getSharedPreferences(li7.a(-0x624c78721628L), 0);
            a = prefs;
        }
        return prefs;
    }

    public static void d() {
        b();
        synchronized (w94.class) {
            d = true;
            e = 1;
            b = null;
        }
        AndroidUtilities.cancelRunOnUIThread(f);
        try {
            c().edit().clear().apply();
        } catch (Throwable ignored) {
        }
    }
}
