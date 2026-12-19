package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import org.telegram.messenger.ApplicationLoader;

public abstract class ef4 {
    public static SharedPreferences a;
    public static volatile boolean b;
    public static boolean c;

    static {
    }

    public static void a() {
        if (b) {
            return;
        }
        synchronized (ef4.class) {
            if (b) {
                return;
            }
            try {
                c = b().getBoolean("expressive", false);
            } catch (Throwable unused) {
            }
            b = true;
        }
    }

    public static synchronized SharedPreferences b() {
        SharedPreferences sharedPreferences;
        synchronized (ef4.class) {
            sharedPreferences = a;
            if (sharedPreferences == null) {
                sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_chat_header", 0);
                a = sharedPreferences;
            }
        }
        return sharedPreferences;
    }
}
