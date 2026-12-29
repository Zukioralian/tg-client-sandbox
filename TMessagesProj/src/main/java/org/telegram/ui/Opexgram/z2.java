package org.telegram.ui.Opexgram;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

public final class z2 extends oz1 implements Runnable {
    public hx2 l;
    public Object n;

    public static z2 o(hx2 hx2Var, f42 f42Var) {
        z2 z2Var = new z2();
        hx2Var.getClass();
        z2Var.l = hx2Var;
        z2Var.n = f42Var;
        hx2Var.a(z2Var, uj1.a);
        return z2Var;
    }

    @Override // q1
    public final void d() {
        hx2 hx2Var = this.l;
        boolean z = false;
        if ((hx2Var != null) & (this.a instanceof e1)) {
            Object obj = this.a;
            if ((obj instanceof e1) && ((e1) obj).a) {
                z = true;
            }
            hx2Var.cancel(z);
        }
        this.l = null;
        this.n = null;
    }

    @Override // q1
    public final String j() {
        String str;
        hx2 hx2Var = this.l;
        Object obj = this.n;
        String j = super.j();
        if (hx2Var != null) {
            str = "inputFuture=[" + hx2Var + "], ";
        } else {
            str = "";
        }
        if (obj == null) {
            if (j != null) {
                return str.concat(j);
            }
            return null;
        }
        return str + "function=[" + obj + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        hx2 hx2Var = this.l;
        Object obj = this.n;
        if (((this.a instanceof e1) | (hx2Var == null)) || (obj == null)) {
            return;
        }
        this.l = null;
        if (hx2Var.isCancelled()) {
            n(hx2Var);
            return;
        }
        Object value;
        try {
            value = lo8.a(hx2Var);
        } catch (CancellationException unused) {
            cancel(false);
            return;
        } catch (ExecutionException e) {
            m(e.getCause());
            return;
        } catch (Exception e) {
            m(e);
            return;
        } catch (Error e) {
            m(e);
            return;
        }
        Object result;
        try {
            result = ((f42) obj).apply(value);
        } catch (Throwable th) {
            try {
                if (th instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                m(th);
            } finally {
                this.n = null;
            }
            return;
        }
        this.n = null;
        l(result);
    }
}
