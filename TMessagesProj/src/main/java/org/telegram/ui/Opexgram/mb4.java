package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import org.telegram.messenger.ApplicationLoader;

public abstract class mb4 {
    public static SharedPreferences a;

    static {
    }

    public static synchronized SharedPreferences a() {
        SharedPreferences sharedPreferences;
        synchronized (mb4.class) {
            sharedPreferences = a;
            if (sharedPreferences == null) {
                sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_badges", 0);
                a = sharedPreferences;
            }
        }
        return sharedPreferences;
    }

    public static void b(long j, String str) {
        SharedPreferences.Editor edit = a().edit();
        if (str == null) {
            edit.remove("token_" + j);
        } else {
            edit.putString("token_" + j, str);
        }
        edit.apply();
    }
}
