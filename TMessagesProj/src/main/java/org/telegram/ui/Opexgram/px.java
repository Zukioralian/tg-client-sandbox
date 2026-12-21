package org.telegram.ui.Opexgram;
import android.os.Looper;
import java.util.concurrent.Executor;

public class px extends sw6 {
    public Executor b;
    public cw7 c;
    public kx d;
    public jx e;
    public up f;
    public ni3 g;
    public ox h;
    public String i;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public ay3 p;
    public ay3 q;
    public ay3 r;
    public ay3 s;
    public ay3 t;
    public ay3 v;
    public ay3 x;
    public ay3 y;
    public byte j = 0;
    public boolean u = true;
    public int w = 0;

    public static void f(ay3 ay3Var, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            ay3Var.h(obj);
        } else {
            ay3Var.i(obj);
        }
    }

    public final int c() {
        kx kxVar = this.d;
        if (kxVar != null) {
            return rv7.a(kxVar, this.e);
        }
        return 0;
    }

    public final void d(int i) {
        ay3 ay3Var = this.x;
        if (ay3Var == null) {
            ay3Var = new ay3();
            this.x = ay3Var;
        }
        f(ay3Var, Integer.valueOf(i));
    }

    public final void e(boolean z) {
        ay3 ay3Var = this.t;
        if (ay3Var == null) {
            ay3Var = new ay3();
            this.t = ay3Var;
        }
        f(ay3Var, Boolean.valueOf(z));
    }
}
