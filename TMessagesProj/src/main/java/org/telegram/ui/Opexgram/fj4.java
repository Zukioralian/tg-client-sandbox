package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;

public abstract class fj4 {
    public static final String[] a;
    public static final float[] b;
    public static final float[] c;
    public static final AtomicLong d;
    public static SharedPreferences e;
    public static SharedPreferences.Editor f;
    public static volatile boolean g;
    public static boolean h;
    public static boolean i;
    public static int j;
    public static final tf4 k;

    static {
        a = new String[]{"strength", "brightness", "blur_percent", "saturation_percent", "scale_percent", "dimming_percent", "drift_percent", "quality", "transition_ms", "video_delay_ms"};
        b = new float[]{0.6f, 0.85f, 1.0f};
        c = new float[]{1.25f, 1.4f, 1.5f};
        d = new AtomicLong(1L);
        h = true;
        i = true;
        j = 1;
        k = new tf4((byte) 9);
    }

    public static synchronized SharedPreferences.Editor a() {
        SharedPreferences.Editor editor;
        synchronized (fj4.class) {
            editor = f;
            if (editor == null) {
                editor = e().edit();
                f = editor;
            }
        }
        return editor;
    }

    public static void b() {
        if (g) {
            return;
        }
        synchronized (fj4.class) {
            if (g) {
                return;
            }
            try {
                SharedPreferences e2 = e();
                d(e2);
                h = e2.getBoolean("photos", true);
                i = e2.getBoolean("videos", true);
                j = Math.max(0, Math.min(2, e2.getInt("level", 1)));
                g = true;
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void c() {
        synchronized (fj4.class) {
            AndroidUtilities.cancelRunOnUIThread(k);
            SharedPreferences.Editor editor = f;
            if (editor != null) {
                editor.apply();
                f = null;
            }
        }
    }

    public static void d(SharedPreferences sharedPreferences) {
        SharedPreferences.Editor editor = null;
        for (String str : a) {
            if (sharedPreferences.contains(str)) {
                if (editor == null) {
                    editor = sharedPreferences.edit();
                }
                editor.remove(str);
            }
        }
        if (editor == null) {
            return;
        }
        if (sharedPreferences.contains("brightness") && !sharedPreferences.contains("level")) {
            int i2 = sharedPreferences.getInt("brightness", 62);
            editor.putInt("level", i2 >= 50 ? i2 > 75 ? 2 : 1 : 0);
        }
        editor.apply();
    }

    public static synchronized SharedPreferences e() {
        SharedPreferences sharedPreferences;
        synchronized (fj4.class) {
            sharedPreferences = e;
            if (sharedPreferences == null) {
                sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_media_glow", 0);
                e = sharedPreferences;
            }
        }
        return sharedPreferences;
    }
}
