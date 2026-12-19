package org.telegram.ui.Opexgram;
import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;

public final class gy5 extends im1 {
    public hy5 u;
    public float v;

    public gy5(Object obj, ry1 ry1Var, float f) {
        super(obj, ry1Var);
        this.u = null;
        this.v = Float.MAX_VALUE;
        this.u = new hy5(f);
    }

    public final void g(float f) {
        if (this.f) {
            this.v = f;
            return;
        }
        hy5 hy5Var = this.u;
        if (hy5Var == null) {
            hy5Var = new hy5(f);
            this.u = hy5Var;
        }
        hy5Var.i = f;
        h();
    }

    public final void h() {
        hy5 hy5Var = this.u;
        if (hy5Var == null) {
            c37.b("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
            return;
        }
        double d = (float) hy5Var.i;
        if (d > this.g) {
            c37.b("Final position of the spring cannot be greater than the max value.");
            return;
        }
        if (d < this.h) {
            c37.b("Final position of the spring cannot be less than the min value.");
            return;
        }
        double abs = Math.abs(this.j * 0.75f);
        hy5Var.d = abs;
        hy5Var.e = abs * 62.5d;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        boolean z = this.f;
        if (z || z) {
            return;
        }
        this.f = true;
        if (!this.c) {
            this.b = this.e.getValue(this.d);
        }
        float f = this.b;
        if (f > this.g || f < this.h) {
            bq2.j("Starting value need to be in between min value and max value");
            return;
        }
        ThreadLocal threadLocal = pe.f;
        if (threadLocal.get() == null) {
            threadLocal.set(new pe());
        }
        pe peVar = (pe) threadLocal.get();
        ArrayList arrayList = peVar.b;
        if (arrayList.size() == 0) {
            di diVar = peVar.d;
            if (diVar == null) {
                diVar = new di(peVar.c);
                peVar.d = diVar;
            }
            ((Choreographer) diVar.c).postFrameCallback((oe) diVar.d);
        }
        if (arrayList.contains(this)) {
            return;
        }
        arrayList.add(this);
    }

    public gy5(Object obj, ry1 ry1Var) {
        super(obj, ry1Var);
        this.u = null;
        this.v = Float.MAX_VALUE;
    }

    public gy5(sy1 sy1Var) {
        super(sy1Var);
        this.u = null;
        this.v = Float.MAX_VALUE;
    }
}
