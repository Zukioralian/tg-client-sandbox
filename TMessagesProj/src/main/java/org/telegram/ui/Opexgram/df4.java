package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import org.telegram.messenger.ApplicationLoader;

public abstract class df4 {
    public static SharedPreferences a;

    static {
    }

    public static void a() {
        b().edit().remove("takeout_id").remove("takeout_granted_at").apply();
    }

    public static synchronized SharedPreferences b() {
        SharedPreferences sharedPreferences;
        synchronized (df4.class) {
            sharedPreferences = a;
            if (sharedPreferences == null) {
                sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_chatexport", 0);
                a = sharedPreferences;
            }
        }
        return sharedPreferences;
    }
}
