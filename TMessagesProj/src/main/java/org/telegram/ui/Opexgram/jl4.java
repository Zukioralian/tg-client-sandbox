package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.ApplicationLoader;

public abstract class jl4 {
    public static SharedPreferences a;
    public static final ArrayList b;
    public static boolean c;
    public static boolean d;

    static {
        b = new ArrayList();
        c = true;
    }

    public static synchronized void a() {
        synchronized (jl4.class) {
            d();
            ArrayList arrayList = b;
            if (arrayList.isEmpty() && c) {
                return;
            }
            arrayList.clear();
            c = true;
            h();
        }
    }

    public static synchronized boolean b(String str) {
        boolean contains;
        synchronized (jl4.class) {
            d();
            contains = b.contains(str);
        }
        return contains;
    }

    public static synchronized int c() {
        int size;
        synchronized (jl4.class) {
            d();
            size = b.size();
        }
        return size;
    }

    public static synchronized void d() {
        synchronized (jl4.class) {
            if (d) {
                return;
            }
            d = true;
            String a2 = "";
            try {
                c = f().getBoolean("enabled", true);
                a2 = f().getString("reactions", "");
            } catch (Throwable unused) {
            }
            if (TextUtils.isEmpty(a2)) {
                return;
            }
            for (String str : a2.split("\n")) {
                String trim = str.trim();
                if (!trim.isEmpty()) {
                    ArrayList arrayList = b;
                    if (!arrayList.contains(trim) && arrayList.size() < 12) {
                        arrayList.add(trim);
                    }
                }
            }
        }
    }

    public static synchronized boolean e() {
        boolean z;
        synchronized (jl4.class) {
            d();
            z = c;
        }
        return z;
    }

    public static synchronized SharedPreferences f() {
        SharedPreferences sharedPreferences;
        synchronized (jl4.class) {
            sharedPreferences = a;
            if (sharedPreferences == null) {
                sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_quick_reactions", 0);
                a = sharedPreferences;
            }
        }
        return sharedPreferences;
    }

    public static synchronized ArrayList g() {
        ArrayList arrayList;
        synchronized (jl4.class) {
            d();
            arrayList = new ArrayList(b);
        }
        return arrayList;
    }

    public static synchronized void h() {
        synchronized (jl4.class) {
            try {
                f().edit().putBoolean("enabled", c).putString("reactions", TextUtils.join("\n", b)).apply();
            } catch (Throwable unused) {
            }
        }
    }
}
