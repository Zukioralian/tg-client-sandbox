package org.telegram.ui.Opexgram;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;

public abstract class vy8 {
    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        bq2.j(str);
    }

    public static void b(boolean z) {
        if (z) {
            return;
        }
        eu4.f();
    }

    public static void c(boolean z, String str, Object... objArr) {
        if (!z) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    public static void d(Handler handler) {
        Looper myLooper = Looper.myLooper();
        if (myLooper != handler.getLooper()) {
            String name = myLooper != null ? myLooper.getThread().getName() : "null current looper";
            String name2 = handler.getLooper().getThread().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + String.valueOf(name2).length() + 35 + 1);
            of4.v(sb, "Must be called on ", name2, " thread, but got ", name);
            le6.h(sb, ".");
        }
    }

    public static void e(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        le6.f(str);
    }

    public static void f(String str) {
        if (TextUtils.isEmpty(str)) {
            bq2.j("Given String is empty or null");
        }
    }

    public static void g(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            bq2.j(str2);
        }
    }

    public static void h(Object obj) {
        if (obj != null) {
            return;
        }
        f67.j("null reference");
    }

    public static void i(Object obj, String str) {
        if (obj != null) {
            return;
        }
        f67.j(str);
    }

    public static void j(String str, boolean z) {
        if (z) {
            return;
        }
        le6.f(str);
    }

    public static void k(boolean z) {
        if (z) {
            return;
        }
        le6.d();
    }
}
