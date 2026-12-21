package org.telegram.ui.Opexgram;

public final class zd5 extends w2 {
    public final boolean m(hx2 hx2Var) {
        q2 q2Var;
        Object obj = this.a;
        if (obj == null) {
            if (hx2Var.isDone()) {
                if (w2.f.b(this, null, w2.h(hx2Var))) {
                    w2.e(this);
                    return true;
                }
                return false;
            }
            t2 t2Var = new t2(this, hx2Var);
            if (w2.f.b(this, null, t2Var)) {
                try {
                    hx2Var.a(t2Var, vj1.a);
                    return true;
                } catch (Throwable th) {
                    try {
                        q2Var = new q2(th);
                    } catch (Throwable unused) {
                        q2Var = q2.b;
                    }
                    w2.f.b(this, t2Var, q2Var);
                    return true;
                }
            }
            obj = this.a;
        }
        if (obj instanceof p2) {
            hx2Var.cancel(((p2) obj).a);
        }
        return false;
    }
}
