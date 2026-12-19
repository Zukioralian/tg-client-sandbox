package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;

public abstract class pe4 {
    public static final int[] a;
    public static SharedPreferences b;
    public static SharedPreferences.Editor c;
    public static volatile boolean d;
    public static volatile int e;
    public static boolean f;
    public static int g;
    public static final wq2 h;

    static {
        a = new int[]{0, t90.AUDIO_CONTENT_BUFFER_SIZE, 640};
        e = 4;
        g = 0;
        h = new wq2((byte) 27);
    }

    public static synchronized SharedPreferences.Editor a() {
        SharedPreferences.Editor editor;
        synchronized (pe4.class) {
            editor = c;
            if (editor == null) {
                editor = e().edit();
                c = editor;
            }
        }
        return editor;
    }

    public static boolean b(int i) {
        c();
        return (e & i) != 0;
    }

    public static void c() {
        if (d) {
            return;
        }
        synchronized (pe4.class) {
            if (d) {
                return;
            }
            try {
                SharedPreferences e2 = e();
                e2.getInt("type", -1);
                int i = 0;
                e2.getInt("fps", 0);
                e = e2.getInt("enhancements", 4) & 31;
                f = e2.getBoolean("rear_camera", false);
                e2.getBoolean("dual_camera", false);
                e2.getBoolean("dual_broken", false);
                int i2 = e2.getInt("resolution", 0);
                int min = Math.min(i2, 640);
                int[] iArr = a;
                int length = iArr.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        break;
                    }
                    if (iArr[i3] == min) {
                        i = min;
                        break;
                    }
                    i3++;
                }
                g = i;
                if (i2 != i || e2.contains("aspect")) {
                    e2.edit().remove("aspect").putInt("resolution", g).apply();
                }
                d = true;
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void d() {
        synchronized (pe4.class) {
            AndroidUtilities.cancelRunOnUIThread(h);
            SharedPreferences.Editor editor = c;
            if (editor != null) {
                editor.apply();
                c = null;
            }
        }
    }

    public static synchronized SharedPreferences e() {
        SharedPreferences sharedPreferences;
        synchronized (pe4.class) {
            sharedPreferences = b;
            if (sharedPreferences == null) {
                sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_camera", 0);
                b = sharedPreferences;
            }
        }
        return sharedPreferences;
    }
}
