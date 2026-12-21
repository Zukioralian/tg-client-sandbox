package org.telegram.ui.Opexgram;
import android.os.Looper;

public final class hi extends b29 {
    public static volatile hi b;
    public final be1 a = new be1();

    public static hi a() {
        if (b != null) {
            return b;
        }
        synchronized (hi.class) {
            if (b == null) {
                b = new hi();
            }
        }
        return b;
    }

    public final void b(Runnable runnable) {
        be1 be1Var = this.a;
        if (be1Var.c == null) {
            synchronized (be1Var.a) {
                if (be1Var.c == null) {
                    be1Var.c = be1.a(Looper.getMainLooper());
                }
            }
        }
        be1Var.c.post(runnable);
    }
}
