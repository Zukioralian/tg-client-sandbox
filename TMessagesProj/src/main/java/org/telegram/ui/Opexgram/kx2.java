package org.telegram.ui.Opexgram;
import android.os.Looper;

public final class kx2 {
    public final vd2 a;
    public volatile ix2 b;

    public kx2(Looper looper, Object obj, String str) {
        this.a = new vd2(looper);
        vy8.i(obj, "Listener must not be null");
        vy8.f(str);
        this.b = new ix2(obj, str);
    }

    public final void a(jx2 jx2Var) {
        this.a.execute(new gv7(this, jx2Var, (byte) 14));
    }
}
