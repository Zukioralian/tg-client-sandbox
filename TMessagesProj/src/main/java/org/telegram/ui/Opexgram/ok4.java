package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import org.telegram.messenger.ApplicationLoader;

public abstract class ok4 {
    public static SharedPreferences a;
    public static int b;

    static {
        b = -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:

        r1 = 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a() {
        int i;
        SharedPreferences c = null;
        int i2 = b;
        if (i2 < 0) {
            i2 = 1;
            try {
                c = c();
            } catch (Throwable unused) {
                i = 1;
            }
            if (c.contains("background")) {
                i = c.getInt("background", 1);
            } else {
                if (!c.getBoolean("migrated_from_glow", false)) {
                    i = b(c);
                }
                i = 1;
            }
            if (i >= 0 && i < 3) {
                i2 = i;
            }
            b = i2;
        }
        return i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x002d, code lost:

        if (r1.getBoolean("music", true) != false) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int b(SharedPreferences sharedPreferences) {
        int i;
        try {
            i = 0;
            SharedPreferences sharedPreferences2 = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_media_glow", 0);
            if (sharedPreferences2.contains("music")) {
            }
            i = 1;
            try {
                sharedPreferences2.edit().remove("music").apply();
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            i = 1;
        }
        try {
            sharedPreferences.edit().putBoolean("migrated_from_glow", true).putInt("background", i).apply();
        } catch (Throwable unused3) {
        }
        return i;
    }

    public static synchronized SharedPreferences c() {
        SharedPreferences sharedPreferences;
        synchronized (ok4.class) {
            sharedPreferences = a;
            if (sharedPreferences == null) {
                sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_player", 0);
                a = sharedPreferences;
            }
        }
        return sharedPreferences;
    }

    public static void d(int i) {
        if (i < 0 || i >= 3) {
            i = 1;
        }
        b = i;
        try {
            c().edit().putInt("background", i).putBoolean("migrated_from_glow", true).apply();
        } catch (Throwable unused) {
        }
    }
}
