package org.telegram.ui.Opexgram;
import android.media.metrics.LogSessionId;
import android.os.Build;

public final class ey4 {
    public static final ey4 c;
    public final String a;
    public final dy4 b;

    static {
        new ey4("");
        c = new ey4("preload");
    }

    public ey4(String str) {
        this.a = str;
        this.b = Build.VERSION.SDK_INT >= 31 ? new dy4() : null;
    }

    public final synchronized LogSessionId a() {
        dy4 dy4Var;
        dy4Var = this.b;
        dy4Var.getClass();
        return dy4Var.a;
    }
}
