package org.telegram.ui.Opexgram;
import java.util.concurrent.TimeUnit;

public abstract class ud6 {
    public static final String a;
    public static final long b;
    public static final int c;
    public static final int d;
    public static final long e;
    public static final wf8 f;

    static {
        String str;
        int i = fc6.a;
        try {
            str = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str == null) {
            str = "DefaultDispatcher";
        }
        a = str;
        b = a29.a("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i2 = fc6.a;
        if (i2 < 2) {
            i2 = 2;
        }
        c = a29.b(i2, 8, "kotlinx.coroutines.scheduler.core.pool.size");
        d = a29.b(2097150, 4, "kotlinx.coroutines.scheduler.max.pool.size");
        e = TimeUnit.SECONDS.toNanos(a29.a("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f = wf8.c;
    }
}
