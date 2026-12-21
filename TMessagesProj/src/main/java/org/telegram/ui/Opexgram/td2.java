package org.telegram.ui.Opexgram;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

public final class td2 extends w21 implements xe1 {
    public final Handler c;
    public final boolean d;
    public final td2 e;

    public td2(Handler handler, boolean z) {
        this.c = handler;
        this.d = z;
        this.e = z ? this : new td2(handler, true);
    }

    @Override // xe1
    public final ek1 a(long j, final pg6 pg6Var, t21 t21Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(pg6Var, j)) {
            return new ek1() { // from class: sd2
                @Override // ek1
                public final void dispose() {
                    td2.this.c.removeCallbacks(pg6Var);
                }
            };
        }
        f(t21Var, pg6Var);
        return q14.a;
    }

    @Override // xe1
    public final void b(long j, c90 c90Var) {
        gv7 gv7Var = new gv7(c90Var, this, (byte) 7);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(gv7Var, j)) {
            c90Var.u(new g51(this, gv7Var, (byte) 3));
        } else {
            f(c90Var.e, gv7Var);
        }
    }

    @Override // w21
    public final void c(t21 t21Var, Runnable runnable) {
        if (this.c.post(runnable)) {
            return;
        }
        f(t21Var, runnable);
    }

    @Override // w21
    public final boolean d(t21 t21Var) {
        return (this.d && em2.a(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof td2)) {
            return false;
        }
        td2 td2Var = (td2) obj;
        return td2Var.c == this.c && td2Var.d == this.d;
    }

    public final void f(t21 t21Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        io2 io2Var = (io2) t21Var.get(ke2.c);
        if (io2Var != null) {
            io2Var.cancel(cancellationException);
        }
        pd1 pd1Var = bk1.a;
        pc1.c.c(t21Var, runnable);
    }

    public final int hashCode() {
        return System.identityHashCode(this.c) ^ (this.d ? 1231 : 1237);
    }

    @Override // w21
    public final String toString() {
        td2 td2Var;
        String str;
        pd1 pd1Var = bk1.a;
        td2 td2Var2 = k53.a;
        if (this == td2Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                td2Var = td2Var2.e;
            } catch (UnsupportedOperationException unused) {
                td2Var = null;
            }
            str = this == td2Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String handler = this.c.toString();
        return this.d ? nv1.k(handler, ".immediate") : handler;
    }
}
