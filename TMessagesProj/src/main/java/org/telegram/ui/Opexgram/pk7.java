package org.telegram.ui.Opexgram;
import android.os.SystemClock;

public abstract class pk7 {
    public static final bk7 a;

    static {
        bk7 bk7Var;
        try {
            SystemClock.elapsedRealtimeNanos();
            bk7Var = new bk7((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            bk7Var = new bk7((byte) 1);
        }
        a = bk7Var;
    }
}
