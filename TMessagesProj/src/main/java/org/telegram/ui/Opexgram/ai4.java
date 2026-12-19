package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import java.util.HashSet;
import java.util.Set;
import org.telegram.messenger.ApplicationLoader;

public abstract class ai4 {
    public static final int[] a;
    public static SharedPreferences b;
    public static volatile boolean c;
    public static boolean d;
    public static boolean e;
    public static boolean f;
    public static boolean g;
    public static int h;
    public static final HashSet i;

    static {
        a = new int[]{0, 60, 300, 900, 3600};
        i = new HashSet();
    }

    public static boolean a(int i2, long j) {
        boolean contains;
        b();
        HashSet hashSet = i;
        synchronized (hashSet) {
            contains = hashSet.contains(i2 + ":" + j);
        }
        return contains;
    }

    public static void b() {
        if (c) {
            return;
        }
        synchronized (ai4.class) {
            if (c) {
                return;
            }
            try {
                SharedPreferences c2 = c();
                d = c2.getBoolean("lock_archive", false);
                e = c2.getBoolean("lock_secret", false);
                f = c2.getBoolean("lock_saved", false);
                g = c2.getBoolean("biometry_delete", false);
                h = Math.max(0, c2.getInt("grace_seconds", 0));
                Set<String> stringSet = c2.getStringSet("locked_dialogs", null);
                if (stringSet != null) {
                    i.addAll(stringSet);
                }
                c = true;
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized SharedPreferences c() {
        SharedPreferences sharedPreferences;
        synchronized (ai4.class) {
            sharedPreferences = b;
            if (sharedPreferences == null) {
                sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_lock", 0);
                b = sharedPreferences;
            }
        }
        return sharedPreferences;
    }

    public static void d(int i2, long j, boolean z) {
        b();
        String str = i2 + ":" + j;
        HashSet hashSet = i;
        synchronized (hashSet) {
            if (z == hashSet.contains(str)) {
                return;
            }
            if (z) {
                hashSet.add(str);
            } else {
                hashSet.remove(str);
            }
            c().edit().putStringSet("locked_dialogs", new HashSet(hashSet)).apply();
        }
    }
}
