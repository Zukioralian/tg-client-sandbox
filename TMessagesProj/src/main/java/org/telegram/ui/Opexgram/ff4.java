package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import android.text.TextUtils;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.R;

public abstract class ff4 {
    public static SharedPreferences a;
    public static volatile boolean b;
    public static String c;
    public static boolean d;
    public static int e;
    public static int f;
    public static boolean g;

    static {
        c = "";
        e = 1;
        f = 1;
    }

    public static boolean a() {
        b();
        return d;
    }

    public static void b() {
        Exception e = null;
        if (b) {
            return;
        }
        synchronized (ff4.class) {
            if (b) {
                return;
            }
            try {
                SharedPreferences c2 = c();
                String string = c2.getString("title", "");
                if (string == null) {
                    string = "";
                }
                c = string;
                d = c2.getBoolean("centered", false);
                int i = c2.getInt("snow", 1);
                if (i < 0 || i > 2) {
                    i = 1;
                }
                e = i;
                int i2 = c2.getInt("hat", 1);
                if (i2 < 0 || i2 > 2) {
                    i2 = 1;
                }
                f = i2;
                g = c2.getBoolean("search_in_header", false);
            } catch (Throwable unused) {
            }
            b = true;
        }
    }

    public static synchronized SharedPreferences c() {
        SharedPreferences sharedPreferences;
        synchronized (ff4.class) {
            sharedPreferences = a;
            if (sharedPreferences == null) {
                sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_chats_header", 0);
                a = sharedPreferences;
            }
        }
        return sharedPreferences;
    }

    public static boolean d(int i, String str) {
        if (i < 0 || i > 2) {
            return false;
        }
        b();
        try {
            c().edit().putInt(str, i).apply();
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }

    public static String e() {
        b();
        String str = c;
        return TextUtils.isEmpty(str) ? ApplicationLoader.applicationContext.getResources().getString(R.string.AppName) : str;
    }
}
