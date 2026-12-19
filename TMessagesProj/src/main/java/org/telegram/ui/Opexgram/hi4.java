package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import org.telegram.messenger.ApplicationLoader;

public abstract class hi4 {
    public static final int[] a;
    public static SharedPreferences b;
    public static int c;

    static {
        a = new int[]{85, 100, 115, 130, 150};
        c = -1;
    }

    public static int a() {
        int i = 100;
        try {
            i = d().getInt("font_scale", 100);
        } catch (Throwable unused) {
        }
        return Math.max(80, Math.min(160, i));
    }

    public static boolean b() {
        try {
            return d().getBoolean("mini_player", true);
        } catch (Throwable unused) {
            return true;
        }
    }

    public static int c() {
        int i;
        int i2 = c;
        if (i2 < 0) {
            i2 = 0;
            try {
                i = d().getInt("mini_style", 0);
            } catch (Throwable unused) {
                i = 0;
            }
            if (i >= 0 && i <= 2) {
                i2 = i;
            }
            c = i2;
        }
        return i2;
    }

    public static synchronized SharedPreferences d() {
        SharedPreferences sharedPreferences;
        synchronized (hi4.class) {
            sharedPreferences = b;
            if (sharedPreferences == null) {
                sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_lyrics", 0);
                b = sharedPreferences;
            }
        }
        return sharedPreferences;
    }
}
